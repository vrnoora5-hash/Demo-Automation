package basicjava;

public class Objectpg {
	int empId;
	String empName;
	String empDesn;
	
	public void printDetails()
	{
	System.out.println(empId);
	System.out.println(empName);
	System.out.println(empDesn);
	}
	public void concatNameDesn()
	{
		System.out.println(empName+ " "+empDesn);
	}

	public static void main(String[] args) {
		Objectpg emp1=new Objectpg();
		emp1.empId=101;
		emp1.empName="Noora";
		emp1.empDesn="Test Engineer";
		emp1.printDetails();
		emp1.concatNameDesn();
		
		Objectpg emp2=new Objectpg();
		emp2.empId=102;
		emp2.empName="Sadiya";
		emp2.empDesn="Test Engineer";
		emp2.printDetails();
		

	}

}
