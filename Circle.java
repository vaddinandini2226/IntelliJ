package programs;

import java.util.Scanner;

public class Circle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
int r=sc.nextInt();
float pi=3.142f;
float area=pi*r*r;
System.out.printf("%.4f",area);
sc.close();

	}

}
