package basicjava;

public class Iterativestmt {

	public static void main(String[] args) {
		// for loop
		 
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);
		}
		
		for(int i=1;i<=10;i++)
		{
			System.out.println("Luminar");
		
		}
		
		for(char i='a';i<='z';i++)
		{
			System.out.println(i);
		}
		
		for(int i=1;i<=10;i++)
		{
			System.out.println(i +"*5=" +i*5);
			
		}
		
		//Nested for loop
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		//NESTED FOR LOOP
		for(int i=1;i<=3;i++)
		{
			
			for(int j=1;j<=i;j++)
			{
				System.out.print("*");
				
			}
			System.out.println();
		}
		
		
		//NESTED FOR LOOP
		int num=1;
		for(int i=1;i<=3;i++)
		{
			System.out.println();
			for(int j=1;j<=i;j++)
			{
				System.out.print(num +" ");num++;
			}
			
		}
			
		

		 
		
	}

}
