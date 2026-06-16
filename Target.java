package programs;

public class Target {
	
	static boolean matrix(int[][] a,int target)
	{
		int i=0,j=a[0].length-1;
	    while(i<a.length && j>=0)
	    {
	    	if(target==a[i][j])
	    	{
	    		//System.out.println("true");
	    		return true;
	    	}
	    	else if(target < a[i][j])
	    	{
	    		j--;
	    	}
	    	else
	    	{
	    		i++;
	    	}
	    }
	    return false;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    int[][] a= {
    		{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24}
    };
    int target=5;
System.out.println( Target.matrix(a, target));
    
    
    
	}

}
