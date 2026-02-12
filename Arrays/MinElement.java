package Arrays;

public class MinElement {
	public static void main(String[] args) {
		int a[]= {3,2,4,5,6,8};
		int min=Integer.MAX_VALUE;
		for(int i=0;i<a.length;i++)
		{
			if(min>a[i])
			{
				min=a[i];
			}
		}
		System.out.println(min);

	}

}



