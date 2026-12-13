package Java_Practice_Basic;
import java.util.Scanner;
public class SecSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size:");
		int size = sc.nextInt();
		
		int [] a = new int[size];
		
		System.out.println("Enter the element:");
		for(int i = 0; i < size; i++) {
			a[i] = sc.nextInt();
		}
		
		int smallest = a[0];
		for(int i = 0; i < size; i++) {
			if(a[i] < smallest) {
				smallest = a[i];
			}
		}
		
		int SecSmallest = Integer.MAX_VALUE;
		for(int i = 0; i < size ; i++) {
			if(a[i] > smallest && a[i] < SecSmallest) {
				SecSmallest = a[i];
			}
		}
		
		System.out.println("Second Smallest:"+SecSmallest);
		sc.close();
	}

}
