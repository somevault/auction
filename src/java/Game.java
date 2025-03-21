// A game represents a match between a number of parties.
// At the end of the evaluation, it will automatically add a number of victory points to each participating entity (pass-by-reference)

import java.util.ArrayList;
import java.util.HashSet;

public class Game {
	// Very nice, very divisible without the performance cost of using double.
	// If at one point there is the possibility of 5-way-ties, we need to either make this 60, or use double.
	public static final int SCORE_PER_GAME = 2;
	public final GameCreationParameters creationParams;
	private final boolean debug;
	private final ArrayList<Entity> parties;

	public Game(GameCreationParameters creationParams, ArrayList<Entity> parties, boolean debug) {
		this.creationParams = creationParams;
		this.parties = parties;
		this.debug = debug;
	}

	public GameStats evaluate() {
		double[][] partyObjective = new double[parties.size()][creationParams.numOfObjectives()];
		for(int i = 0; i < parties.size(); i++) {
			// Give resources to each party
			double partyResources = creationParams.resourceRng().get();
			if(debug) {
				System.out.println("Party #" + i + " has the strategy " + parties.get(i).strategy.getName());
				System.out.println("They get " + partyResources + " resources.");
			}

			// Let the party distribute those resources
			partyObjective[i] = parties.get(i).strategy.distributeResources(partyResources);
			partyObjective[i] = normalizeArray(partyObjective[i], partyResources);
		}

		if(debug){
			for(int i = 0; i < parties.size(); i++){
				for(int j = 0; j < creationParams.numOfObjectives(); j++){
					System.out.println("Party #" + i + " spent " + partyObjective[i][j] + " resources on objective #" + j);
				}
			}
		}

		// Take objectives
		int[] objectivesCaptured = new int[parties.size()];
		for(int i = 0; i < creationParams.numOfObjectives(); i++){
			HashSet<Integer> currentObjectiveWinnerIndexes = new HashSet<>();
			double maxSoFar = 0;
			for(int j = 0; j < parties.size(); j++){
				double allocatedResources = partyObjective[j][i];
				if(allocatedResources > maxSoFar) {
					maxSoFar = allocatedResources;
					currentObjectiveWinnerIndexes.clear();
					currentObjectiveWinnerIndexes.add(j);
				} else if(allocatedResources == maxSoFar) {
					currentObjectiveWinnerIndexes.add(j);
				}
			}
			if(currentObjectiveWinnerIndexes.size() != 1) {
				if(debug) System.out.println(currentObjectiveWinnerIndexes.size() + "-way tie for objective #" + i);
			} else {
				currentObjectiveWinnerIndexes.forEach((index) -> {
					objectivesCaptured[index] += 1;
					if (debug) System.out.println("Party #" + currentObjectiveWinnerIndexes + " captures objective #" + index);
				});
			}
		}

		// Give victory points
		if(creationParams.winnerTakeAll()){
			int maxSoFar = 0;
			HashSet<Integer> currentWinnerIndexes = new HashSet<>();
			for(int i = 0; i < parties.size(); i++){
				if(debug) System.out.println("Party #" + i + " has captured " + objectivesCaptured[i] + " objectives");
				if(objectivesCaptured[i] > maxSoFar) {
					maxSoFar = objectivesCaptured[i];
					currentWinnerIndexes.clear();
					currentWinnerIndexes.add(i);
				} else if(objectivesCaptured[i] == maxSoFar) {
					currentWinnerIndexes.add(i);
				}
			}

			if(debug) {
				currentWinnerIndexes.forEach((index) -> {
					System.out.println("Party #" + index + " wins the game with " + objectivesCaptured[index] + " objectives!");
					System.out.println("Their strategy was: " + parties.get(index).strategy.getName() + "\n");
				});
			}

			int[] scores = new int[parties.size()]; // Initialized to all 0 by language spec
			currentWinnerIndexes.forEach((index) -> {
				scores[index] += SCORE_PER_GAME / currentWinnerIndexes.size();
			});
			applyScore(scores);
			return new GameStats(creationParams, parties, objectivesCaptured, scores);
		} else {
			System.out.println("Non-winner-take-all games aren't implemented!");
			System.exit(-1);
		}
		return null;
	}
	
	private void applyScore(int[] scores) {
		for(int i = 0; i < parties.size(); i++) {
			parties.get(i).victoryPoints += scores[i];
		}
	}

	private double[] normalizeArray(double[] in, double total) {
		double sum = 0;
		for(int i = 0; i < in.length; i++) {
			sum += in[i];
		}
		double[] ret = new double[in.length];
		for(int i = 0; i < in.length; i++) {
			ret[i] = (in[i] / sum) * total;
		}
		return ret;
	}
}