package programs;

import java.util.Scanner;

public class Occurance {
	static void occurance(String s,int k,String c)
	{
		String res="";
		while(res.length()<k)
		{
			for(int i=0;i<s.length();i++)
			{
				if(res.length()<k)
				{
					res=res+s.charAt(i);
				}
				else {
					break;
				}
			}
		}
		System.out.println(res);
		char x=c.charAt(0);
		int count=0;
		for(int i=0;i<res.length();i++)
		{
			if(res.charAt(i)==x)
			{
				count++;
			}
		}
		System.out.println(count);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  String c=sc.nextLine(); 
  int k=sc.nextInt();

  occurance(s,k,c);
	}

}
