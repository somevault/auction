// This strategy will invest ln(2) resource in an objective, ln(3) in another objective, and so on.
// Which of these numbers corresponds to which objective is random.
// By the game, these numbers are then added and each scaled so that their total equals the total number of resources available to the party this game.
public class Strategy_Ln extends StaticStrategy {

	public Strategy_Ln(GameCreationParameters gameParams) {super(gameParams);}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			ret[i] = Math.log(i+2);
		}
		return Utilities.shuffleArray(ret);
	}

	@Override
	String getName() {return "Natural Logarithm";}
}