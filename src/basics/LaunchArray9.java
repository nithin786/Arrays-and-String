package basics;
class Telusko
{
	int courseId = 9;
	String courseName="java";
	int a;
	
	public Telusko(int a) {
		this.a=a;
	}
	@Override
	public String toString() {
		return "Telusko [courseId=" + courseId + ", courseName=" + courseName +" "+a +"]";
	}
	
	
}
public class LaunchArray9 
{

	public static void main(String[] args) 
	{
		Telusko telusko = new Telusko(4);
		System.out.println(telusko );

	}

}
