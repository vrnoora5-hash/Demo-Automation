package basicjava;

public class PracticeQ10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {10, -5, 0, 7, -2, 0, 3};
        int pos = 0, neg = 0, zero = 0;
        for (int num : numbers) {
            if (num > 0)
                pos++;
            else if (num < 0)
                neg++;
            else
                zero++;
        }
        System.out.println("Positive: " + pos);
        System.out.println("Negative: " + neg);
        System.out.println("Zeros: " + zero);

	}

}
