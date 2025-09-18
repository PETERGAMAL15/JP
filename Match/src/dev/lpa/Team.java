package dev.lpa;

import java.util.List;

public class Team {


    private String teamName;
    private String coaches;
    private List<Player> players;

    public Team(String teamName, String coaches, List<Player> players) {
        this.teamName = teamName;
        this.coaches = coaches;
        this.players = players;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getCoaches() {
        return coaches;
    }

    public List<Player> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return "Team{" +
                "teamName='" + teamName + '\'' +
                ", coaches='" + coaches + '\'' +
                ", players=" + players +
                '}';
    }
}
