public abstract class Courses
{
	private String courseName,courseCode;
	private int credit;
	public Courses(String courseName,String courseCode,int credit)
	{
		this.courseName=courseName;
		this.courseCode=courseCode;
		this.credit=credit;
	}
	public String getCourseName()
	{
		return courseName;
	}
	public String getCourseCode()
	{
		return courseCode;
	}
	public int getCredit()
	{
		return credit;
	}
	public abstract void DisplayCourseInfo();
}