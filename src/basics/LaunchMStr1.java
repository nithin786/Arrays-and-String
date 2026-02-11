package basics;

public class LaunchMStr1 
{

	public static void main(String[] args)
	{
//		StringBuffer str = new StringBuffer("Nithin");
//		System.out.println(str);
		
//		StringBuilder str = new StringBuilder("Nithin");
//		System.out.println(str);
		
		StringBuffer sb = new StringBuffer();
		System.out.println(sb.capacity());
		sb.append("nithin");
		System.out.println(sb);
		sb.append(" java");
		System.out.println(sb);
		sb.append(false);
		System.out.println(sb);
		System.out.println(sb.capacity());
		sb.append(" Devops");
		System.out.println(sb.capacity());//==>16*2+2=34
		sb.append("RajaRamMohanRoy India");
		System.out.println(sb.capacity());
		
//		StringBuilder sb = new StringBuilder();
//		System.out.println(sb.capacity());//16
		
//		sb.append("nithin");
//		System.out.println(sb);
//		sb.append(" java");
//		System.out.println(sb);
//		sb.append(false);
//		System.out.println(sb);
//		System.out.println(sb.capacity());
//		sb.append(" Devops");
//		System.out.println(sb.capacity());//==>16*2+2=34
//		sb.append("RajaRamMohanRoy India");
//		System.out.println(sb.capacity());






		

				
	}

}
