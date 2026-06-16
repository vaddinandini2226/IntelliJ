package programs;

import java.util.Scanner;

public class SubString {
      static void subString(String s)
      {
    	  //String res="";
    	  for(int len=1;len<=s.length();len++)
    	  {
    	 // int len=3;
    		  for(int st=0;st<=s.length()-len;st++)
    	     {
    			 for(int en=st;en<=(st+len)-1;en++)
    			 {
    				
    				 System.out.print( s.charAt(en));
    			 }
    			 System.out.println();
    			 
    		  }
    	  }
    	  
      }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Scanner sc=new Scanner(System.in);
   String s=sc.nextLine();
   subString(s);
   sc.close();
	}

}
