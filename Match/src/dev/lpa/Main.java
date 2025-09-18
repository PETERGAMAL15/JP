package dev.lpa;

import javax.print.attribute.standard.DateTimeAtCompleted;
import java.sql.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {
    private static Random random = new Random();
    public static void main(String[] args) throws InterruptedException {

        playMatch();

    }
    private static void playMatch() throws InterruptedException {
        List<Team> listTeams = getLLeague().getTeams();
        List<Team> teams =  getRandomTeam(listTeams);
        String team1 = teams.get(0).getTeamName();
        String team2 = teams.get(1).getTeamName();

        getDate();
       System.out.printf("The Match will play after 3 sec between %s VS %s %n", team1,team2);
        Thread.sleep(3000);
        System.out.println("The Match Started");
        Thread.sleep(2000);

        int team1Goals = 0 ;
        int team2Goals = 0 ;
        for (int  i = 0; i <random.nextInt(1,5) ; i++){
            int n = random.nextInt(teams.size());
            Thread.sleep(2000);
            if (n == 1){
                int playerSoc = random.nextInt(teams.get(0).getPlayers().size());
                System.out.println(teams.get(0).getPlayers().get(playerSoc).name + " From " + team1 + " Score Goooooooal");
                team1Goals++;
            }else {
                int playerSoc = random.nextInt(teams.get(1).getPlayers().size());
                System.out.println(teams.get(1).getPlayers().get(playerSoc).name + " From " + team2 + " Score Goooooooal");
                team2Goals++;
            }
        }

        System.out.println("Full Time socre is " + team1 + " " + team1Goals + " : " + team2 + " " + team2Goals);
        if (team1Goals > team2Goals){
            System.out.println(teams.get(0).getTeamName() + " Winssssssssss!!" );

        } else if (team1Goals<team2Goals) {
            System.out.println(teams.get(1).getTeamName() + " Winssssssssss!!" );
        }else {
            System.out.println("DRAW");
        }

    }

    private static void getDate(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String formatted = now.format(formatter);
        System.out.println("Current Date & Time: " + formatted);
    }

    private static List<Team> getRandomTeam(List<Team> teams){
        Collections.shuffle(teams,random);

            return new ArrayList<>(List.of(
                    teams.get(0),
                    teams.get(1)
            ));
   }
   private static League getLLeague(){

       List<Player> liverpoolPlayers = new ArrayList<>(List.of(
               new Player("Alisson" ,29, Position.GOALKEEPER),
               new Player("van Dijk",31,Position.DEFENDER),
               new Player("Konaté",27,Position.DEFENDER),
               new Player("Szoboszlai",30,Position.MIDFIELDER),
               new Player("Mac Allister",25,Position.MIDFIELDER),
               new Player("Salah",33,Position.STRIKER)
       ));
       Team liverpool = new Team("Liverpool","Arne Slot",liverpoolPlayers);

       List<Player> manchesterCityPlayers = new ArrayList<>(List.of(
               new Player("Ederson" ,29, Position.GOALKEEPER),
               new Player("Kyle Walker",31,Position.DEFENDER),
               new Player("Ruben Dias",27,Position.DEFENDER),
               new Player("Bernardo Silva",30,Position.MIDFIELDER),
               new Player("Mateo Kovacic",25,Position.MIDFIELDER),
               new Player("Erling Haaland",33,Position.STRIKER)
       ));
       Team manchesterCity = new Team("Manchester City","Pep Guardiola",manchesterCityPlayers);

       List<Player> arsenalPlayers = new ArrayList<>(List.of(
               new Player("Raya" ,29, Position.GOALKEEPER),
               new Player("Tierney",31,Position.DEFENDER),
               new Player("James",27,Position.DEFENDER),
               new Player("Ødegaard",30,Position.MIDFIELDER),
               new Player("Rice",25,Position.MIDFIELDER),
               new Player("Saka",33,Position.STRIKER)
       ));
       Team arsenal = new Team("Arsenal","Mikel Arteta",arsenalPlayers);

       List<Player> chelseaPlayers = new ArrayList<>(List.of(
               new Player("Sánchez" ,29, Position.GOALKEEPER),
               new Player("James",31,Position.DEFENDER),
               new Player("Chilwell",27,Position.DEFENDER),
               new Player("Caicedo",30,Position.MIDFIELDER),
               new Player("Fernández",25,Position.MIDFIELDER),
               new Player("Mudryk",33,Position.STRIKER)
       ));
       Team chelsea = new Team("chelsea","Enzo Maresca",chelseaPlayers);

       List<Referees> englishPremierLeagueReferees = new ArrayList<>(List.of(
               new Referees("Michael Oliver",40),
               new Referees("Anthony Taylor",46),
               new Referees("Paul Tierney",44)
       ));
       List<Team> englishPremierLeagueTeams = new ArrayList<>(List.of(
               liverpool,
               manchesterCity,
               arsenal,
               chelsea));
      return new League(englishPremierLeagueReferees,englishPremierLeagueTeams);
    }
}
