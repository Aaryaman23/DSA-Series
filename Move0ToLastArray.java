package Java_Practice_Basic;

import java.util.Scanner;

public class Move0ToLastArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int size = sc.nextInt();

        int[] a = new int[size];

        System.out.println("Enter the elements:");
        for(int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        int index = 0;

        // Move all non-zero elements to the beginning
        for(int i = 0; i < size; i++) {
            if(a[i] != 0) {
                a[index] = a[i];
                index++;
            }
        }

        // Fill remaining positions with zero
        for(int i = index; i < size; i++) {
            a[i] = 0;
        }

        // Print the final array
        System.out.println("Array after moving zeros to the end:");

        for(int i = 0; i < size; i++) {
            System.out.print(a[i] + " ");
        }

        sc.close();
    }
}