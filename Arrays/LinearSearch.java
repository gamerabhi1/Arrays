package Arrays;

public class LinearSearch {

	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50,60,70,80,90};
		int key=30;
		boolean flag= true;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==key)
			{
				flag=false;
				System.out.println("element is found   "+  i);
				break;
			}
		}
		if(flag)
			System.out.println("element is not found");

	}

}
