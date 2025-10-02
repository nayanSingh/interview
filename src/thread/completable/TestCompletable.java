package thread.completable;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

class Order {
	private String name;

	Order(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}

public class TestCompletable {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		ExecutorService service = Executors.newFixedThreadPool(10);
		long startTime = System.currentTimeMillis();
		for (int i = 0; i < 10; i++) {

			Future<Order> f1 = service.submit(() -> {
				return placeOrder();
			});
			Order order1 = f1.get();// Without getting result flow will not procceed ahead means submit will block
									// main thread
			// System.out.println(order1.getName());

			Future<Order> f2 = service.submit(() -> {
				return enrichOrder(order1);
			});
			Order order2 = f2.get();
			// System.out.println(order2.getName());

			Future<String> email = service.submit(() -> {
				return sentEmial(order1);
			});
			email.get();
		}
		long endTime = System.currentTimeMillis();
		service.shutdown();
		System.out.println("Time taken by Future " + ((endTime - startTime) / 1000));

		long startTime1 = System.currentTimeMillis();
		CompletableFuture<Void> thenAccept = null;
		for (int i = 0; i < 10; i++) {
			thenAccept = CompletableFuture.supplyAsync(() -> placeOrder()).thenApply(order -> enrichOrder(order))
					.thenAccept(order -> sentEmial(order));
		}
		thenAccept.join();// CompletableFuture not block to main thread(So for time calculation here used
							// join
		long endTime1 = System.currentTimeMillis();
		System.out.println("Time taken by CompletableFuture " + ((endTime1 - startTime1) / 1000));
	}

	private static Order placeOrder() {
		try {
			Thread.sleep(1000);
			System.out.println("Order Place by " + Thread.currentThread().getName());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return new Order(Thread.currentThread().getName());
	}

	private static Order enrichOrder(Order order) {
		try {
			Thread.sleep(1000);
			System.out.println("Order Enrich by " + Thread.currentThread().getName());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return new Order(Thread.currentThread().getName());
	}

	private static String sentEmial(Order order) {
		try {
			Thread.sleep(1000);
			System.out.println("Email Send to nayan@gmail.com by " + Thread.currentThread().getName() + "for order "
					+ order.getName());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		return "Email Send to nayan@gmail.com by " + Thread.currentThread().getName() + "for order " + order.getName();
	}

}
