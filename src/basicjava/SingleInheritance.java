package basicjava;
class Parent
{
	int age;
	String name;
	
	public void parentMethod()
	{
		System.out.println("Job");
	}
}
	
	class Child extends Parent{
		int quali;
		public void childMethod()
		{
			System.out.println("Degree");
		}
	}
	

public class SingleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           Child ob=new Child();
           ob.childMethod();
           ob.parentMethod();
	}

}
