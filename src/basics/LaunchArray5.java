package basics;
class Alpha

{
	int courseid;
	String coursename;
}
public class LaunchArray5 {

	public static void main(String[] args) 
	{
		Alpha [] telusko = new Alpha[3];
		telusko[0]= new Alpha();
		telusko[1]= new Alpha();
		telusko[2]= new Alpha();
		
		telusko[0].courseid=1;
		telusko[0].coursename="devops";
		
		telusko[1].courseid=2;
		telusko[1].coursename="java";
		
		telusko[2].courseid=3;
		telusko[2].coursename="spring";
		
		
		System.out.println(telusko[0].courseid);
		System.out.println(telusko[0].coursename);
		

	}

}
