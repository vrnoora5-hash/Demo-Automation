package basicjava;

public class MethodPg {

	public static void main(String[] args) {
		// To call method,first create object for that inside main method:-
		MethodPg ob=new MethodPg();
		ob.add();
		ob.sub(50, 35);
		System.out.println(ob.mul());
		System.out.println(ob.div(200, 10));
	    ob.circleArea();
	    ob.rectangleArea(5, 4);
	    System.out.println(ob.triangleArea());//or double triangleArea=ob.triangleArea()
	    System.out.println(ob.squareArea(5));
		

	}
//	Method with returntype and with parameters
	public int squareArea(int a)
	{
		
		int s=a*a;
		return s;
		
	}
//	Method with returntype and without parameters
	public double triangleArea()
	{
		double a=0.5;
		int b=10;
		int c=20;
		double d=a*b*c;
		return d;
	}
//	method without returntype and without parameters
	public void circleArea()
	{
		int r=5;
		double area=Math.PI*r*r;
		System.out.println(area)	;	

	}
//	Method without returntype and with parameters
	public void rectangleArea(int a,int b)
	{
		int area=a*b;
		System.out.println(area);
		
	}

	
//	// method without returntype and without parameters
//	//To create method:-
	public void add()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println(c);
	}
//	// method without returntype and with parameters
//	//to create method without returntype and with parameters:-
	public void sub(int a,int b)
	{
		int c=a-b
		System.out.println(c);
	}
//	//method with returntype and without parameters
	public int mul()
	{
		int a=10,b=20;
		int c=a*b;
		return c;
	}
//	//method with return type and with parameters
	public double div(int a,int b)
	{
		double c=a/b;
		return c;
	}
	//circle=3.14*r*r
	//rectangle=l*b
	//triangle=0.5*b*h
	//square=a*a
	
	
	//CIRCLE AREA
	// method without returntype and without parameters
	
	
}
