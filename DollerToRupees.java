package programs;

import java.util.Scanner;

public class DollerToRupees {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int dollar=sc.nextInt();
	float rupee=dollar*89.76f;
	System.out.println(rupee);
	sc.close();
}
}
