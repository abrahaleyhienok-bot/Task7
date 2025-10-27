public class League {
    protected String leagueName;

    public League(String leagueName) {
        this.leagueName = leagueName;
        System.out.println("League constructor called for: " + leagueName);
    }

    public void displayLeagueInfo() {
        System.out.println("Welcome to the " + leagueName + " League!");
    }
}

