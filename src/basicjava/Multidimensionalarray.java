package basicjava;

import java.util.Scanner;

public class Multidimensionalarray {

	public static void main(String[] args) {
		// MULTIDIMENSIONAL ARRAY
		Scanner sc=new Scanner(System.in);
		int[][] ar=new int[2][3];
		//ar[0][0]=10;
		System.out.println("Enter the array elements");
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<3;j++)
			{
				ar[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(ar[i][j]+" ");
			}
			System.out.println();
		}
		
		
		

	}

}
