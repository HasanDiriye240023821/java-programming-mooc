
import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give a number:");
        int number = Integer.valueOf(scanner.nextLine());
        int multi = 0;
        int answer = 1;
        while (multi < number) {
            answer = answer * (multi + 1);
            multi++;
            System.out.println("answer = " + answer);
        }
        System.out.println("Factorial: " + answer);

    }
}
