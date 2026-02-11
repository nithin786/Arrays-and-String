package basics;

import java.util.Scanner;

public class LaunchArray4 
{
	public static void main(String[] args) 
	{
		int arr[] = new int [4];
		
		Scanner scanner = new Scanner(System.in);
		for(int i=0; i<4; i++) 
		{
			System.out.println("enter the value " + i);
			arr[i]=scanner.nextInt();
		}
		
	}
}
