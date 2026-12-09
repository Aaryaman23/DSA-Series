package Java_Practice_Basic;
import java.util.Scanner;
public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter the size:");
			int size = sc.nextInt();
			
			int []arr = new int[size];
			System.out.println("Enter the element of array:");
			for(int i = 0; i < size; i++) {
				arr[i] = sc.nextInt();
			}
			
			//finding first largest in an array
			int largest = arr[0];
			for(int i = 0; i < size; i++) {
				if(arr[i]>largest) {
					largest = arr[i];
				}
			}
			
			//finding the second largest in an array
			int SecLarge = Integer.MIN_VALUE;
			for(int i = 0; i<size; i++) {
				if(arr[i] < largest && arr[i] > SecLarge) {
					SecLarge = arr[i];
				}
			}
			
			System.out.println("the second largest is:"+SecLarge);
			sc.close();
	}

}
