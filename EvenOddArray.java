package Java_Practice_Basic;
import java.util.Scanner;
public class EvenOddArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of an array:");
		int size = sc.nextInt();
		
		//taking input
		int [] a = new int[size];
		System.out.println("Enter the element:");
		for(int i = 0; i < size; i++) {
			a[i] = sc.nextInt();
		}
		
		int evenCount = 0, oddCount = 0;
		//counting even and odd
		for(int i=0; i<size; i++) {
			if(a[i] % 2 == 0) {
				 evenCount++;
			}else if(a[i]%2!=0){
				 oddCount++;
			}else {
				break;
			}
			
		}
		System.out.println("The even numbers are:"+evenCount);
		System.out.println("The odd numbers are:"+oddCount);

		sc.close();
	}

}
