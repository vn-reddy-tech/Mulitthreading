package MultiThreading;

class TicketBookingSystem {
    int availableSeats = 1;

   
    public void bookSeat(String buyerName) {
        if (availableSeats > 0) {
            System.out.println(buyerName + " sees the last seat as available.");
            try {
                Thread.sleep(100); 
            } catch (InterruptedException e) {
                System.out.println(buyerName + " was interrupted.");
            }
            availableSeats--;
            System.out.println(buyerName + " successfully booked the seat!");
        } else {
            System.out.println(buyerName + " failed to book. No seats left.");
        }
    }
}

class BookingTask extends Thread{
	private TicketBookingSystem System;
	private String buyerName;
	
	public BookingTask(TicketBookingSystem System, String buyerName) {
		this.buyerName = buyerName;
		this.System = System;
	}
	
	public void run() {
		System.bookSeat(buyerName);
	}
}

public class TicketBookingSystemRaceConditioning {
	
	public static void main(String[] args) throws InterruptedException{
		TicketBookingSystem system = new TicketBookingSystem();
		BookingTask buyer1 = new BookingTask(system, "narendra");
		BookingTask buyer2 = new BookingTask(system, "venkat");
		
		buyer1.start();
		buyer2.start();
		
		buyer1.join();
		buyer2.join();
		
		System.out.println("Final Seating Remaining: " + system.availableSeats);
	}

}
