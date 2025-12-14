package presentation_class_day3;

import java.util.Scanner;

public class FiboncciSeries {
	public static void fibonacci(int n)
	{
		// n1=0 n2=1
		// n3=1---0 1 1 2 3 5 8 
		int n1=0;
		int n2=1;
		System.out.print(n1+" "+n2);
		for(int i=2; i<n; i++)
		{
			int n3=n1+n2;
			System.out.print(n3);
			n1=n2;
			n2=n3;
		}
	
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number of iterator:");
		int n=sc.nextInt();
		fibonacci(n);
	}

}
