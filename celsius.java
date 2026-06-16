package programs;

import java.util.Scanner;

public class celsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		double celsius=((a-32)*5.0)/9;
		celsius=(int)celsius;
		System.out.printf("%.4f",celsius);
		
sc.close();
	}

}
