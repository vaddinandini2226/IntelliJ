package programs;

import java.util.Scanner;

public class TwoDigitNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
   int count=0;
   int d=n;
   while(n>0)
   {
	   n=n/10;
	   count++;
	  // r=n%10;
   }
   System.out.println(count);
   if(count==3 && d%10== 0)
   {
	   System.out.println("yes");
   }
   else
   {
	   System.out.println("no");
   }
	sc.close();	  
	}

}
