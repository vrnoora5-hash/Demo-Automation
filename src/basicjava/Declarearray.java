package basicjava;

import java.util.Scanner;

import sun.jvm.hotspot.gc.parallel.PSYoungGen;

public class Declarearray {

	public static void main(String[] args) {
		// ARRAY
//		int[]nums=new int[5];
//		nums[0]=10;
//		nums[1]=20;
//		nums[2]=30;
//		nums[3]=40;
//		nums[4]=50;
//		//i<5 ennum kodukkam
//		for( int i=0;i<=4;i++)
//		{
//		System.out.println(nums[i]);
//		}
		
//		//100 
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter size of array");
//		int arraySize=sc.nextInt();
//		
//		int[] arr=new int[arraySize];
//		System.out.println("Enter array elements : ");
//		
//		for(int i=0;i<=arraySize-1;i++)
//		{
//			arr[i]=sc.nextInt();
//		}
//		for(int i=0;i<arraySize;i++)
//		{
//			System.out.println(arr[i]);
//		}

		
//		//Fruits strings
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the size : ");
//		int arraySize=sc.nextInt();
//		
//		String[] fru=new String[arraySize];
//		System.out.println("Enter the name of fruits : ");
//		
//		for(int i=0;i<=arraySize-1;i++)
//		{
//			fru[i]=sc.next();
//		}
//		
//		for(int i=0;i<arraySize;i++)
//		{
//			System.out.println(fru[i]);
//		}
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the size : ");
//		int arraySize=sc.nextInt();
//		
//		
//		System.out.println("Enter the marks : ");
//		int[] marks=new int[arraySize];
//		int sum=0;
//		
//		for(int i=0;i<=arraySize-1;i++)
//		{
//			marks[i]=sc.nextInt();
//			
//		}
//		for(int i=0;i<arraySize;i++)
//		{
//			sum=sum+marks[i];
//		}
//		System.out.println("Sum of Marks = "+sum);
//		System.out.println("Average of Marks = "+sum/arraySize);
//		
		
		//Positive negative and zero
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size");
		int arraySize=sc.nextInt();
		
		int[]ar=new int[arraySize];
		int pc=0;
		int nc=0;
		int zc=0;
		System.out.println("Enter the elements");
		 for(int i=0;i<arraySize;i++)
		 {
			 ar[i]=sc.nextInt();//ar[0] 4
			 
			 if(ar[i]>0)
			 {
				 pc++;
			 }
			 else if(ar[i]<0)
			 {
				 nc++;
			 }
			 else
			 {
				 zc++;
			 }
		 }
		 System.out.println("Count of positive numbers: "+pc);
		 System.out.println("Count of negative numbers: "+nc);
		 System.out.println("Count of Zeros: "+zc);
		
		
		
		
	}

}
