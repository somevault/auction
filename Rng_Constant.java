import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Rng_Constant extends Rng {
	public Rng_Constant(Scanner obj) {
		super(obj);
	}

	@Override
	public Double get() {return 1.0;}

	@Override
	public String getRngName() {return "Constant";}

	@Override
	public Map<String, String> getParameters() {return new HashMap<>();}
	
}
