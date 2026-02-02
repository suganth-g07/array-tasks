package arrays;
import java.util.Scanner;
public class task2 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int a[]= new int[3];
		System.out.println("Enter the marks: ");
		for(int i=0; i<a.length; i++) {
				a[i]=s.nextInt();
		}
		
		int b=0;
		
		for(int i=0; i<a.length; i++) {
			if(a[i]>=85 && a[i]<=100) {
				b=b+a[i];
				System.out.println(a[i]+" Excellent!");
			}
			else if(a[i]>=75 && a[i]<85) {
				b=b+a[i];
				System.out.println(a[i]+" Distinction");
			}
			else if(a[i]>=60 && a[i]<75) {
				b=b+a[i];
				System.out.println(a[i]+" First Class");
			}
			else if(a[i]>=40 && a[i]<60) {
				b=b+a[i];
				System.out.println(a[i]+" Pass");
			}
			else {
				b=b+a[i];
				System.out.println(a[i]+" Poor");
			}
		}
		System.out.println("the average marks of the 3 subjects are: "+(b/3));
	}
}
