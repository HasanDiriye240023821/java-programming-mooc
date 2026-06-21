
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("File:");
        String file = scanner.nextLine();
        System.out.println("Team:");
        String team = scanner.nextLine();
        try (Scanner fileReader = new Scanner(Paths.get(file))) {
            int playCount = 0;
            int wins = 0;
            int losses = 0;
            while (fileReader.hasNextLine()) {
                String row = fileReader.nextLine();
                String[] info = row.split(",");
                String homeTeam = info[0];
                String awayTeam = info[1];
                int homePoints = Integer.valueOf(info[2]);
                int awayPoints = Integer.valueOf(info[3]);
                if (row.contains(team)) {
                    playCount++;
                }
                if (info[0].equals(team) && homePoints > awayPoints || info[1].equals(team) && awayPoints > homePoints) {
                    wins++;
                } else if (info[0].equals(team) && homePoints < awayPoints || info[1].equals(team) && awayPoints < homePoints){
                    losses++;
                }
            }
            System.out.println("Games: " + playCount);
            System.out.println("Wins: " + wins);
            System.out.println("Losses: " + losses);
        } catch (Exception e) {
            System.out.println("File not recognised");
        }

    }

}
