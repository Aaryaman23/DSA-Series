package Java_Practice_Basic;

import java.util.Scanner;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the String:");
		String n = sc.nextLine();
		
		char arr[] = n.toCharArray();
		
		int i = 0;
		int j = arr.length-1;
		
		while(i<j) {
			char temp = arr[j];
			arr[j] = arr[i];
			arr[i] = temp;
			
			i++;
			j--;
		}
		
		String reverse = new String(arr);
		System.out.println("Reverse:"+reverse);
		sc.close();
	}

}
