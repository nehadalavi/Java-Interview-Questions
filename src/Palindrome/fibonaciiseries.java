package Palindrome;
import java.util.Scanner;
public class fibonaciiseries {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		int n=sc.nextInt();
		System.out.println("Fibonacci Series");
		int first=0;
		int second=1;
		for(int i =1;i<=n;i++)
		{
			
			System.out.println(first+ " ");
			int next= first+second;
			first=second;
			second=next;
			
			
		}
		
	}

}
