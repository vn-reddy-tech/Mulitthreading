package MultiThreading;

class BankAccount {
	int balance = 10000990;
	
	public void withdraw(int amount,String name) {
		if(balance >= amount) {
			System.out.println(name + "is withdrawing " + amount);
			try {
				Thread.sleep(2000);
			} catch(InterruptedException e) {
				System.out.println(name + " was Interrupted");
			}
			balance -= amount;
			System.out.println(name + " has withdraw " + amount + " , remaining Balance: " + balance);
		} else {
			System.out.println(name+ " fail to withdraw " + amount + " because of insufficent balance of funds! Remaining balance: " + balance) ;
		}
	}
}

class withdrawTask extends Thread {
	private BankAccount account;
	private int amount;
	private String name;
	
	public withdrawTask(BankAccount account, int amount, String name) {
		this.account = account;
		this.amount = amount;
		this.name = name;
		
	}
	
	public void run() {
		account.withdraw(amount, name);
	}
}
public class BankAccountInterruption {
public static void main(String[] args) throws InterruptedException{
	
	BankAccount account = new BankAccount();
	withdrawTask user1 = new withdrawTask(account, 5000, "User");   
	withdrawTask user2 = new withdrawTask(account, 7000, "Sibling"); 
	
  user1.start();
  user2.start();
  
  user1.join();
  user2.join();
  
  System.out.println("Final Balance: " + account.balance);

}
}
