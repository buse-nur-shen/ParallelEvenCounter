package griffith;

// Buse Nur Shen - 3135928

import java.util.*;
import java.util.concurrent.*;

public class EvenCounter {

	public static void main(String[] args) throws Exception {
		int N = 1000000; // Total number of elements
		int nThreads = Runtime.getRuntime().availableProcessors(); // Number of threads

		// Calculate the start and end indices for each thread
		int[] index = new int[nThreads + 1];
		for (int j = 0; j <= nThreads; j++) {
			index[j] = (j * N) / nThreads;
		}

	    // Fill array with random numbers
		int[] data = new int[N];
		for (int j = 0; j < data.length; j++) {
			data[j] = (int) (Math.random() * 100000);
		}

		// Create a fixed-size thread pool
		ExecutorService pool = Executors.newFixedThreadPool(nThreads);

		List<Future<Result>> futures = new ArrayList<>();

		long startTime = System.currentTimeMillis(); // Start timer

		// Submit Callable tasks to the thread pool
		for (int j = 0; j < nThreads; j++) {
			futures.add(pool.submit(new Search(data, index[j], index[j + 1])));
		}

		int freq = 0; // Total number of even numbers
		int max = Integer.MIN_VALUE; // Maximum value across all segments

	    // Get results
		for (Future<Result> f : futures) {
			Result r = f.get(); // Wait for thread to finish and get its result
			freq += r.freq; // Sum the even numbers
			if (r.max > max) {
				max = r.max; // Update global maximum if necessary
			}
		}

		long endTime = System.currentTimeMillis(); // End timer
		long runningTime = endTime - startTime;

		// Shut down the thread pool
		pool.shutdown();

		// Print final results
		System.out.println("Total Even Frequency: " + freq);
		System.out.println("Maximum Value: " + max);
		System.out.println("Running Time: " + runningTime + " millisecs (" + (runningTime / 1000.0) + " sec)");
	}
}
