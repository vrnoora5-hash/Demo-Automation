package basicjava;

public class Bankconstructor {
	int accno;
	String holderName;
	int balance;
	
	public Bankconstructor (int accno,String holderName,int balance)
	{
		this.accno=accno;
		this.holderName=holderName;
		this.balance=balance;
	}
	public void displaydtls()
	{
		System.out.println("Account number: "+accno);
		System.out.println("Account holder name: "+holderName);
		System.out.println("Final balance is: "+balance);
		
	}
	
	

	public static void main(String[] args) {
		//Create a class Bank with account number,holder and balance,
		// create parameterized constructor to assign value to all the three,
		//write a method to display the details,create multiple account details,create multiple account details and print the details of all.
		Bankconstructor account1=new Bankconstructor(3567878,"Nainan",678900);
		account1.displaydtls();
	}

}
