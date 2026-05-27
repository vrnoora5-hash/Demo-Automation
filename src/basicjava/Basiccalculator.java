package basicjava;

public class Basiccalculator {

	public static void main(String[] args) {
		// Basic calculator
		
		int a=5,b=4;
		char c='+';
		switch(c)
		{
		    case '+':System.out.println(a+b);
		    break;
		    case '-':System.out.println(a-b);
		    break;
		    case '*':System.out.println(a*b);
		    break;
		    case '/':System.out.println(a/b);
		    break;
		    default:System.out.println("Invalid");
		}

	}

}
