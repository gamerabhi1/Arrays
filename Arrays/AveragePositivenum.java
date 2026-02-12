package Arrays;

public class AveragePositivenum {
	 public static void main(String[]args) {
		 int[]arr= {-3,-2,0,7,-20,12,-11};
		 int sum=0;
		 int count=0;
		 
		 for(int i=0;i<arr.length;i++) {
			 if(arr[i]>0) {
				 sum=sum+arr[i];
				 count++;
			 }
		 }
		 if(count>0) {
			 double average=(double)sum/count;
		
		System.out.println("Average of postive no. is"+" "+average);
			 
		 }
		 else {
			System.out.println("No Positive no. in this array.");
		}
	 }

}
