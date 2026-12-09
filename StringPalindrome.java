package Java_Practice_Basic;
import java.util.Scanner;
public class StringPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string:");
		String s = sc.nextLine();
		
		char arr[] = s.toCharArray();
		
		int i = 0;
		int j = arr.length - 1;
		boolean isPalindrome = true;
		
		while(i<j) {
			if (arr[i] != arr[j]) {
				isPalindrome = false;
			}
			
			i++;
			j--;
		}
		
		if(isPalindrome) {
			System.out.println("Its Palindrome!");
		}else {
			System.out.println("Its not a palindrome!");
		}
		
	}

}
