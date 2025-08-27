package exam;
import student.Student;

public class Examplesstudentexam extends Student{
	public static void main (String args[]) {
	Student s1 =new Student(5,"Nikhil","AIML",'c');
			Examplesstudentexam obj = new Examplesstudentexam();
			obj.Department="CS";
			s1.displayInfo();

}
}