//sum of first natural number
package Java_Practice_Basics;
import java.util.Scanner;

public class SumOfNaturalNums {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		
		for(int i = 0 ; i <= n; i++) {
			 sum = sum + i;
		}
		
		System.out.print(sum);
	}

}
