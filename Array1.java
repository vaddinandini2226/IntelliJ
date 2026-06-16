package programs;

import java.util.Scanner;

public class Array1 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  int[] a=new int[3];
  
  for(int i=0;i<a.length;i++)
  {
	  a[i]=sc.nextInt();
	  System.out.println(a[i]);
  }
  sc.close();
	}
}
