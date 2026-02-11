package basics;

import java.util.Scanner;

public class LaunchArray1 
{
	public static void main(String[] args) 
	{
		int marks[] = new int[5];
		Scanner scanner = new Scanner(System.in);
		
		for(int i=0; i<marks.length; i++) 
		{
			System.out.println("enter the marks of student "+ i);
			marks[i] =scanner.nextInt();
		}
		
		for(int i=0; i<marks.length;i++) 
		{
		     
			System.out.println("marks of the students " + marks[i]);
		}
		System.out.println();

	}
}
