package Arrays;

public class DuplicateElement {
	 public static void main(String[] args) {
		 
		 int[] arr= { 2,3,5,7,8,5,3,2,1,6};
		 
		 for(int i=0; i<arr.length;i++) {
			 if (arr[i]==-1)
			 continue;
			 	for(int j=i+1; j<arr.length;j++)
			 		if(arr[i]==arr[j])
			 {
			 		System.out.println(arr[i]);
			 		arr[j]=-1;
			 		break;
			}
			 	
		 }
	 }

}
