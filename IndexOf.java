package programs;

import java.util.Scanner;

public class IndexOf {
      static int lastindexOf(String s,char c)
      {   
    	  for(int i=s.length()-1;i>=0;i--)
    	  {
    		  if(s.charAt(i)==c)
    		  {
    			  return i;
    		  }
    	  }
    	  return -1;
      }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  char c=sc.nextLine().charAt(0);
  System.out.println(lastindexOf(s,c));
System.out.println(  s.indexOf(c));
	}

}
