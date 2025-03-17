import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// This RNG produces a lot of low and a few high numbers. It theoretically has no upper bound.
public class Rng_Harmonic extends Rng {
	final double minX;
	final double xWidth;

	public Rng_Harmonic(Scanner obj) {
		super(obj);
		System.out.println("What should be the minimum x (default 0)?");
		this.minX = obj.nextDouble(); obj.nextLine();
		System.out.println("What should be the width along the x-axis?");
		this.xWidth = obj.nextDouble(); obj.nextLine();
	}

	@Override
	public Double get() {
		return 1 / (rnd.nextDouble()*xWidth + minX);
	}

	@Override
	public String getRngName() { return "Harmonic";}

	@Override
	public Map<String, String> getParameters() {
		HashMap<String, String> ret = new HashMap<>();
		ret.put("minX", String.valueOf(minX));
		ret.put("xWidth", String.valueOf(xWidth));
		return ret;
	}
}