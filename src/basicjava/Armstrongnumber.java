package basicjava;

public class Armstrongnumber {

	public static void main(String[] args) {
		//ARMSTRONG NUMBER
		
				int n=153;
				int temp=n;//153
				int sum=0;
				int rem=0;
				
				while(n>0)//153
				{
					rem=n%10;
					sum=sum+rem*rem*rem;
					n=n/10;
					
				}
				if(sum==temp)
				{
					System.out.println("Entered number is an armstrong number");
					
				}
				else
				{
					System.out.println("Entered number is not an armstrong number");
					
				}
				

	}

}
