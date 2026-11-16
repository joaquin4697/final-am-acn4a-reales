package primer.proyecto.futbolstats;

import java.io.Serializable;

public class Match implements Serializable {
    private String homeTeam;
    private String awayTeam;
    private int homeScore;
    private int awayScore;
    private String date;
    private String league;
    private String homeLogoUrl;
    private String awayLogoUrl;

    public Match(String homeTeam, String awayTeam, int homeScore, int awayScore, String date, String league, String homeLogoUrl, String awayLogoUrl) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.date = date;
        this.league = league;
        this.homeLogoUrl = homeLogoUrl;
        this.awayLogoUrl = awayLogoUrl;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public String getDate() {
        return date;
    }

    public String getLeague() {
        return league;
    }

    public String getHomeLogoUrl() {
        return homeLogoUrl;
    }

    public String getAwayLogoUrl() {
        return awayLogoUrl;
    }
}