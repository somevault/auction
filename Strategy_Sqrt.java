// This strategy will invest sqrt(1) resource in an objective, sqrt(2) in another objective, then sqrt(3), and so on.
// Which of these numbers corresponds to which objective is random.
// By the game, these numbers are then added and each scaled so that their total equals the total number of resources available to the party this game.
public class Strategy_Sqrt extends StaticStrategy {

	public Strategy_Sqrt(GameCreationParameters gameParams) {super(gameParams);}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			ret[i] = Math.sqrt(i+1);
		}
		return Utilities.shuffleArray(ret);
	}

	@Override
	String getName() {return "Natural Logarithm";}
}