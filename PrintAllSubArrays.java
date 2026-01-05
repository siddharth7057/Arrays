//print all sub arrays of a array.

public class PrintAllSubArrays
{	
	public static void main(String x[])
	{
		int[] arr = {-4,2,3,6,1};
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i;j<arr.length;j++)
			{
				for(int k=i;k<=j;k++)
				{
					System.out.print(arr[k] + " ");
				}
				System.out.println();
			}
		}
	}
}