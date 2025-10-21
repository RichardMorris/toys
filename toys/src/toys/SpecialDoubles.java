package toys;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class SpecialDoubles {

	public SpecialDoubles() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		float f0 = 16777215.0f;
		System.out.println(f0);
		float f1 = 16777216.0f;
		System.out.println(f1);
		float f2 = 16777217.0f;
		System.out.println(f2);
		float f3 = 16777218.0f;
		System.out.println(f3);
		System.out.println(f1*4);
		float f = 16777210.0f * 2;
		for(int i = 0; i < 100; i++) {
			f = Math.nextUp(f);
			System.out.println(f);
		}
		// a list of a thousand random doubles
		System.exit(0);
		List<Double> collection = new ArrayList<>();
		int num_eles = 1000000;
		for (int i = 0; i < num_eles; i++) {
			collection.add(Math.random());
		}
		long start = System.currentTimeMillis();
		double sum = collection.parallelStream().mapToDouble(Double::doubleValue).sum();
		long end = System.currentTimeMillis();
		System.out.println(sum / 1000);
		System.out.println("Time: " + (end - start) + " ms");
		double sum2 = collection.parallelStream().mapToDouble(Double::doubleValue).sum();
		System.out.println(sum2 / 1000);
		System.out.println("Time: " + (System.currentTimeMillis() - end) + " ms");

		for (int k = 0; k < 10; k++) {
			ExecutorService service = Executors.newFixedThreadPool(20);
			CountDownLatch latch = new CountDownLatch(num_eles);
			start = System.currentTimeMillis();
			AtomicInteger sum3 = new AtomicInteger(0);
			for (int i = 0; i < num_eles; i++) {
				int j = i;
				service.execute(() -> {
					sum3.getAndAdd(j);
					latch.countDown();
				});
			}
			try {
				latch.await();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			end = System.currentTimeMillis();
			System.out.println(sum3);
			System.out.println("AI Time: " + (end - start) + " ms");
			service.shutdown();
		}

		for (int k = 0; k < 10; k++) {
			ExecutorService service = Executors.newFixedThreadPool(20);
			start = System.currentTimeMillis();
			CountDownLatch latch = new CountDownLatch(collection.size());
			AtomicReference<Double> sum5 = new AtomicReference<Double>(0.0);
			for(var ele : collection)  {
				service.submit(() -> {
					sum5.getAndAccumulate(ele, (a, b) -> a + b);
					latch.countDown();
				});
			}
			try {
				latch.await();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Double sum4 = sum5.get();
			end = System.currentTimeMillis();
			System.out.println(sum4 / 1000);
			System.out.println("ARD Time: " + (end - start) + " ms");
			service.shutdown();
		}

		class DoubleContainer {
			double value;

			public DoubleContainer(double value) {
				this.value = value;
			}
			void add(double d) {
				value += d;
			}
			
			public double get() {
				return value;
			}

			public String toString() {
				return Double.toString(value);
			}
		}
		for (int k = 0; k < 10; k++) {
			ExecutorService service = Executors.newFixedThreadPool(20);
			start = System.currentTimeMillis();
			CountDownLatch latch = new CountDownLatch(collection.size());
			DoubleContainer sum5 = new DoubleContainer(0.0);
			for(var ele : collection)  {
				service.submit(() -> {
					sum5.add(ele);
					latch.countDown();
				});
			}
			try {
				latch.await();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			end = System.currentTimeMillis();
			System.out.println(sum5.get() / 1000);
			System.out.println("DC Time: " + (end - start) + " ms");
			service.shutdown();
		}

		double last = 0.0;
		for (int i = 0; i < 256; i++) {
			long l1 = i;
			long l2 = (l1 << 8) + i;
			long l3 = (l2 << 8) + i;
			long l4 = (l3 << 8) + i;
			long l5 = (l4 << 8) + i;
			long l6 = (l5 << 8) + i;
			long l7 = (l6 << 8) + i;
			long l8 = (l7 << 8) + i;
			double d = Double.longBitsToDouble(l8);
			System.out.printf("%d\t%d\t%016x\t%s\t%6.3f%n", l1, l8, l8, Double.toString(d), d / last);
			last = d;
		}
	}

}
