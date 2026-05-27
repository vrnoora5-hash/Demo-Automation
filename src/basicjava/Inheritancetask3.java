 import oopsjava.ACSMD;
package basicjava;
class Member
{
String name;
int age;
long phoneno;
String address;
long salary;
public void printDetails()
	{
	  System.out.println("Name: "+name);
	  System.out.println("Age: "+age);
	  System.out.println("Mobile number: "+phoneno);
	  
			              
	}
}
class Employee extends Member
{
	String specialisation;
}
class Manager extends Member
{
	String dept;
}
	

public class Inheritancetask3 {

	public static void main(String[] args) {
		Manager ob=new Manager();
		ob.name="Noora";
		ob.age=23;
		ob.phoneno=6778888890l;
		ob.address="Aluva";
		ob.salary=50000;
		ob.printDetails();
		System.out.println("Department : "+(ob.dept="Testing"));
		

		public class MethodCreation extends ACSMD{

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				
			// Creating a method
//				//Access Modifier
//				ACSMD ob1= new ACSMD();
//				ob1.accessmodifier2=1;
		
		

	}

}
