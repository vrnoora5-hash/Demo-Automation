package basicjava;
class Parent1
{
	public void job()
	{
		System.out.println("Prime Minister");
	}}
class Son extends Parent1
{

	@Override
	public void job() {
		System.out.println("Navy");
		super.job();//To display the method 
// Parent1 without creating its object in the main method
	}
	}

public class MethodoverridingPg {

	public static void main(String[] args) {
	Son ob=new Son();
	ob.job();

	}

}
