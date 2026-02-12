package Arrays;

public class MaxElement {

	public static void main(String[] args) {
		int a[]= {3,2,4,5,6,8};
		int max=Integer.MIN_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(max<a[i])
			{
				max=a[i];
			}
		}
		System.out.println(max);

	}

}
