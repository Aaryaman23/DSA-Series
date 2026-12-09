package Java_Practice_Basic;
import java.util.Scanner;
public class Smallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size:");
		int size = sc.nextInt();
		
		int [] arr = new int[size];
		
		
		System.out.println("Enter the element:");
		for(int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		int smallest = arr[0];
		
		for(int i = 0; i < size; i++) {
			if(arr[i] < smallest) {
				smallest = arr[i];
			}
		
		}
		
		System.out.println("Smallest:"+smallest);
		sc.close();
	}

}
