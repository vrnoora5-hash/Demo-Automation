package basicjava;

public class Reverseprinting {

	public static void main(String[] args) {
		// Reverse printing
		int n=4356;
		int rev=0;
		int rem=0;
		
		while(n>0)
		{
			rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		System.out.println("Reversed number is :" +rev);
				
				
		
	}

}
