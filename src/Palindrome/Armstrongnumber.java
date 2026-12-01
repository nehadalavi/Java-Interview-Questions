package Palindrome;

import java.util.Scanner;

public class Armstrongnumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your no.");
		
		int n = sc.nextInt();
		int original=n;
		int sum=0;
		int rem = 0;
		while(n>0) {
			 rem=n%10;
			sum=sum+(rem*rem*rem);
			n=n/10;
			
		}
		
		if(original==sum) {
			System.out.println("Armstrong number");
		}
		else {
			System.out.println(" Not Armstrong number");
		}
		
		
	}

}
