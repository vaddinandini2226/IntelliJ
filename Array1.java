package pgms;

import java.util.Arrays;
import java.util.Scanner;

//import programs.BubbleSort;

public class Array1 {
	static void rotatedArray(int []a,int k)
	{
		int[] res=new int[a.length];
		for(int i=0;i<res.length;i++)
		{
			res[i]=a[(i+k)%(a.length)];
		}
		System.out.println(Arrays.toString(res));
		
	}
	static void mergeArray(int[] a,int[] b)
	{
		int i=0,j=0,k=0;
		int[] res=new int[a.length+b.length];
		while(i<a.length && j<b.length)
		{
			if(a[i]<b[j])
			{
				res[k]=a[i];
				i++;
				k++;
			}
			else
			{
				res[k]=b[j];
				j++;
				k++;
			}
		}
		while(i<a.length)
		{
			res[k]=a[i];
			i++;
			k++;
		}
		while(j<b.length)
		{
			res[k]=b[j];
			j++;
			k++;
		}
		System.out.println(Arrays.toString(res));
	}
	static void buubbleSort(int[] a)
	{
		for(int i=0;i<a.length-1;i++)
		{
			for(int j=0;j<a.length-i-1;j++)
			{
				if(a[j]>a[j+1])
				{
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
	}
	static void maxMin(int[] a)
	{
		int max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println(max+" "+min);
	}
	static void secondMax(int []a)
	{
		int max1=Integer.MIN_VALUE,max2=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>max1)
			{
				max2=max1;
				max1=a[i];
			}
			else if(a[i]>max2 && a[i]!=max1)
			{
				max2=a[i];
			}
		}
		System.out.println(max2);
	}
	static void secondMin(int []a)
	{
		int min1=Integer.MAX_VALUE,min2=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min1)
			{
				min2=min1;
				min1=a[i];
			}
			else if(a[i]<min2 && a[i]!=min1)
			{
				min2=a[i];
			}
		}
		System.out.println(min2);
	}
	static void duplicate(int []a)
	{
		int count=1;
		for (int i = 0; i < a.length-1; i++) {
			if(a[i]==a[i+1])
			{
				count++;
			}
			else
			{
				System.out.println(count);
				if(count>1)
				{
					System.out.println(a[i]+" "+count);
				}
				count=1;
			}
		}
//		System.out.println(count);
		if(count>1)
		{
			System.out.println(a[a.length-1]+" "+count);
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
//		int m=sc.nextInt();
//		int[] b=new int[m];
//		for(int i=0;i<b.length;i++)
//		{
//			b[i]=sc.nextInt();
//		}
//		rotatedArray(a, 2);
//		mergeArray(a, b);
//		buubbleSort(a);
//		maxMin(a);
//		secondMin(a);
		duplicate(a);
		sc.close();
	}

}
