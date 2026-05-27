package basicjava;

import java.util.Scanner;

public class Stringmethods {

	public static void main(String[] args) {
//		// STRING METHODS
//		String s="Hello";
//		String s1="Feb Batch";
//		String s2="hello";
//		
//		//concat()
//		System.out.println(s.concat(s1));
//		
//		//equals()
//		System.out.println(s.equals(s2));//false
//		System.out.println(s.equalsIgnoreCase(s2));//true
//		
//		//contains()
//		System.out.println(s1.contains("Feb"));//true
//		
//		//toUpperCase()
//		System.out.println(s1.toUpperCase());
//		
//		//toLowerCase
//		System.out.println(s.toLowerCase());
//		
//		//length()
//		System.out.println(s.length());
//		
//		//startwith() & endwith
//		System.out.println(s1.startsWith("Feb"));//true
//		System.out.println(s1.endsWith("Batch"));//true
//		
//		//trim()
//		String s3="      hi";
//		System.out.println(s3.trim());
//		
//		//replace()
//		System.out.println(s1.replace("Feb","March"));
//		
//		//toCharArray
//		String s4="Testing";
//		char[] c=s4.toCharArray();// T e s
//		for(char temp:c)
//		{
//			System.out.println(temp);
//		}
//		
//		//split
//		String s5="Welcome to Luminar";//welcome to luminar
//		String[] st=s5.split(" ");
//		
//		for(String temp1:st)
//		{
//			System.out.println(temp1);
//		}
//		//substring()
//		System.out.println(s5.substring(3,5));
//		
		//declare string luminar and find the vowel count
//		String str="Luminar";
//		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter a String: ");
//		String s=sc.nextLine();// hello
//		int vowelCount=0;
//		char[] c=s.toCharArray();// h e l l o
//		for(char temp:c)// h e
//		{
//			if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u')
//			{
//				vowelCount++;//2
//			}
//			
//		}
//		System.out.println("Vowel count in entered string: "+vowelCount);
		
		//REVERSED STRING
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s=sc.next();//hello
		int leng=s.length();//5
		String rev="";
		for (int i=leng-1;i>=0;i--)// i=5-1=4 3 2 1 0
		{
			rev=rev+s.charAt(i);//o+l ol+l oll+e olle+h olleh
			
		}
		System.out.println("Reveresed string : "+rev);
		
//		//PALINDROME STRING
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter a string: ");
//		String s=sc.next();//hello
//		int leng=s.length();//5
//		String rev="";
//		for (int i=leng-1;i>=0;i--)// i=5-1=4 3 2 1 0
//		{
//			rev=rev+s.charAt(i);//o+l ol+l oll+e olle+h olleh
//			
//		}
//		
//		if(s.equals(rev))
//		{
//			System.out.println("Entered string is palindrome");
//		}
//		else
//		{
//			System.out.println("Entered string is not a palindrome");
//		}
//		
		
		
		
		
	    
		
	}

}
