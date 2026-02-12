package Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		int arr[]= {2,4,5,6,7,8,9};
		int key=4;
		int start=0;
		int end=arr.length-1;
		while(start<=end)
		{
			int mid=(start+end)/2;
			if(key==arr[mid])
			{
				System.out.println("enter element is present");
				break;
			}
			else if(key>arr[mid])
			{
				start=mid+1;
			}
			else
			{
				end=mid-1;
			}
			if(start>end)
				System.out.println("element is not present");
		}

	}

}
