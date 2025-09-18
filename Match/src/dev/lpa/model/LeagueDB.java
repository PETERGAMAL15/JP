package dev.lpa;

import java.util.List;



public class LeagueDB {


    private String name ;
    private int id ;
    private int referees_id;
    private int teams_id ;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getReferees_id() {
        return referees_id;
    }

    public void setReferees_id(int referees_id) {
        this.referees_id = referees_id;
    }

    public int getTeams_id() {
        return teams_id;
    }

    public void setTeams_id(int teams_id) {
        this.teams_id = teams_id;
    }
}
