package basicjava;

public class Iterativestmt2 {

	public static void main(String[] args) {
		//WHILE LOOP
		int i=1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}
		
		//count of digits
		int j=12345;
		int count=0;
		while(j>0)3rd step.1234
		{
			j=j/10;//1st step.12345/10  1234/10
			count++;//2 nd step.0+1=1  1+1=2
			
		}
		System.out.println("Count of digits=" +count);
		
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
