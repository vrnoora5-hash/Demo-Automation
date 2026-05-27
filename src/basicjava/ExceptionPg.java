package basicjava;

public class ExceptionPg {

	public static void main(String[] args) {
		// TRY CATCH
		try
		{
			int a=40,b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(Exception e)
		{
			System.out.println("Error message");
		}
		try
		{
			String name=null;
			System.out.println(name.length());
			System.out.println(name);
		}
		catch(Exception e1)
		{
			System.out.println(e1.getMessage());
		}
		System.out.println("Hello");

	}

}
