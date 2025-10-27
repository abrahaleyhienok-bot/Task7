public class Main {
    public static void main(String[] args) {

        League premierLeague = new League("Premier League");
        FootballTeam manchesterUnited = new FootballTeam("Premier League", "Manchester United", "Erik ten Hag", 25);

        System.out.println("\n=== Using instanceof ===");
        System.out.println("Is manchesterUnited an instance of FootballTeam? " + (manchesterUnited instanceof FootballTeam));
        System.out.println("Is manchesterUnited an instance of Team? " + (manchesterUnited instanceof Team));
        System.out.println("Is manchesterUnited an instance of League? " + (manchesterUnited instanceof League));
        System.out.println("Is premierLeague an instance of Team? " + (premierLeague instanceof Team));

        System.out.println("\n=== Demonstrating super and final ===");
        manchesterUnited.displayLeagueInfo();
        manchesterUnited.showTeamDetails();
        manchesterUnited.showRules();
        manchesterUnited.celebrateWin();
    }
}

