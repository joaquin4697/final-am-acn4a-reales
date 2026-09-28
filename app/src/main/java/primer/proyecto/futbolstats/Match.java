package primer.proyecto.futbolstats;

import java.io.Serializable;

public class Match implements Serializable {
    private String homeTeam;
    private String awayTeam;
    private int homeScore;
    private int awayScore;
    private String date;
    private String league; // <--- Nuevo campo

    public Match(String homeTeam, String awayTeam, int homeScore, int awayScore, String date, String league) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.date = date;
        this.league = league;
    }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public int getHomeScore() { return homeScore; }
    public int getAwayScore() { return awayScore; }
    public String getDate() { return date; }
    public String getLeague() { return league; }
}