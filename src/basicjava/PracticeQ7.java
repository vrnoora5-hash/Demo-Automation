package basicjava;

public class PracticeQ7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] numbers = {10,20,30,40,50,60,70,80,90,100};
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        double avg = sum / 10.0;
        System.out.println("Average = " + avg);

	}

}
