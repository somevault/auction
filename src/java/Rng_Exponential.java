import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// This RNG produces a lot of low numbers, and a few very high numbers.
public class Rng_Exponential extends Rng {
	final double base;
	final double min;
	final double max;

	public Rng_Exponential(Scanner obj) {
		super(obj);
		System.out.println("What should be the base of the exponentiation?");
		this.base = obj.nextDouble(); obj.nextLine();
		System.out.println("What should be the minimum possible value?");
		this.min = obj.nextDouble(); obj.nextLine();
		System.out.println("What should be the maximum possible value?");
		this.max = obj.nextDouble(); obj.nextLine();
	}

	@Override
	public Double get() {
		double minExponent = Math.log(min) / Math.log(base);
		double maxExponent = Math.log(max) / Math.log(base);
		return Math.pow(base, rnd.nextDouble(maxExponent - minExponent) + minExponent);
	}

	@Override
	public String getRngName() {return "Exponential";}

	@Override
	public Map<String, String> getParameters() {
		HashMap<String, String> ret = new HashMap<>();
		ret.put("base", String.valueOf(base));
		ret.put("min", String.valueOf(min));
		ret.put("max", String.valueOf(max));
		return ret;
	}
}