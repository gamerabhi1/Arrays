package Arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {

	public static void main(String[] args)
	{

		int []a= {1,2,1,2,1,2,3,2,3,2,4,2,5,5};
		Set<Integer>s=new HashSet<Integer>();
		for(int i=0;i<a.length;i++)
		{
			s.add(a[i]);
		}
		System.out.println(s);

//		int [][]a= {{1,2,3,4},{1,2,3,4},{1,2,3,4}};
//		Set<Integer>s=new HashSet<Integer>();
//		for(int i=0;i<a.length;i++)
//		{
//			for(int j=i;j<a[i].length;j++)
//			{
//				s.add(a[i][j]);
//			}
//		}
//		System.out.println(s);
//		System.out.println(s.size());
	}

}
