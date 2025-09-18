package dev.lpa;

import java.util.List;



public class League {


    private String name ;
    private int id ;
    private List<Referees> referees;
    private List<Team> teams ;

    public League() {
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReferees(List<Referees> referees) {
        this.referees = referees;
    }

    public void setTeams(List<Team> teams) {
        this.teams = teams;
    }

    public List<Referees> getReferees() {
        return referees;
    }

    public List<Team> getTeams() {
        return teams;
    }

    public League(List<Referees> referees, List<Team> teams) {
        this.referees = referees;
        this.teams = teams;
    }

    private String getRef(){
        for (var refe : referees ){
            System.out.println(refe);
        }
        return null;
    }

    private String getTeam(){
        for (var team : teams ){
            System.out.println(team);
        }
        return null;
    }

    @Override
    public String toString() {
        var ref = "referees" + getRef() ;
        var team = "Teams" + getTeam() ;
        return ref ;
    }
}
