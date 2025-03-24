import java.util.Random;

// Style guide: Functions with side effects should have a name ending in an underscore
public class Utilities {

	static double[] shuffleArray(double[] ar) { // Pure
		Random rnd = new Random();
		double[] ret = new double[ar.length];
        System.arraycopy(ar, 0, ret, 0, ar.length);
		for (int i = ret.length - 1; i > 0; i--) {
			int index = rnd.nextInt(i + 1);
			swap_(ar, index, i);
		}
		return ret;
    }

	private static void swap_(double[] ar, int i, int j) {
		double temp = ar[i];
		ar[i] = ar[j];
		ar[j] = temp;
	}

	static double[] scaleArray(double[] ar, double total) { // Pure
		double[] ret = new double[ar.length];
		double sum = 0;
        for (double v : ar) sum += v;
		sum /= total;
		for (int i = 0; i < ar.length; i++) ret[i] = ar[i] / sum;
		return ret;
	}

	// TODO: Reduce time complexity
	static double[] sortArray(double[] ar) { // Pure
		double[] ret = new double[ar.length];
		System.arraycopy(ar, 0, ret, 0, ar.length);
		for(int i = 0; i < ret.length; i++) {
			for(int j = i+1; j < ret.length; j++) {
				if(ret[j] < ret[i]) swap_(ret, i, j);
			}
		}
		return ret;
	}

	static double[] lowerBoundArray(double[] ar, double lowerBound) { // Pure
		double[] ret = new double[ar.length];
		for(int i = 0; i < ret.length; i++) {
			ret[i] = ar[i] < lowerBound ? lowerBound : ar[i];
		}
		return ret;
	}
}