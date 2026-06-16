package programs;

import java.util.Scanner;
import java.util.Stack;

public class Balanced_paranthesis {
      
	static boolean balanced(String s)
	{   Stack<Character>  st=new Stack<Character>();
		for(int i=0;i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c=='['||c=='{'||c=='(')
			{
				st.push(c);
			}
			else
			{
				if(st.isEmpty())
				{
					return false;
				}
				char top=st.pop();
				if((top=='(' && c!=')')||(top=='{' && c!='}')||(top=='[' && c!=']'))
				{
					return false;
				}
				
			}
			
		}
		return st.isEmpty();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Scanner sc=new Scanner(System.in);
   String s=sc.nextLine();
   System.out.println(balanced(s));
	}

}
