/*Q10. Write a program in java to find the maximum repeating number in a given array.
The array range is [0..n-1] and the elements are in the range [0..k-1] and k<=n..
 Expected Output:
 The given array is:
 2 3 3 5 3 4 1 7 7 7 7
 The maximum repeating number is: 7
*/

public class FindMaxRepeatingNumber
{
	public static void main(String x[])
	{
		int maxCount = -1;
		int maxElement = -1;
		int[] arr = {2,3,3,5,3,4,1,7,7,7,7};
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==-1)
			{
				continue;
			}
			int count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i] == arr[j])
				{
					count++;
					arr[j]=-1;
				}
			}
			if(count>maxCount)
			{
				maxCount = count;
				maxElement = arr[i];
			}
			
		}
		System.out.println("Element occurring most times in the array is : "+maxElement);
		System.out.println(maxElement + " has a frequency of " + maxCount);
	}
}