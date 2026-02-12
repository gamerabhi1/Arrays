package TwoDArray;
// Add Anti-Daignoal element of Matrix
public class AntiDaigonalMatrix {

//	public static void main(String[] args) {
//		int[][]arr= {{1,2,3},{4,5,6},{7,8,9}};
//		int sum=0;
//		int len=arr.length;
//		for(int i=0;i<len;i++) {
//			sum+=arr[i][len-1-i];
//		}
//		System.out.println(sum);
//
//	}
//
//}

	//Add Diagonal and Anti Diagonal Element of Matrix
	
	public static void main(String[] args) {
		int[][]arr= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		int len=arr.length;
		for(int i=0;i<len;i++) {
			sum+=arr[i][i];
		if(len % 2!=0 && i== len/2)continue;
		sum+= arr[i][len-1-i];
	}
		System.out.println(sum);
		
	}
}