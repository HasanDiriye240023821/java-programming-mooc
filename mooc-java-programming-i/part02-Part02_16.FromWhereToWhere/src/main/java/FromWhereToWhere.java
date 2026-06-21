
import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Where to?");
        int numberTo = Integer.valueOf(scanner.nextLine());
        System.out.println("Where from?");
        int numberFrom = Integer.valueOf(scanner.nextLine());
        int i = 1;
        while (numberFrom <= numberTo) {
            System.out.println(numberFrom);
            numberFrom++;
        }
    }
}
