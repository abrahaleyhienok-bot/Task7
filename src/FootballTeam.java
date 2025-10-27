public class FootballTeam extends Team {
    private int totalPlayers;

    public FootballTeam(String leagueName, String teamName, String coachName, int totalPlayers) {
        super(leagueName, teamName, coachName);
        this.totalPlayers = totalPlayers;
    }

    @Override
    public void showTeamDetails() {
        // Use 'super' to call the parent method first
        super.showTeamDetails();
        System.out.println("Total Players: " + totalPlayers);
    }
    public void celebrateWin() {
        System.out.println(teamName + " celebrates their victory in the " + leagueName + "!");
    }
}


