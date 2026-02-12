package TwoDArray;

public class MatrixMultiply {

	public static void main(String[] args) {
		int [][] a= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
				};
		int [][] b= {
				{1,2,3},
				{4,5,6},
				{7,8,9}
				};
		
		int [][] c= Multiply(a,b);
		for(int[] i:c) {
			for(int n:i){
				System.out.println(n+"\t");
			}
			System.out.println();
		}
	}

	public static int[][] Multiply(int[][] a, int[][] b) {
		int len=a.length;
		int [][] c=new int[len][len];
		for(int i=0;i<len;i++) {
			for(int j=0;j<len;j++) {
				for(int k=0;k<len;k++) {
					c[i][j]+= a[i][k]* b[k][j];
				}
			}
		}
		return c;
	}

}
