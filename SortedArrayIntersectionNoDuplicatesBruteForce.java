/*//array intersection of sorted arrays without duplicate element.(brute force approach)
*/

public class SortedArrayIntersectionNoDuplicatesBruteForce
{
	public static void main(String x[])
	{
		int arr[] = {3};
		int brr[] = {2,3,4,5,6,7,8,9,10};

		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<brr.length;j++)
			{
				if(brr[j]>arr[i])
				{
					break;
				}
				if(arr[i]==brr[j])
				{
					System.out.println(arr[i] + " ");
					break;
				}
			}
		}
	}
}