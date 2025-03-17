public abstract class StaticStrategy extends Strategy {
	public StaticStrategy(GameCreationParameters gameParams) {
		super(gameParams);
	}

	@Override
	void printInfo() {}; // Static strategies don't have any variables to print
	
	@Override
	Strategy reproduce() {return this;}
}
