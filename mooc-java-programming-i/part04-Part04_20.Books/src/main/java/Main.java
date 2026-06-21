import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> book = new ArrayList<>();
        // implement here the program that allows the user to enter 
        // book information and to examine them
        while (true) {
            System.out.println("Title: ");
            String title = scanner.nextLine();
            if (title.isEmpty()) {
                break;
            }
            System.out.println("Pages: ");
            int pages = Integer.valueOf(scanner.nextLine());
            System.out.println("Publication year: ");
            int year = Integer.valueOf(scanner.nextLine());
            
            book.add(new Book(title, pages, year));
        }
        
        System.out.println("What information will be printed? ");
        String flag = scanner.nextLine();
        
        for (Book info : book) {
            if (flag.equals("everything")) {
                System.out.println(info.toString());
            }
            if (flag.equals("name")) {
                System.out.println(info.getName());
            }
        }

    }
}
