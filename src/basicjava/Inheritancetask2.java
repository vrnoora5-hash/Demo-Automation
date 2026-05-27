package basicjava;
class TVremote
	{
	public void method1()
	{
		System.out.println("tvMethod");
	}
	public void method2()
	{
		System.out.println("Remote Method");
	}
	}
class SmartTVremote extends TVremote
	{
	public void method3()
	{
		System.out.println("Smart Method");
	}
	public void method4()
	{
		System.out.println("tvhdmi");
	}
	
	}
class TV extends SmartTVremote
	{
	public void method5()
	{
		System.out.println("Method");
	}
	}

public class Inheritancetask2 {

	public static void main(String[] args) {
		TV ob=new TV();
		ob.method1();
		ob.method2();
		ob.method5();
		ob.method3();
		ob.method4();
	}

}
