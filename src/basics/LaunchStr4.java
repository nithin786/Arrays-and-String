package basics;

public class LaunchStr4 
{

	public static void main(String[] args) 
	{
		String str = "RajaRamMohanRoy";
		int len=str.length();
		System.out.println(len);
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str.charAt(3));
		System.out.println(str.startsWith("R"));
		
		char c[]=str.toCharArray();
		for(char ch:c)
		{
			System.out.println(ch);
		}
	}
}
