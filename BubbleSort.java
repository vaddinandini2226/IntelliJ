package programs;

import java.util.Scanner;

public class BubbleSort {
	
	 static void bubbleSort(int []a)
	{
	   for(int i=0;i<a.length-1;i++)
	   {
		   for(int j=0;j<a.length-i-1;j++)
		   {
			   if(a[j]<a[j+1])
			   {
				   int temp=a[j];
				   a[j]=a[j+1];
				   a[j+1]=temp;
			   }
		   }
	   }
	   System.out.println();
	   for(int i=0;i<a.length;i++)
	     {
	    	System.out.print(a[i] +" ");
	     }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();
     int[] a=new int[n];
     for(int i=0;i<a.length;i++)
     {
    	 a[i]=sc.nextInt();
     }
     bubbleSort(a);
	}

}
