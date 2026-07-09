package Palindrome;
import java.util.Scanner;
public class primenumber {
	public static void main(String[]args) {
	int num;
	
	Scanner sc=new Scanner(System.in);
	System.out.println("enter number ");
	num=sc.nextInt();
	boolean isprime=true;
	if(num<=1) 
	{
		isprime=false;
		
	}
	else {
		for(int i=2;i <=  num /2;i++)
	
	if(num%i==0) {
		isprime=false;
		break;
	}
	}
	if(isprime) {
		System.out.println("prime number"+num);
	}
	else {
		System.out.println(" not prime no"+num);
		
	}
	}}

