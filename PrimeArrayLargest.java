package presentation_class_day3;

import java.util.Scanner;

public class PrimeArrayLargest {
	public static boolean isPrime(int number)
	{
		int count=0;
		for(int i=1; i<=number; i++)
		{
			if(number%i==0)
			{
				count++;
			}
		}
		if(count==2)
			return true;
		else
			return false;
	}
	public static int[] primeArray(int[] arr)
	{
		int count=0;
		int index=0;
		for(int i=0; i<arr.length; i++)
		{
		if(isPrime(arr[i]))
		{
			count++;
		}
		}
		int primeArray[]=new int[count];
		for(int i=0; i<arr.length; i++)
		{
		if(isPrime(arr[i]))
		{
			primeArray[index++]=arr[i];
		}
		}
		
		return primeArray;
	}
	
	public static void printArray(int[] arr)
	{
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i]+" ");
		}
	}
	public static int largestPrime(int[] arr)
	{
		int largestArr[]=primeArray(arr);
		int max=largestArr[0];
		for(int i=0; i<largestArr.length; i++)
		{
			if(largestArr[i]>max)
			{
				max=largestArr[i];
			}
			
		}
		return max;
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("enter number of elements of array"+size);
		for(int i=0; i<arr.length; i++)
		{
			arr[i]=sc.nextInt();
		}
		int prime[]=primeArray(arr);
		printArray(prime);
		System.out.println("largest prime digit:");
		System.out.println(largestPrime(prime));
				
	}

}
