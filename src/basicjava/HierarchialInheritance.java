package basicjava;
class Animals
    {
	public void animalMethod()
	{
		System.out.println("Animal Method");
	}
	}
class Lion extends Animals
	{
	public void lionMethod()
	{
		System.out.println("Lion Method");
	}
	}
class Tiger extends Animals
	{
	public void tigerMethod()
	{
		System.out.println("Tiger Method");
	}
	}




public class HierarchialInheritance {

	public static void main(String[] args) {
	Lion ob=new Lion();
	ob.lionMethod();
	ob.animalMethod();
	
	Tiger ob1=new Tiger();
	ob1.tigerMethod();
	ob1.animalMethod();

	}

}
