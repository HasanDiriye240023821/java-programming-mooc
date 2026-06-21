
import java.nio.file.Paths;
import java.util.Scanner;

public class IsItInTheFile {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String foundFlag = "Not found.";

        System.out.println("Name of the file:");
        String file = scanner.nextLine();

        System.out.println("Search for:");
        String searchedFor = scanner.nextLine();
        
        try (Scanner fileReader = new Scanner(Paths.get(file))) {
            while (fileReader.hasNextLine()) {
                String row = fileReader.nextLine();
                if (row.equals(searchedFor)) {
                    foundFlag = "Found!";
                    System.out.println(foundFlag);
                }
            }
            
            if (foundFlag.equals("Not found.")) {
                System.out.println(foundFlag);
            }
            
        } catch (Exception e) {
            System.out.println("Reading the file " + file + " failed.");
        }

    }
}
