//array intersection of sorted arrays without duplicate element.

public class SortedArrayIntersectionNoDuplicates
{
	public static void main(String x[])
	{
		int[] arr = {1,2,3};
		int[] brr = {2,3,4};

		int i = 0;
		int j = 0;

		while(i<arr.length && j<brr.length)
		{
			if(arr[i] == brr[j])
			{
				System.out.println(arr[i] + " ");
				i++;
				j++;
			}
			else if(arr[i]<brr[j])
			{
				i++;
			}
			else
			{
				j++;
			}
		} 
	}
}