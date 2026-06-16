package programs;

import java.util.Scanner;

public class ThreeDigitNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n>=100 &&n<=999 && n%5==0 && n%10==0)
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
