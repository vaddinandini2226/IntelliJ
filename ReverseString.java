package programs;

import java.util.Scanner;

public class ReverseString {
	static void reverse(String s)
	{
		String res="";
		for(int i=s.length()-1;i>=0;i--)
		{
			res=res+s.charAt(i); 
		}
		System.out.println(res);
		if(s.equals(res))
		{
			System.out.println("polindrome");
		}
		else
		{
			System.out.println("not polindrome");
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
   String s=sc.nextLine();
   reverse(s);
	}

}
