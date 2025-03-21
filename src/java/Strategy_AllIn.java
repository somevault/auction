import java.util.Random;

// This simple strategy will always choose exactly one random objective to invest all its resources in.
public class Strategy_AllIn extends StaticStrategy {
	public Strategy_AllIn(GameCreationParameters gameParams) {
		super(gameParams);
	}
	@Override
	String getName() {return "All In";}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) ret[i] = 0;
		Random rnd = new Random();
		ret[rnd.nextInt(gameParams.numOfObjectives())] = 1;
		return ret;
	}
}