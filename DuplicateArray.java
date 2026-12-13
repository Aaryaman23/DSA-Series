package Java_Practice_Basic;
import java.util.Scanner;
public class DuplicateArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size = sc.nextInt();
		
		int [] a = new int [size];
		
		System.out.println("Enter the elements:");
		for(int i = 0; i < size; i++) {
			a[i] = sc.nextInt();
		}
		
		int duplicate = 0;
		for(int i = 0; i <size; i++) {
			for(int j = i+1; j <size; j++) {
				if(a[i] == a[j]) {
					 duplicate = a[j];
				}
			}
		}
		
		System.out.println("The duplicate element is:"+duplicate);
		sc.close();
	}

}
