package basics;

import java.util.Arrays;

public class LaunchArray8 
{

	public static void main(String[] args) 
	{
		int arr[] = new int[3];
		
		int a[] = {7,3,6,7,9,2};
		for(int data:a) {
			System.out.print(data +" ");

		}
		System.out.println();

		System.out.println("sorted arrray");
		Arrays.sort(a);
		for(int data:a) {
			System.out.print(data +" ");

		}
		
		
	}

}
