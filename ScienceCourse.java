public class ScienceCourse extends Courses
{
	public ScienceCourse(String courseName,String courseCode,int credit)
	{
		super(courseName,courseCode,credit);
	}
	public  void DisplayCourseInfo()
	{
		System.out.println("-----course details-----");
		System.out.println("course Name: "+super.getCourseName());
		System.out.println("course Code: "+super.getCourseCode());
		System.out.println("credits : "+super.getCredit());
	}
}