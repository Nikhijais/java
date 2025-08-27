package student;

public class Student {
	public int RollNumber;
	private String Name;
	protected String Department;
	char Section;
	static String CollegeName="KIET";
	public Student (int RollNumber,String Name,String Department,char Section) {
		this.RollNumber = RollNumber;
		this.Name =Name;
		this.Department= Department;
		this.Section=Section;
	}
	public Student() {
		
	}
	public Student(Student obj) {
		this.RollNumber = obj.RollNumber;
		this.Name =obj.Name;
		this.Department= obj.Department;
		this.Section=obj.Section;
	}
	public void studying(int No_of_hours) {
		System.out.println("the student is studying for "+No_of_hours+" hours");
	}
	public void playing() {
		System.out.println("Student is playing");
	}
	public void displayInfo() {
		System.out.println("The name of the student is "+Name);
	}
public static void main(String args[]) {
	Student student1 = new Student(1,"rohan","ai",'c');

//	student1.Department="AI";
//	student1.Name="Rohan";
//	student1.RollNumber=1;
//	student1.Section='C';
	student1.displayInfo();
	Student student3=new Student(student1);
	student3.Name="aman";
	student3.displayInfo();
	
}
public void payfee() {
	System.out.println("The student"+Name+"has paid the tution fee")
}
}