package Java_Practice_Basic;
import java.util.Scanner;
public class CountFreqArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array:");
		int size = sc.nextInt();
		
		int[] a = new int[size];
		
		boolean [] visited = new boolean[a.length];
		
		System.out.println("Enter the element:");
		for(int i = 0; i < size; i++) {
			a[i] = sc.nextInt();
		}
		
		int i;
		int j;
		
		for( i = 0; i < size; i++) {
			if(visited[i] == true) {
				continue;
			}
			
			int count=1;
			
			for(j = i+1; j <size; j++) {
				if(a[i] == a[j]) {
					count++;
					visited[j] = true;
				}
			}
			System.out.println(a[i] + " occurs " + count + " times");
		}
		
		sc.close();
	}

}
