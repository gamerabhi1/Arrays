package Arrays;

public class RotetArray 
{
	public static int[] rotet(int []a,int key)
	{
		int n=a.length;
		key=key%n;
		int[] res=new int [n];
		int count=0;
		for(int i=n-key;i<n;i++)
		{
			res[count]=a[i];
			count++;
		}
		for(int i=0;i<n-key;i++)
		{
			res[count]=a[i];
			count++;
		}
		return res;
		
		
	}

	public static void main(String[] args) {
		
		int []a= {1,2,3,4,5};
		int[]res=rotet(a,2);
		for(int i=0;i<res.length;i++)
		{
			System.out.print(res[i]+" ");
		}
	}

}
