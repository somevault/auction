// FOR THE LOVE OF GOD make sure the order name arrays corresponds to the order of the class arrays!!!
// TODO: Make class
public class Registry {
	private final static String[] rngNames = { // Technically maps Integer to String
		"Constant",
		"Exponential",
		"Harmonic",
		"Uniform"
	};
	private final static Class<?>[] rngClasses = { // Technically maps Integer to Class
		Rng_Constant.class,
		Rng_Exponential.class,
		Rng_Harmonic.class,
		Rng_Uniform.class
	};

	public static String[] getRngNames() {return rngNames;}

	public static Class<?>[] getRngs() {return rngClasses;}

	public static String getRngName(int i) {return rngNames[i];}

	@SuppressWarnings("unchecked") // Just make sure to only put stuff in the registry that belongs here, it ain't that hard
	public static Class<? extends Rng> getRng(int i) {
		return (Class<? extends Rng>) rngClasses[i];
	}

	private final static String[] strategyNames = {
		"All In",
		"Equal",
		"Exponential",
		"Half+1",
		"Half+1 (safety margin)",
		"Harmonic",
		"Linear",
		"Natural Logarithm",
		"Random",
		"Square Root",

		"Simple Evolver"
	};
	private final static Class<?>[] strategyClasses = {
		Strategy_AllIn.class,
		Strategy_Equal.class,
		Strategy_Exponential.class,
		Strategy_HalfPlusOne.class,
		Strategy_HalfPlusOneBut1in256.class,
		Strategy_Harmonic.class,
		Strategy_Linear.class,
		Strategy_Ln.class,
		Strategy_Random.class,
		Strategy_Sqrt.class,

		EvolvingStrategy_Simple.class
	};

	public static String[] getStrategyNames() {return strategyNames;}

	public static String getStrategyName(int i) {return strategyNames[i];}

	@SuppressWarnings("unchecked")
	public static Class<? extends Strategy> getStrategy(int i) {
		return (Class<? extends Strategy>) strategyClasses[i];
	}
}