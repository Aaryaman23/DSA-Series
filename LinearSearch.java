package Java_Practice_Basic;
import java.util.Scanner;
public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array:");
		int size = sc.nextInt();
		
		int[] a = new int[size];
		
		System.out.println("Enter the elements of the array:");
		for(int i = 0; i < size ; i++) {
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the element that to find:");
		int target = sc.nextInt();
		
		for(int i = 0; i<size; i++) {
			if(a[i] == target) {
				System.out.println("The target element found at index:"+i);
			}
		}
	}

}
