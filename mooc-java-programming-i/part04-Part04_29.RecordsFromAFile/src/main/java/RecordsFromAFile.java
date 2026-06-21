
import java.nio.file.Paths;
import java.util.Scanner;

public class RecordsFromAFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Name of the file:");
        String file = scanner.nextLine();
        
        try (Scanner fileReader = new Scanner(Paths.get(file))) {
            String year = "";
            while (fileReader.hasNextLine()) {
                String row = fileReader.nextLine();
                String[] info = row.split(",");
                String name = info[0];
                int age = Integer.valueOf(info[1]);
                if (age == 1) {
                    year = "year";
                } else {
                   year = "years";
                }
                System.out.println(name + ", age: " + age + " " + year);
            }
        } catch (Exception e) {
            System.out.println("File not ");
        }

    }
}
