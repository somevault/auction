// This strategy will invest 1 resource in an objective, 1/2 in another objective, then 1/3, and so on.
// Which of these numbers corresponds to which objective is random.
// By the game, these numbers are then added and each scaled so that their total equals the total number of resources available to the party this game.
public class Strategy_Harmonic extends StaticStrategy {

	public Strategy_Harmonic(GameCreationParameters gameParams) {super(gameParams);}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			ret[i] = 1/(double)(i+1);
		}
		return Utilities.shuffleArray(ret);
	}

	@Override
	String getName() {return "Harmonic";}
}