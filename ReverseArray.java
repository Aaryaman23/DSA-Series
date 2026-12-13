package Java_Practice_Basic;
import java.util.Scanner;
public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size:");
		int size = sc.nextInt();
		
		int []a = new int[size];
		System.out.println("Enter the element:");
		for(int i=0; i<size; i++) {
			a[i] = sc.nextInt();
		}
		
		int i = 0;
		int j = size-1;
		
		while(i<j) {
			int temp = a[i];
			a[i] = a[j];
			a[j] = temp;
			
			i++;
			j--;
		}
		
		System.out.print("Reversed array :");
		for(int k=0; k<size; k++) {
			System.out.print(a[k]+"");
		}
	}

}
