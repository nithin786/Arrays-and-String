package basics;

//import com.sun.org.apache.bcel.internal.generic.NEW;

public class LaunchWrapper 
{

	public static void main(String[] args)
	{
		int a = 10;
		System.out.println("a : " + a);
		
		//Integer bInteger=new Integer(12);
		Integer i=Integer.valueOf(133);
		System.out.println(i);
		
		int n1=98;
		Integer n2=n1;//AutoBoxing:-->converting premitive data type into wrapper class object 
		
		Integer n3=Integer.valueOf(n1);//Boxing:-->converting premitive data type into wrapper class object 
		
		Integer x=Integer.valueOf(42);
		int z=x; //Autounboxing
		int y=x.intValue(); //unboxing
		
		
		

	}

}
