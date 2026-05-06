import java.util.ArrayList;
import java.util.List;
public class Univercity
{
	private List<Student> students;
	public Univercity()
	{
		this.students=new ArrayList<>();
	}
	public void addStudent(Student s)
	{
		students.add(s);
	}
	public void showStudentwithCourse()
	{
		for(Student s:students)
		{
			s.stuInfo();
			s.showAllcourse();
		}
	}
}