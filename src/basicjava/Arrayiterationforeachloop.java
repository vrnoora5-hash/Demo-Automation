package basicjava;

import java.util.Scanner;

public class Arrayiterationforeachloop {

	public static void main(String[] args) {
		// For each loop
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int size=sc.nextInt();
		String[] names=new String[size];
		sc.nextLine();
		System.out.println("Enter the names: ");
		
		for(int i=0;i<size;i++)
		{
			names[i]=sc.nextLine();
		}
		//FOR EACH LOOP
		for(String temp:names)
		{
			System.out.println(temp);
		}

	}

}
