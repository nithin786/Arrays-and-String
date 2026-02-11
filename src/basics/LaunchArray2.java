package basics;
import java.util.Scanner;
public class LaunchArray2 
{
	public static void main(String[] args) 
	{
		int arr[][] = new int [3][4];
		Scanner scanner = new Scanner(System.in);
		
		for(int i=0; i<arr.length; i++) 
		{
			for(int j=0; j<arr[i].length; j++) 
			{
				System.out.println("class of " +i+ " marks of student "+j);
				arr[i][j]=scanner.nextInt();
			}
		}
		System.out.println("marks of the students are : ");

		for(int i=0; i<arr.length; i++) 
		{
			for(int j=0; j<arr[i].length; j++) 
			{
				System.out.print(arr[i][j] +" ");
				
			}
			System.out.println();

		}
	}

}
