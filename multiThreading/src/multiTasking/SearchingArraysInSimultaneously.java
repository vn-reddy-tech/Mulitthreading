package multiTasking;

public class SearchingArraysInSimultaneously {
	
	public static void main(String[] args) {
		
		int []arr1 = {2,3,5,6,7};
		int [] arr2 = {89,78,90,78,67};
		
		int search1 = 3;
		int search2 = 91;
		
		Thread search1Threads = new Thread (() -> {
			boolean found = false;
			
			for(int num: arr1) {
				if(num == search1) {
					found = true;
				}
			}
			System.out.println("Search for " + search1 + " in Arr1 " + (found? "Found" : "NotFound"));
		});
		
		Thread search2Threads = new Thread (() -> {
			boolean found = false;
			
			for(int num: arr2) {
				if(num == search2) {
					found = true;
				}
			}
			System.out.println("Search for " + search2 + " in Arr1 " + (found? "Found" : "NotFound"));
		});
		
	   search1Threads.start();
	   search2Threads.start();
	   
	   try {
		   search1Threads.join();
		   search1Threads.join();
	   } catch(InterruptedException e) {
		   e.printStackTrace();
	   }
	}

}
