// This strategy will invest 2 resource in an objective, 4 in another objective, then 8, then 16, and so on.
// Which of these numbers corresponds to which objective is random.
// By the game, these numbers are then added and each scaled so that their total equals the total number of resources available to the party this game.
public class Strategy_Exponential extends StaticStrategy {

	public Strategy_Exponential(GameCreationParameters gameParams) {super(gameParams);}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			ret[i] = Math.pow(2, i);
		}
		return Utilities.shuffleArray(ret);
	}

	@Override
	String getName() {return "Exponential";}
}