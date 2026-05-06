public class Unisystm
{
	public static void main(String []args)
	{
		Univercity uoj=new Univercity();
		MathCourse m1=new MathCourse("pure maths","pm102s3",3);
		ScienceCourse s1=new ScienceCourse("chemistry","cm106s2",2);
		EnglishCourse e1=new EnglishCourse("english","Eng107s2",2);
		HistoryCourse h1=new HistoryCourse("lanka History","hsr108s3",3);
		ComputerCourse c1=new ComputerCourse("java","jv112s3",3);
		Student sml=new Student("shamil","csc093");
		Student ajml=new Student("akjmal","csc098");
		
		sml.addCourse(m1);
		sml.addCourse(s1);
		sml.addCourse(e1);
		uoj.addStudent(sml);
		uoj.addStudent(ajml);
		uoj.showStudentwithCourse();
	}
}