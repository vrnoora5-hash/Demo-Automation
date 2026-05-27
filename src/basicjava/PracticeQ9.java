package basicjava;

import java.util.Scanner;

public class PracticeQ9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int num = 17;
//        boolean isPrime = true;
//        if (num <= 1)
//            isPrime = false;
//        else {
//            for (int i = 2; i <= num / 2; i++) 
//                if (num % i == 0) {
//                    isPrime = false;
//                    break;
//                }  }
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		boolean isPrime=true;
		if(num<=1)
		{
			isPrime=false;
		}
		else
		{
			for(int i=2;i<num;i++)
			{
				if(num%1==0)
				{
					isPrime=false;
					break;
				}
			}
			if(isPrime)
				System.out.println("Number is prime");
			else
				System.out.println("Number is not prime");
		}
	}
		

	}


