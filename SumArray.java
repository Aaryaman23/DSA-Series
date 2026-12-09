package Java_Practice_Basic;
import java.util.Scanner;
public class SumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of array:");
		int size = sc.nextInt();
		
		int [] arr = new int[size];
		System.out.println("Enter the elements of array:");
		for(int i = 0; i<size; i++) {
			arr[i] = sc.nextInt();
		}
		int sum = 0;
		for(int i = 0; i<size ; i++) {
			sum = sum + arr[i];
		}
		
		System.out.println("The sum of array is:"+sum);
	}

}
