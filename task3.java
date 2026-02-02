package arrays;
import java.util.Scanner;
public class task3 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the size of the array: ");
		int size = s.nextInt();
		int a[] = new int[size];
		System.out.println("Enter the elements: ");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		System.out.print("Enter an element to search: ");
		int search = s.nextInt();
		for(int i=0; i<a.length; i++) {
			if(search==a[i]) {
				System.out.println("index: "+(i)+" value: "+(search));
			}
		}
	}
}
