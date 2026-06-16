package programs;

import java.util.Scanner;

public class SubString1 {
	static void subStringOfLen(String s,int k)
	{	
		for(int st=0;st<=(s.length()-k);st++)
		{
			for(int en=st;en<=st+k-1;en++)
			{
				System.out.print(s.charAt(en));
			}
			System.out.println();
		}
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String s=sc.nextLine();
	int k=sc.nextInt();
	subStringOfLen(s,k);
	sc.close();
}
}
