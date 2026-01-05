//find the maximum sum of subarray(Brute force approach).

public class MaxSubArraySumBruteForce
{
	public static void main(String x[])
	{
		int[] arr = {-4,2,3,6,1};
		int maxSum = Integer.MIN_VALUE;
			
		for(int i=0;i<arr.length;i++)
		{
			int sum = 0;
			for(int j=i;j<arr.length;j++)
			{
				sum = sum + arr[j];
				if(sum>maxSum)
				{
					maxSum = sum;
				}
			}
			
		}
		System.out.println("Maximum Sum of the subarray is " + maxSum);
	}
}