package MultiThreading;

class NoticeBoard {
  
    private String announcement = "Welcome!";


    public synchronized void postAnnouncement(String studentName, String message) {
        System.out.println(studentName + " is posting: " + message);
        try {
            Thread.sleep(1000);  
        } catch (InterruptedException e) {
            System.out.println(studentName + " was interrupted while posting.");
        }
        announcement = message;
        System.out.println(studentName + " finished posting.");
    }

    
    public void readAnnouncement(String studentName) {
        System.out.println(studentName + " reads: " + announcement);
    }
}

class StudentWriter extends Thread {
    private NoticeBoard board;
    private String studentName;
    private String message;

    public StudentWriter(NoticeBoard board, String studentName, String message) {
        this.board = board;
        this.studentName = studentName;
        this.message = message;
    }

    public void run() {
        board.postAnnouncement(studentName, message);
    }
}

class StudentReader extends Thread {
    private NoticeBoard board;
    private String studentName;

    public StudentReader(NoticeBoard board, String studentName) {
        this.board = board;
        this.studentName = studentName;
    }

    public void run() {
        for(int i = 0; i < 3; i++) {
            board.readAnnouncement(studentName);
            try { Thread.sleep(400); } catch (InterruptedException ignored) {}
        }
    }
}

public class NoticeBoardSyncDemo {
    public static void main(String[] args) {
        NoticeBoard board = new NoticeBoard();

        StudentWriter venkat = new StudentWriter(board, "venkat", "venkat's Event at 3 PM");
        StudentWriter narendra = new StudentWriter(board, "narendra", "narendra's Event at 5 PM");
        StudentReader reddy = new StudentReader(board, "reddy");
        StudentReader thor = new StudentReader(board, "Thor");

        venkat.start();
        narendra.start();
        reddy.start();
        thor.start();
    }
}
