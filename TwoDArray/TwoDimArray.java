package TwoDArray;

public class TwoDimArray {

	public static void main(String[] args) {
		int [][] arr = new int [3][4];
		for(int[]i:arr) {
			for(int n:i) {
				System.out.print(n+"\t");
			}
			System.out.println();
		}

	}

}
