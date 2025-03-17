import java.util.Random;

// This simple strategy will, for each objective, generate a stochastically independent number.
// By the game, these numbers are then added and each scaled so that their total equals the total number of resources available to the party this game.
public class Strategy_Random extends StaticStrategy {

	public Strategy_Random(GameCreationParameters gameParams) {
		super(gameParams);
	}
	@Override
	String getName() {return "Random";}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		Random rnd = new Random();
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			ret[i] = rnd.nextDouble();
		}
		return ret;
	}
}