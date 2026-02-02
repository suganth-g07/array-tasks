package arrays;
import java.util.Scanner;
import java.util.Arrays;
public class task5 {
	public static void ascending() {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the size of the array: ");
		int size = s.nextInt();
		int a[] = new int[size];
		System.out.println("Enter the elements: ");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		Arrays.sort(a);
		for(int i=0; i<a.length; i++) {
			System.out.print(a[i]+" ");
		}
	}
	public static void main(String[] args) {
		ascending();
	}
}
