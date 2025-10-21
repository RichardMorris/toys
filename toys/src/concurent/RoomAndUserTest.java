package concurent;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Flow.Subscriber;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.SubmissionPublisher;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

public class RoomAndUserTest {

	static class Notification {
		String message;

		Notification(String message) {
			this.message = message;
		}

		@Override
		public String toString() {
			return message;
		}
	}

	static class User extends SubmissionPublisher<Notification> {
		String name;

		User(String message) {
			this.name = message;
		}

		public void great(String message) {
			this.submit(new Notification(message));
		}

		@Override
		public void close() {
			super.close();
			System.out.println("User " + name + " is closing");
		}

		@Override
		public String toString() {
			return name;
		}
	}

	static class Room {
		String name;
		Map<User, UserSubscriber> subscriptions = new HashMap<>();
		List<String> messages = new ArrayList<>();
		Room(String message) {
			this.name = message;
		}


		public void process(User user, Notification item) {
			messages.add(user + ": " + item);
		}

		public void addUser(User user) {
			var sub = new UserSubscriber(this, user);
			user.subscribe(sub);
			subscriptions.put(user, sub);
		}

		public void removeUser(User user) {
			var sub = subscriptions.get(user);
			if (sub != null) {
				sub.cancel();
				subscriptions.remove(user);
			}
		}
		@Override
		public String toString() {
			return "Room [" + name + "]";
		}

	}

	static class UserSubscriber implements Subscriber<Notification> {
		private Subscription subscription;
		Room room;
		User user;

		public UserSubscriber(Room room, User user) {
			super();
			this.room = room;
			this.user = user;
		}

		@Override
		public void onSubscribe(Subscription subscription) {
			this.subscription = subscription;
			subscription.request(1);
		}

		@Override
		public void onNext(Notification item) {
			room.process(user, item);
			subscription.request(1);
		}

		@Override
		public void onError(Throwable throwable) {
			throwable.printStackTrace();
		}

		@Override
		public void onComplete() {
		}

		public void cancel() {
			subscription.cancel();
		}

	}

	@Test
	public void test_add_and_remove_users() {
		Room room = new Room("Living Room");
		User alice = new User("Alice");
		User bob = new User("Bob");
		room.addUser(alice);
        assertEquals(1,room.subscriptions.size()); // check that alice is in the room
        assertEquals(1,alice.getSubscribers().size()); // check that alice is subscribed
        
        alice.great("Hello"); // alice sends a message
        // wait for the message to be processed
        ForkJoinPool.commonPool().awaitQuiescence(1000, TimeUnit.MILLISECONDS);
        assertEquals(1,room.messages.size());
        assertEquals("Alice: Hello", room.messages.get(0));
        room.messages.clear();
        
        room.addUser(bob); // add a second user
        bob.great("Hi");	// bob sends a message
        ForkJoinPool.commonPool().awaitQuiescence(1000, TimeUnit.MILLISECONDS);
        assertEquals(1,room.messages.size());
        assertEquals("Bob: Hi", room.messages.get(0));
        room.messages.clear();

        alice.great("Hello"); // alice sends a message
        // wait for the message to be processed
        ForkJoinPool.commonPool().awaitQuiescence(1000, TimeUnit.MILLISECONDS);
        assertEquals(1,room.messages.size());
        assertEquals("Alice: Hello", room.messages.get(0));
        room.messages.clear();

        assertEquals(1,alice.getSubscribers().size()); // check that alice is subscribed
        assertEquals(2,room.subscriptions.size()); // check that alice and bob is still subscribed

        room.removeUser(alice);
        ForkJoinPool.commonPool().awaitQuiescence(1000, TimeUnit.MILLISECONDS);
        assertEquals(0,alice.getSubscribers().size()); // check that alice is no longer subscribed
        assertEquals(1,room.subscriptions.size()); // check that bob is still subscribed
	}
	
}
