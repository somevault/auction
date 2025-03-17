import java.util.ArrayList;

public class GameStats {
	final GameCreationParameters creationParams;
	final ArrayList<Entity> parties;
	final int[] objectivesCaptured;
	final int[] score;

	public GameStats(GameCreationParameters creationParams, ArrayList<Entity> parties, int[] objectivesCaptured, int[] score) {
		this.creationParams = creationParams;
		this.parties = parties;
		this.objectivesCaptured = objectivesCaptured;
		this.score = score;
	}

	/**
	 * @param strategy A subclass of Strategy to look for.
	 * @return The sum of the scores of all parties who used the strategy in the game.
	 */
	public double getScoreSum(Class<? extends Strategy> strategy) {
		double sum = 0.0d;
		for(int i = 0; i < parties.size(); i++) {
			if(parties.get(i).strategy.getClass().equals(strategy)) sum += score[i];
		}
		return sum;
	}
}