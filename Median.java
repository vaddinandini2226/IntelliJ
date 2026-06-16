package programs;

import java.util.Arrays;

//import java.util.Array;

public class Median {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int[][] a= {{5,11,20,35,45},{1,2,3,4,6},{13,15,16,19,21}};
    int[] ar= new int[3*5];
    int index=0;
    for(int i=0;i<a.length;i++)
    {  for(int j=0;j<a[i].length;j++)
        {
    	ar[index++]=a[i][j];
       }
    
    }
    for(int i=0;i<ar.length;i++)
    {
    	System.out.print(ar[i]+" ");
    }
    Arrays.sort(ar);
    System.out.println();
    for(int i=0;i<ar.length;i++)
    {
    	System.out.print(ar[i]+" ");
    }
    System.out.println();
    int medianpos=ar.length/2;
    System.out.println("median="+ar[medianpos]);
    

    

	}

}
