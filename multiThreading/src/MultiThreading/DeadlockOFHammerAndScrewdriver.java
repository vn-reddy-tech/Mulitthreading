package MultiThreading;
class tool{
	
}
public class DeadlockOFHammerAndScrewdriver {
public static void main(String[] args) {
	final tool hammer = new tool();
	final tool Screwdriver = new tool();
	
	Thread friend1 = new Thread(() -> {
		synchronized(hammer) {
			System.out.println("friend1 pickup the Hammmer");
			try {
				Thread.sleep(100);
				} catch (InterruptedException e) {
					
				}
			System.out.println("friend1 tr pick the Screwdriver");
			synchronized(Screwdriver) {
				System.out.println("Friend1 pickup the screwdriver");
			}
		}
	});
	
	Thread friend2 = new Thread(() -> {
		synchronized(Screwdriver) {
			System.out.println("friend2 pickup the Screwdriver");
			try {
				Thread.sleep(100);
				} catch (InterruptedException e) {
					
				}
			System.out.println("friend2 try pick the hammer");
			synchronized(hammer) {
				System.out.println("Friend2 pickup the hammer");
			}
		}
	});
	
	friend1.start();
	friend2.start();
}
}
