/*leetcode 704 - Binary Search */

import java.util.Scanner;
public class Q704BinarySearch
{	
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array.");
		int size = sc.nextInt();
		int[] arr = new int[size];
		
		System.out.println("Enter " + size + " elements in array.");
		for(int i=0;i<arr.length;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		//inputing the target to be found from the user.
		System.out.println("Enter the element to be found.");
		int target = sc.nextInt();

		//calling the function
		int result = search(arr,target);
		System.out.println(result);

		
	}
	
	public static int search(int arr[], int target)
	{
		int left = 0;
		int right = arr.length-1;
	
		while(left<=right)
		{
			int mid = (left+right)/2;
			if(arr[mid]==target)
			{
				return mid;
			}
			else if(target>arr[mid])
			{
				left = mid + 1;
			}
			else
			{
				right = mid - 1;
			}
		}
		return -1;
		
	}
}