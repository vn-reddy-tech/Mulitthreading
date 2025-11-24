package MultiThreading;

class InterruptedExceptionTask extends Thread {  // 1. Extend Thread
    public void run() {
        try {
            System.out.println("task Started.");

            while (!Thread.currentThread().isInterrupted()) {  // 2. Use interruption check
                System.out.println("Task running.......");
                Thread.sleep(2000);  // 3. sleep may throw InterruptedException
            }
        } catch (InterruptedException e) {
            System.out.println("Task was interrupted during sleep.");
        }
        System.out.println("Task exiting cleanly..");  // 4. message spelling
    }
}

public class InterruptingException {  // 5. Only main holder
    public static void main(String[] args) throws InterruptedException {
        InterruptedExceptionTask task = new InterruptedExceptionTask();
        task.start();

        Thread.sleep(3000);
        System.out.println("Main Thread will interrupt the task");
        task.interrupt();  // 6. Proper call to interrupt

        task.join();
        System.out.println("Main Thread: task finished..");
    }
}
