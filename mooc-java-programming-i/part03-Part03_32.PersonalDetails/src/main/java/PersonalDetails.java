
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String longest = "";
        int sum = 0;
        double average = 0;
        int count = 0;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }
            String[] deets = input.split(",");
            if (deets[0].length() > longest.length()) {
                longest = deets[0];
            }
            sum = sum + Integer.valueOf(deets[1]);
            count++;
        }
        average = 1.0*sum/count;
        System.out.println("Longest name: " + longest);
        System.out.println("Average of the birth years: " + average);


    }
}
