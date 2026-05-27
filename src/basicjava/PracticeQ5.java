package basicjava;

public class PracticeQ5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {1, 2, 3, 4, 5, 6};
        int evenSum = 0, oddSum = 0;
        for (int num : numbers) {
            if (num % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }
        System.out.println("Sum of even: " + evenSum);
        System.out.println("Sum of odd: " + oddSum);

	}

}
