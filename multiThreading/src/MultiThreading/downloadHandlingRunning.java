package MultiThreading;

class DownloadingTask implements Runnable {
    private String fileName;
    public DownloadingTask(String fileName) {
        this.fileName = fileName;
    }
    public void run() {
        System.out.println("Start downloading..." + fileName);
        try {
            Thread.sleep(2000);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Completed downloading " + fileName);
    }
}

class HandlingTask implements Runnable {
    private int userId;
    public HandlingTask(int userId) {
        this.userId = userId;
    }
    public void run() {
        System.out.println("Handling request for User " + userId);
        try {
            Thread.sleep(3000);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("completed request for User " + userId);
    }
}

class RunningBackground implements Runnable {
    public void run() {
        System.out.println("Starting background job....");
        try {
            Thread.sleep(4000);
        } catch(InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("background job finished");
    }
}

public class downloadHandlingRunning {
    public static void main(String[] args) {
        Thread DownloadingTask1 = new Thread(new DownloadingTask("file.zip"));
        Thread DownloadingTask2 = new Thread(new DownloadingTask("file.pdf"));
        Thread HandlingTask1 = new Thread(new HandlingTask(101));
        Thread HandlingTask2 = new Thread(new HandlingTask(102));
        Thread RunningBackgroundTask = new Thread(new RunningBackground());

        DownloadingTask1.start();
        DownloadingTask2.start();
        HandlingTask1.start();
        HandlingTask2.start();
        RunningBackgroundTask.start();

        // Optional: To wait for all threads to complete
        try {
            DownloadingTask1.join();
            DownloadingTask2.join();
            HandlingTask1.join();
            HandlingTask2.join();
            RunningBackgroundTask.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
