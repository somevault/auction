public abstract class Strategy {
	public final GameCreationParameters gameParams;
	public Strategy(GameCreationParameters gameParams) {
		this.gameParams = gameParams;
	};
	// The sum of the entries needn't equal the party's amount of resources - it will be scaled automatically
	abstract double[] distributeResources(double numOfResources);
	abstract void printInfo(); // Evolving Strategies should overwrite this with something sensible
	abstract String getName();
	abstract Strategy reproduce(); // Static strategies can just create a new instance since they don't have any state to pass on
}