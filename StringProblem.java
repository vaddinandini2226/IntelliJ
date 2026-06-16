package programs;

import java.util.Arrays;
import java.util.Scanner;

public class StringProblem {
	static boolean check(String s1,String s2)
	{ String  temp="";
	  for(int i=0;i<s1.length();i++)
	  {
        if(s1.charAt(i)!=' ')
        {
        	temp=temp+s1.charAt(i);
        }
	  }
	  s1=temp;
	  temp="";
	  for(int i=0;i<s2.length();i++)
	  {
        if(s2.charAt(i)!=' ')
        {
        	temp=temp+s2.charAt(i);
        }
	  }
	  s2=temp;
	  
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		System.out.println(s1);
		System.out.println(s2);
		char[] c1=s1.toCharArray();
		char[]  c2=s2.toCharArray();
		 Arrays.sort(c1);
		Arrays.sort(c2);
		 s1=new String(c1);
		 s2=new String(c2);
		 if(s1.equals(s2))
		 {
			 return true;
		 }
		 else
		 {
			 return false;
		 }
		
		
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String s1=sc.nextLine();
	String s2=sc.nextLine();
	System.out.println(check(s1,s2));
	//check(s1,s2);
	sc.close();
}
}
