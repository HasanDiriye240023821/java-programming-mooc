
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        // implement here a program that reads user input
        // until the user enters 9999
        while (true) {
            int number = Integer.valueOf(scanner.nextLine());
            if(number == 9999) {
                break;
            }
            numbers.add(number);
        }
        
        // after that, the program prints the smallest number
        // and its index -- the smallest number
        // might appear multiple times
        int smallest = numbers.get(0);
        int indices = 0;
        
        for (int index = 0; index < numbers.size(); index++) {
            if (smallest > numbers.get(index)) {
                smallest = numbers.get(index);
            }
        }
                        System.out.println("Smallest number: " + smallest);
        for (int i = 0; i < numbers.size(); i++) {
            if (numbers.get(i) == smallest) {
                indices = i;
                System.out.println("Found at index : " + indices);
            }

        }



        
    }
}
