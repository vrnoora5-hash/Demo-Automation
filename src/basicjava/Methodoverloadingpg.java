package basicjava;

public class Methodoverloadingpg {
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}
	public void add(double a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	

	public static void main(String[] args) {
		Methodoverloadingpg ob=new Methodoverloadingpg();
		ob.add();
		ob.add(5, 6);
		ob.add(2.5, 25.5);

	}

}
