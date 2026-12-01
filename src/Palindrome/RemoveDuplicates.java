package Palindrome;

import java.util.Scanner;

public class RemoveDuplicates {
	public static void main (String[]args)
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter Size of  Array");
		int n=sc.nextInt();
		int arr[]= new int[n];
		System.out.println("Enter a Array Element");
		for(int i =0;i<n;i++)
		{
			arr[i] = sc.nextInt();
		}
		 System.out.println("Rmoving a duplicates" );
		for(int i =0;i<n;i++)
		{
			boolean isduplicates=false;
		for(int j=0;j<i;j++) {
			if (arr[i]==arr[j] ){
				 isduplicates	= true;
				 break;
			}	
		}
			if(!isduplicates)
			{
		      System.out.println(arr[i]+" ");
			}
		}	
	}
}
