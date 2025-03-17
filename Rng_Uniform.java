import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Rng_Uniform extends Rng {
	final double min;
	final double max;

	public Rng_Uniform(Scanner obj) {
		super(obj);
		System.out.println("What should be the minimum possible value?");
		this.min = obj.nextDouble(); obj.nextLine();
		System.out.println("What should be the maximum possible value?");
		this.max = obj.nextDouble(); obj.nextLine();
	}

	@Override
	public Double get() {return rnd.nextDouble(max-min) + min;}

	@Override
	public String getRngName() {return "Uniform";}

	@Override
	public Map<String, String> getParameters() {
		HashMap<String, String> ret = new HashMap<>();
		ret.put("min", String.valueOf(min));
		ret.put("max", String.valueOf(max));
		return ret;
	}
}