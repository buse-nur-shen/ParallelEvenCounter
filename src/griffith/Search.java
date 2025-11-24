package griffith;

// Buse Nur Shen - 3135928

import java.util.concurrent.Callable;

class Search implements Callable<Result> {
	int[] data;
	int lower, upper;

	public Search(int[] data, int lower, int upper) {
		this.data = data;
		this.lower = lower;
		this.upper = upper;
	}

	@Override
	public Result call() {
		int freq = 0;
		int max = Integer.MIN_VALUE;

		// Loop over
		for (int j = lower; j < upper; j++) {
			if (data[j] % 2 == 0) {
				freq++; // Count even numbers
			}
			if (data[j] > max) {
				max = data[j]; // Find maximum value
			}
		}

		// Return the result
		return new Result(freq, max);
	}
}
