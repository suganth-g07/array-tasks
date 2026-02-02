package arrays;
import java.util.Scanner;
public class task8 {
	public static void sum() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the size for array: ");
		int size = s.nextInt();
		int a[] = new int[size];
		System.out.println("Enter the elements: ");
		for(int i=0; i<a.length; i++) {
			a[i] = s.nextInt();
		}
		int sum1 = 0;
		int sum2 = 0;
		for(int i=0; i<a.length; i++) {
			if(a[i]>=10 && a[i]<=100) {
				sum1=sum1+a[i];
			}
			else if(a[i]>0 && a[i]<10) {
				sum2=sum2+a[i];
			}
		}
		System.out.println(sum1);
		System.out.println(sum2);
		
	}
	public static void main(String[] args) {
		sum();
	}
}
