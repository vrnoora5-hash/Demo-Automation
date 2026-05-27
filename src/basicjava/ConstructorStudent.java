package basicjava;

public class ConstructorStudent {
	int stId;
	String stName;
	
	public ConstructorStudent(int stId,String stName)
	{
		this.stId=stId;
		this.stName=stName;
	}
	public void prntdtls()
	{
		System.out.println(stId+stName);
	}

	public static void main(String[] args) {
		ConstructorStudent ob1=new ConstructorStudent(101,"abc");
		ob1.prntdtls();
		
		ConstructorStudent ob2=new ConstructorStudent(102,"def");
		ob2.prntdtls();
		
	}
		
		

	}

}

//Create a class Bank with account number,holder and balance,
// create parameterized constructor to assign value to all the three,
//write a method to display the details,create multiple account details,create multiple account details and print the details of all.
