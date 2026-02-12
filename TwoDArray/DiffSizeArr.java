package TwoDArray;
// different size array without passing single dimension array
public class DiffSizeArr {

	public static void main(String[] args) {
		int[][]arr = new int[3][];
		arr[0]=new int[3];
		arr[1]=new int[4];
		arr[2]=new int[5];
		for(int[]i:arr) {
			for(int n:i) {
				System.out.print(n+"\t");
			}
			System.out.println();
		}

	}

}
