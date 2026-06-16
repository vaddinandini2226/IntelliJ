package programs;

public class BoundaryElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   int[][] a= {
		   {1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,17,18,19,20},{21,22,23,24,25}
   };
   for(int i=0;i<a.length;i++)
   {
   	for(int j=0;j<a[i].length;j++)
   	{
   		System.out.println(a[i][j]);
   	}
   }
   

  int i=0,j=0;
   for(i=0;i<a.length;i++)
   {
	   System.out.print(a[i][j]+" ");
   }
   i=a.length-1;
   for(j=1;j<a[i].length;j++)
   {
	   System.out.print(a[i][j]+" ");
   }
   j=a[i].length-1;
   for(i=a[i].length-2;i>=0;i--)
   {
	   System.out.print(a[i][j]+" ");
   }
   i=0;
   for(j=a[i].length-2;j>=0;j--)
   {
	   System.out.print(a[i][j]+" ");
   }
	}

}
