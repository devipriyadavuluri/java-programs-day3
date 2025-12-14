package presentation_class_day3;

import java.util.Scanner;

public class LargestDigit {
	public static void  nDigit(int num,int N)
	{
		int count=0;
		for(int i=0; i<=9; i++)
		{
			boolean found=false;
			int temp=num;
			while(temp!=0)
			{
				int rem=temp%10;
				if(rem==i)
				{
					found=true;
					break;
				}
				temp=temp/10;
			}
			if(found)
			{
				count++;
			}
			if(count==N)
			{
				System.out.println(i);
			}
		}
	}
	public static void main(String[]  args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num=sc.nextInt();
		System.out.println("Nth digit");
		int N=sc.nextInt();
		nDigit(num,N);

	}

}
