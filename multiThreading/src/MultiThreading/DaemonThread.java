package MultiThreading;

class LoggerDaemon extends Thread{
	public void run() {
		while(true) {
			System.out.println("Logging System event....");
			try {
				Thread.sleep(1000);
			}catch(InterruptedException e) {
				System.out.println("Logging the System at the correct time!");
			}
		}
	}
}

public class DaemonThread {
	public static void main(String[] args) {
		LoggerDaemon daemon = new LoggerDaemon();
		daemon.setDaemon(true);
		daemon.start();
		
		System.out.println("Main app is running....");
		try {
			Thread.sleep(400);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("main app is finished . and LoggingDaemon will stop Automatically");
	}

}
