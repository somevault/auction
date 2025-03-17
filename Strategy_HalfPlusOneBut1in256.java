// This strategy equally distributes resources among a randomly chosen set of objectives.
// The set contains a number of objectives that is the smallest number larger than half the number of total objectives.

// It is designed for 2-player-games.
public class Strategy_HalfPlusOneBut1in256 extends StaticStrategy {

	public Strategy_HalfPlusOneBut1in256(GameCreationParameters gameParams) {
		super(gameParams);
	}
	@Override
	String getName() {return "HalfPlusOne but 1/256";}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		int i = 0;
		for(; i < gameParams.numOfObjectives() / 2 + 1; i++) ret[i] = 1;
		for(; i < gameParams.numOfObjectives(); i++) ret[i] = 1/(double)256;
		return Utilities.shuffleArray(ret);
	}
}