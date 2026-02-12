package Arrays;

import java.util.concurrent.ForkJoinPool;

public class SecondMax {
	public static void main(String[] args) {
		
	int[]a= {7,5,8,1,9,5,2,6};
	int max_1=0;
	int max_2=0;
	
	for(int i=0;i<a.length;i++) {
		if(a[i]>max_1) {
			max_2=max_1;
			max_1=a[i];
		}else if (a[i]>max_2 && a[i]!=max_1) {
			max_2=a[i];	
		}
	}
		System.out.println(max_2);
	}
}

