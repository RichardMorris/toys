package concurent;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Once implements Runnable {
	private static Semaphore signal = new Semaphore(1,true);
	private static boolean done=false;	

	@Override
	public void run() {
		if(done)
			return;
		signal.acquireUninterruptibly();
		if(done) {
			signal.release();
			return;
		}
		doTrick(); // actually run the task
		done=true;
		signal.release();
		return;
	}

	static int result; // Result of running the task
	static int count;  // number of times its been called

	/**
	 * The task we only want to run once
	 */
	public void doTrick() {
		++count;
		Random rnd = new Random();
		for(int i=0;i<10000;++i) {
			result += rnd.nextInt(100);
		}
		try {
			Thread.sleep(1000); // just to ensure all thread start
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		ExecutorService executor = Executors.newFixedThreadPool(10);
		for(int i=0;i<5;++i) { // multiple instances
			final Once task = new Once();
			for(int j=0;j<5;++j) { // multiple calls of same instance
				executor.submit(() -> {
					task.run();
					System.out.println("Result "+Once.result+" count "+Once.count);
				} );
			}
		}
		executor.shutdown();
		try {
			executor.awaitTermination(1, TimeUnit.MINUTES);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}			
	}
}
