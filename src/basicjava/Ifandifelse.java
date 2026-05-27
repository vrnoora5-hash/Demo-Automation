package basicjava;

public class Ifandifelse {

	public static void main(String[] args) {
		//Decision statements
		 int a=10;
		  if(a<0)
		  {
			  System.out.println("a is a negative number");
		  }
		  else
		  {
			  System.out.println("a is a positive number");
		  }
		  
		  
			  
		  
//odd or even
		  int a1=4;
		  if (a1%2==0)
		  {
			  System.out.println("a1 is an even number");
		  }
		  else
		  {
			  System.out.println("a1 is an odd number");
		  }
		  
		  //else if
		  int x=10;
		  if(x>0)
		  {
			  System.out.println("x is positive");
		  }
		  else if(x<0)
		  {
			  System.out.println("x is negative");
		  }
		  else
		  {
			  System.out.println("x is zero");
		  }
		  
		  //a or b or c 
		  int y=10,y1=8,y2=5;
			if(y>y1&&y>y2)	
			{
				System.out.println("y is greater");
			
			}
			else if(y1>y&&y1>y2)
			{
				System.out.println("y1 is greater");
			}
			else
			{
				System.out.println("y2 is greater");
			}
			
			//age & weight
			int age=18,weight=65;
			if(age>=18) 
			{
			if(weight>=50)
			{
				System.out.println("Eligible for blood donation");
			}
			else 
			{
				System.out.println("Not eligible: under weight");
			}
			}
			else
			{
				System.out.println("Not eligible: minor");
			}
				
			}			  
	}


