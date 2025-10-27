public class League {
    protected String leagueName;

    public League(String leagueName) {
        this.leagueName = leagueName;
        System.out.println("League constructor called for: " + leagueName);
    }
    public final void showRules() {
        System.out.println("\n=== League Rules ===");
        System.out.println(LeagueRules.RULE_1);
        System.out.println(LeagueRules.RULE_2);
        System.out.println(LeagueRules.RULE_3);
    }
    public void displayLeagueInfo() {
        System.out.println("Welcome to the " + leagueName + " League!");
    }
}

