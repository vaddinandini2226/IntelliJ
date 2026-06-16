package programs;

import java.util.Scanner;
class Calculate
{
	static void discount(float i,float s,float t,float n)
	{
		float d1,d2=0;
		d1=((i*0.07f)+(s*0.03f)+(t*0.02f)+(n*0.01f));
		float sum=i+s+t+n;
		if(sum<25000) {
			System.out.println("nill");
		}
		else if(sum>25000 && sum<=50000) {
			d2=sum*0.05f;
			
		}
		else if(sum>50000 && sum<=100000)
		{
			d2=sum*0.07f;
			
		}
		else
		{
			d2=sum*0.1f;
		}
		if(d1>d2)
		{
			System.out.println("d1 is best "+d1+" > " +d2);
		}
		else
		{
			System.out.println("d2 is best "+d2+" > "+d1);
		}
		
	}
}

public class Discount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Scanner sc=new Scanner(System.in);
   System.out.println("enter the amount for iron");
   float iron=sc.nextFloat();
   System.out.println("enter the amount for steel");
   float steel=sc.nextFloat();
   System.out.println("enter the amount for tungsten");
   float tungsten=sc.nextFloat();
   System.out.println("enter the amount for nickel");
   float nickel=sc.nextFloat();
   
   Calculate.discount(iron, steel, tungsten, nickel);
   sc.close();
   
	}

}
