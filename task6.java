package arrays;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
public class task6 {
	public static void descending(){
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the size for the array: ");
		int size = s.nextInt();
		Integer a[] = new Integer[size];
		System.out.println("Enter the elements: ");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		Arrays.sort(a,Collections.reverseOrder());
		for(int i=0; i<a.length; i++) {
			System.out.println(a[i]+" ");
		}
	}
	public static void main(String[] args) {
		descending();
	}
}
