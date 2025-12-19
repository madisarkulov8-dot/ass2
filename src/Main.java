import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Sport football = new Sport("Football", 22);

        System.out.print("Enter player name: ");
        String name = scanner.nextLine();

        System.out.print("Enter player age: ");
        int age = scanner.nextInt();

        Player player1 = new Player(name, age, football);
        ProPlayer player2 =
                new ProPlayer("Alex", 28, football, 5000);

        SportsClub club = new SportsClub("Elite Sports Club");
        club.addPlayer(player1);
        club.addPlayer(player2);

        System.out.println("\n--- ALL PLAYERS ---");
        System.out.println(club);

        System.out.println("\n--- SEARCH PLAYER ---");
        Player found = club.findPlayerByName(name);
        System.out.println(found);

        System.out.println("\n--- FILTER (age > 20) ---");
        System.out.println(club.getPlayersOlderThan(20));

        System.out.println("\n--- SORT BY AGE ---");
        club.sortPlayersByAge();
        System.out.println(club);
    }
}
