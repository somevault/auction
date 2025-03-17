import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.function.Supplier;

public abstract class Rng implements Supplier<Double> {
	protected final Random rnd;

	public Rng(Scanner obj) {this.rnd = new Random();} // Interactive constructor

	public abstract String getRngName();
	public abstract Map<String, String> getParameters();
}