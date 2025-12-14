package presentation_class_day3;

import java.util.Scanner;

public class PerfectNumber {
	public static int VerifyNumber(int number)
	{
		int sum=0;
		for(int i=1; i<=number/2; i++)
		{
			if(number%i==0)
			{
				sum=sum+i;
			}
		}
		return sum;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int number=sc.nextInt();
		int perfectDigit=VerifyNumber(number);
		if(number==perfectDigit)
		{
			System.out.println("perfectnumber:");
		}
		else
		{
			System.out.println("not perfect digit:");
		}
	}

}
