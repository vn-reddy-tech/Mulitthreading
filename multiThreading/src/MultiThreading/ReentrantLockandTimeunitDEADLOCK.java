package MultiThreading;
import java.util.concurrent.locks.ReentrantLock;
import java.io.PrintStream;
import java.util.concurrent.TimeUnit;

public class ReentrantLockandTimeunitDEADLOCK {
private static final ReentrantLock resource1 = new ReentrantLock();
private static final ReentrantLock resource2 = new ReentrantLock();


public static void main(String[] args) {
	  Thread t1 = new Thread(() -> {
          try {
              if (resource1.tryLock(500, TimeUnit.MILLISECONDS)) {
                  System.out.println("T1 acquired resource1");
                  Thread.sleep(100);
                  System.out.println("T1 trying to acquire resource2");
                  if (resource2.tryLock(500, TimeUnit.MILLISECONDS)) {
                      try {
                          System.out.println("T1 acquired resource2");
                      } finally {
                          resource2.unlock();
                      }
                  } else {
                      System.out.println("T1 could not acquire resource2, giving up!");
                  }
                  resource1.unlock();
              } else {
                  System.out.println("T1 could not acquire resource1, giving up!");
              }
          } catch (InterruptedException e) {
              e.printStackTrace();
          }
      });
	  
	  Thread t2 = new Thread(() -> {
          try {
              if (resource1.tryLock(500, TimeUnit.MILLISECONDS)) {
                  System.out.println("T2 acquired resource1");
                  Thread.sleep(100);
                  System.out.println("T2 trying to acquire resource2");
                  if (resource2.tryLock(500, TimeUnit.MILLISECONDS)) {
                      try {
                          System.out.println("T2 acquired resource2");
                      } finally {
                          resource2.unlock();
                      }
                  } else {
                      System.out.println("T2 could not acquire resource2, giving up!");
                  }
                  resource1.unlock();
              } else {
                  System.out.println("T2 could not acquire resource1, giving up!");
              }
          } catch (InterruptedException e) {
              e.printStackTrace();
          }
      });
	  
	  t1.start();
	  t2.start();
}
}
