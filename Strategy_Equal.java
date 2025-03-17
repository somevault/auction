// This simple strategy will always distribute its resources equally among all objectives.
public class Strategy_Equal extends StaticStrategy {
	public Strategy_Equal(GameCreationParameters gameParams) {
		super(gameParams);
	}
	@Override
	String getName() {return "Equal";}
	
	@Override
	double[] distributeResources(double numOfResources) {
		double[] ret = new double[gameParams.numOfObjectives()];
		for(int i = 0; i < gameParams.numOfObjectives(); i++) ret[i] = 1;
		return ret;
	}
}