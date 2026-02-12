package Arrays;

import java.util.Arrays;

public class ZeroShiftLeft {
	public static void main(String[] args) {
		int[]a= {1,0,5,0,4,6,0,8,0,7,0};
		int[] b=new int[a.length];
		int j=b.length-1;
		
		for(int i=a.length-1;i>=0;i--) {
			if(a[i]!=0) {
				b[j]=a[i];
				j--;
			}
		}
		System.out.println(Arrays.toString(b));
	}

}
