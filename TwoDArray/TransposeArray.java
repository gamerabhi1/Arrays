package TwoDArray;

import java.util.Arrays;

public class TransposeArray {

	public static void main(String[] args) {
			int[][]arr= {{1,2,3},{4,5,6},{7,8,9}};
			System.out.println("Original Array:");
	        for (int[] i : arr) {
	            System.out.println(Arrays.toString(i));
	        }
	        {
	        	System.out.println();
	        	System.out.println("Transpose Array:");
	        }
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					System.out.print(arr[j][i]+"\t");
				}
				System.out.println();
			}
	         
	}

}
