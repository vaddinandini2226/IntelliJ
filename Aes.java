package programs;

import java.util.Scanner;

public class Aes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int l=sc.nextInt();
     int h=sc.nextInt();
     for(int i=l;l<=h;l++)
     {   int count=0;
    	 for(int j=1;j<=10;j++)
    	 {
    		
    		 if(i%j==0)
    		 {
    			 count++;
    		 }
    		 if(count==4)
    		 {
    			 System.out.print(i+" ");
    		 }
    	 }
     }
	}

}
