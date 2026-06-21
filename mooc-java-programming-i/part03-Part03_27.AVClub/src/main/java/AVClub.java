
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String string = scanner.nextLine();
            if (string.equals("")) {
                break;
            }
            String[] sentence = string.split(" ");
            for(int i = 0; i < sentence.length; i++) {
                if (sentence[i].contains("av")) {
                    System.out.println(sentence[i]);
                }
            }
        }
        


    }
}
