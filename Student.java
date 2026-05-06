import java.util.ArrayList;
import java.util.List;
public class Student
{
	private String name;
	private String id;
	private List <Courses> course;
	public Student (String name,String id)
	{
		this.name=name;
		this.id=id;
		this.course=new ArrayList<>();
		
	}
	public void addCourse(Courses c)
	{
		int max=2;
		if(course.size()<max)
		{
			course.add(c);
		}
		else
		{
			System.out.println("student can be associated with a maximum of two courses");
		}
	}
	public void stuInfo()
	{
		System.out.println("-----student details-----");
		System.out.println("Name: "+name);
		System.out.println("id : "+id);
		
	}
	public void showAllcourse()
	{
		for(Courses c:course)
		{
			c.DisplayCourseInfo();
		}
	}
}