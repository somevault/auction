// This strategy has an array "investments", which defines directly how many resources will be allocated to each ojective.
// However, which entry in the array corresponds to which objective is randomized per game.
public class EvolvingStrategy_Simple extends EvolvingStrategy {
	// SCALE is the sum the investments array should scale to. This could allow for more precision because of floating point issues, but idk.
	private static final double SCALE = 100;
	// VARIATION_DEGREE defines the proportion of the total resource allocation which an entry in the investments array can lose or gain per day
	private final double VARIATION_DEGREE = 1/(double)16;
	// This is the array that will be returned in random order
	public double[] investments;
	private EvolvingStrategy_Simple(GameCreationParameters gameParams, double[] investments) {
		super(gameParams);
		this.investments = investments;
		
	}
	public EvolvingStrategy_Simple(GameCreationParameters gameParams) {
		super(gameParams);
		investments = new double[gameParams.numOfObjectives()];
		double sum = 0;
		for(int i = 0; i < gameParams.numOfObjectives(); i++) {
			double value = rnd.nextDouble();
			sum += value;
			investments[i] = value;
		}
		for(int i = 0; i < gameParams.numOfObjectives(); i++) investments[i] /= (sum / SCALE); // Scale to 1
	}
	@Override
	String getName() {return "SimpleEvolver";}

	@Override
	double[] distributeResources(double numOfResources) {
		// The resource distribution does not have to add up to 1 - the game will do that automatically
		return Utilities.shuffleArray(investments);
	}

	// Each entry in the array has a 50% chance to mutate.
	// If it does, it will increase or decrease by a uniformly distributed amount, capped at 0 on the lower end.
	// There is no upper bound, but the array will be scaled.
	@Override
	public EvolvingStrategy_Simple evolve() {
		// System.out.println("Evolving current values:"); // Why no work
		// this.printInfo();
		for (int i = 0; i < investments.length; i++) {
			if(rnd.nextDouble() > 0.5) {
				// System.out.println("investments[" + i + "] (" + investments[i] + ") does not mutate.");
				continue;
			}
			double num = investments[i] + (rnd.nextDouble(2) - 1) * VARIATION_DEGREE;
			if(num < 0) num = 0;
			// System.out.println("investments[" + i + "] mutates from " + investments[i] + " to " + num);
			investments[i] = num;
		}
		investments = Utilities.scaleArray(investments, SCALE);
		// this.printInfo();
		return this;
    }

	@Override
	public void printInfo() {
		double[] sortedInvestments = Utilities.sortArray(investments);
		for (int i = 0; i < sortedInvestments.length; i++) {
			System.out.println("investments[" + i + "] = " + sortedInvestments[i]);
		}
		System.out.println();
	}

	@Override
	public EvolvingStrategy_Simple reproduce() {
		return new EvolvingStrategy_Simple(gameParams, investments);
	}
}