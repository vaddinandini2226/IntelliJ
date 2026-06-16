package programs;

import java.util.Scanner;

public class Farenheit {
    static void farenheit(float celsius)
    {
    	float res=((celsius*9)/5)+32;
    	System.out.println(res);
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
float a=sc.nextFloat();
farenheit(a);
sc.close();
	}

}
