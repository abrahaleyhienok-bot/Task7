public class Team extends League {
    protected String teamName;
    protected String coachName;


    public Team(String leagueName, String teamName, String coachName) {
        super(leagueName); // Calls League(String leagueName)
        this.teamName = teamName;
        this.coachName = coachName;
    }

    public void showTeamDetails() {
        System.out.println("Team: " + teamName + " | Coach: " + coachName);
    }
}


