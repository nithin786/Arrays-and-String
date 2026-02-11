package basics;

public class LaunchTernary 
{

	public static void main(String[] args) 
	{
		int num1=42;
		int num2=44;
		int num3=2;
		
//		if(num1>num2) {
//			System.out.println("Greater number is : " +num1);
//
//		}
//		else {
//			System.out.println("Greater number is : " +num2);
//		}
//		
//		int res=(num1>num2)? num1:num2;
//		System.out.println("Greater number is : " +res);
		
//		if(num1>num2) 
//		{
//			if(num3>num2) 
//			{
//				System.out.println("Greater number is : " +num3);
//
//			}
//			else 
//			{
//				System.out.println("Greater number is : " +num1);
//
//			}
//
//		}
//		else {
//			System.out.println("Greater number is : " +num2);
//		}
		
		
		int res=(num1>num2)? (num1>num3 ? num1:num2):(num2>num3 ? num2:num3);
		System.out.println(res);



	}

}
