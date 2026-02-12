package TwoDArray;

public class SpiralMatrix {

	public static void main(String[] args) {
		int [][] arr=spiral(5);
		for(int[] i:arr){
			for(int n:i){
				System.out.print(n+"\t");
			}
			System.out.println();
		}
	}
	private static int[][] spiral(int size) {
		int [][]arr=new int [size][size];
		int r=0,c=-1;		 // r-row, c-column
		char dir='r';		// dir-direction
		
		for(int i=1;i<=size*size;i++) {
			switch(dir) {
		case 'r':			// r-right
			c++;
			arr[r][c]=i;
			if(c==size-1-r)dir='d';
			break;
		case 'd':
			r++;
			arr[r][c]=i;
			if(r==c)dir='l';
			break;
		case 'l':
			c--;
			arr[r][c]=i;
			if(r+c==size-1)dir='u';
			break;
		case 'u':
			r--;
			arr[r][c]=i;
			if(r-c==1)dir='r';
			break;
			
			}
		}
		return arr;
	}
}
