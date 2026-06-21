
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalNum = 0;
        int sum = 0;
        while (true) {
            System.out.println("Type a number:");
            int number = Integer.valueOf(scanner.nextLine());
            if (number == 0) {
                break;
            }
            if (number >= 0) {
                totalNum = totalNum + 1;
                sum = sum + number;
                continue;
            }
        }
        if (sum <= 0) {
            System.out.println("Cannot calculate the average");
        } else {
            System.out.println(1.0 * sum / totalNum);
        }

    }
}
