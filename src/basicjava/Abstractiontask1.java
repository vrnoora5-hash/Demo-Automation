package basicjava;

import java.util.Scanner;

abstract class Bank
{
	abstract public void accountDetails();
	abstract public void balance();
	abstract public void withDraw();
	abstract public void deposit();
	
	}
class ICICI extends Bank
{
	int accntNum;
	String accountName;
	int balance=10000;
	int withDraw;
	int deposit;
	
	
	
	
	Scanner sc=new Scanner(System.in);
	

	@Override
	public void accountDetails() {
		System.out.println("Enter your account number: ");
		accntNum=sc.nextInt();
		System.out.println("Your account details:"+"\n"+accntNum+"\n"+"current balance: "+balance);
		
	}

	@Override
	public void balance() {
		System.out.println("Your final balance: "+balance);
		
	}

	@Override
	public void withDraw() {
	System.out.println("Enter withdrawal amount: ");
	int amount=sc.nextInt();
	if(amount>balance)
	{
		System.out.println("Insufficient funds");
	}
	else
	{
		balance=amount;
		System.out.println("Withdrawal successful.New Balance:"+balance);
	}
		
	}

	@Override
	public void deposit() {
		System.out.println("Amount deposited: ");
		int amount=sc.nextInt();
		balance+=amount;
		System.out.println("Deposit successful.New Balance:"+balance);
		
	}
	}

public class Abstractiontask1 {

	public static void main(String[] args) {
		ICICI account=new ICICI();
		account.accountDetails();
		account.balance();
		account.deposit();
		account.withDraw();
		

	}

}
