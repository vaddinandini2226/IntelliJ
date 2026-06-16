package programs;

import java.util.Scanner;

public class CountCharacter {
	static int countCharacter(String c,String s)
	{   
		char x=c.charAt(0);
	
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==x)
			{
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
String s=sc.nextLine();
String c=sc.nextLine();
System.out.println(countCharacter(c,s));
sc.close();
	}

}
