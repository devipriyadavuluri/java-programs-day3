package presentation_class_day3;

import java.util.Scanner;

public class DupicateString {
	public static char[] duplicateElement(String str)
	{
		char ch[]=str.toCharArray();
		int k=0;
		char unique[]=new char[ch.length];
		boolean isfound[]=new boolean[ch.length];
		for(int i=0; i<ch.length; i++)
		{
			if(!isfound[i])
			{
				int count=1;
				for(int j=0; j<ch.length; j++)
				{
					if(ch[i]==ch[j])
					{
						isfound[j]=true;
						count++;
						
					}
				}
				if(count==2)
				unique[k++]=ch[i];
			}
		}
		return unique;
	}
	public static void printChar(char[] ch)
	{
		for(int i=0; i<ch.length; i++)
		{
			System.out.print(ch[i]);
		}
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String:");
		String str=sc.next();
		char[] Duplicate=duplicateElement(str);
		printChar(Duplicate);
		
	}

}
