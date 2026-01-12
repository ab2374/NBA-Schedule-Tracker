import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class NBATracker {

    public static void main(String[] args) throws FileNotFoundException {
        NBATracker nba = new NBATracker();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select an option: ");
        System.out.println("1: Games on a specific date");
        System.out.println("2: Games for a specific team");
        System.out.println("3: Games for a team in the next 5 days");
        System.out.println("4: When two teams play each other");
        int option = scanner.nextInt();
        scanner.nextLine();  

        if (option == 1) {
            System.out.println("Enter the date (yyyy-mm-dd): ");
            String date = scanner.nextLine();
            nba.gamesOfDay(date);
        } else if (option == 2) {
            System.out.println("Enter the team name: ");
            String team = scanner.nextLine();
            nba.allTeamGames(team);
        } else if (option == 3) {
            System.out.println("Enter the team name: ");
            String team = scanner.nextLine();
            System.out.println("Enter the date (yyyy-mm-dd): ");
            String currentDate = scanner.nextLine();
            nba.fiveDays(team, currentDate);
        } else if (option == 4) {
            System.out.println("Enter the first team name: ");
            String team1 = scanner.nextLine();
            System.out.println("Enter the second team name: ");
            String team2 = scanner.nextLine();
            nba.teamMatchups(team1, team2);
        } else {
            System.out.println("Invalid option.");
        }

        scanner.close();
    }

    public void gamesOfDay(String date) throws FileNotFoundException {
        File file = new File("NBA2025.in");
        Scanner fileScanner = new Scanner(file);
        int total = 0;

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            if (line.startsWith(date)) {
                System.out.println(line);
                total++;
            }
        }
        System.out.println("There are " + total + " NBA games on " + date + "!" );
        fileScanner.close();
    }

    public void allTeamGames(String team) throws FileNotFoundException {
        File file = new File("NBA2025.in");
        Scanner fileScanner = new Scanner(file);
        int total = 0;

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            if (line.contains("," + team + ",")) {
                System.out.println(line);
                total++;
            }
        }
        System.out.println("The " + team + " play a total of " + total + " NBA games during the regular season");
        System.out.println("Gooooooooo " + team + "!!!!!!!!!!");
        fileScanner.close();
    }

    public void fiveDays(String team, String currentDate) throws FileNotFoundException {
        File file = new File("NBA2025.in");
        int total = 0;

        for (int i = 0; i < 5; i++) {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String date = line.split(",")[0];

                if (date.equals(currentDate) || line.contains("," + team + ",")) {
                    System.out.println(line);
                    total++;
                }
            }
            fileScanner.close();
        }

        System.out.println("The " + team + " play a total of " + total + " NBA games in the next 5 days!");
        System.out.println("Gooooooooo " + team + "!!!!!!!!!!");
    }

    public void teamMatchups(String team1, String team2) throws FileNotFoundException {
        File file = new File("NBA2025.in");
        Scanner fileScanner = new Scanner(file);
        int total = 0;

        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            if (line.contains("," + team1 + ",") && line.contains("," + team2 + ",")) {
                System.out.println(line);
                total++;
            }
        }
        System.out.println("The " + team1 + " and the " + team2 + " play a total of " + total + " games this season!");
        fileScanner.close();
    }
}