package Arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveOccuredElementArray {

	public static void main(String[] args) {
		int[]a= {1,2,1,2,3,4,1,2,3,5};
		
		Set<Integer>s=new HashSet<Integer>();
		
		for(int i=0;i<a.length;i++)
		{
			boolean issduplicate=false;
			for(int j=0;j<a.length;j++)
			{
				if(i!=j && a[i]==a[j])
				{
					issduplicate=true;
					break;
				}
				
			}
			if(!issduplicate)
			{
			s.add(a[i]);	
			}
			
			
		}

		System.out.println(s);
	}

}
