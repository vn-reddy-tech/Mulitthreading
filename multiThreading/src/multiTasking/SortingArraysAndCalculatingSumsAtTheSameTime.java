package multiTasking;
import java.util.Arrays;

public class SortingArraysAndCalculatingSumsAtTheSameTime {
	public static void main(String[] args) {
		
		int arr[] = {0,2,9,3,5,7,1};
		
		Thread SortThread = new Thread(() -> {
			Arrays.sort(arr);
			System.out.println("Sorting Arrays: " );
			for(int num:arr) {
				System.out.print(num + " ");
			}
			System.out.println();
		});
		
		Thread SumThread = new Thread(() -> {
			int sum = 0;
			for(int num:arr) {
				sum += num;
			}
			System.out.println("Sum of Arrays: " + sum);
		});
		
		SortThread.start();
		SumThread.start();
		
		try {
			SortThread.join();
			SumThread.join();
			
		} catch(InterruptedException e) {
			e.printStackTrace();
		}
	}

}
