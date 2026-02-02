package arrays;
import java.util.Scanner;
public class task7 {
	public static void duplicate() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the size for the array: ");
		int size = s.nextInt();
		int a[] = new int[size];
		System.out.println("Enter the elements: ");
		for(int i=0; i<a.length; i++) {
			a[i]=s.nextInt();
		}
		
		for(int i=0; i<a.length; i++) {
			for(int j=i+1; j<a.length; j++) {
				if(a[i] == a[j]) {
					System.out.println(a[i]);
					break;
				}
			}
		}
		}
	
	public static void main(String[] args) {
		duplicate();
	}
}
