package programs;

import java.util.Scanner;

public class ToUpperCase {
	static String toUpperCase(String s)
	{   String res="";
		for(int i=0;i<s.length();i++)
		{  char c=s.charAt(i);
			if(c>=65 && c<=90)
			{
				res=res+c;
			}
			else
			{
				res=res+(char)(c-32);
			}
		}
		return res;
	}
	static String toLowerCase(String s)
	{   String res="";
	for(int i=0;i<s.length();i++)
	{  char c=s.charAt(i);
		if(c>=97 && c<=122)
		{
			res=res+c;
		}
		else
		{
			res=res+(char)(c+32);
		}
	}
	return res;
		
	}
	static String trim(String s)
	{   String res="";
	for(int i=0;i<s.length();i++)
	{  char c=s.charAt(i);
		if(c==' ')
		{
			res=res;
		}
		else
		{
			res=res+(char)c;
		}
	}
	return res;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Scanner sc=new Scanner(System.in);
 String s=sc.nextLine();
 System.out.println(toUpperCase(s));
 System.out.println(toLowerCase(s));
 System.out.println(trim(s));
	}

}
