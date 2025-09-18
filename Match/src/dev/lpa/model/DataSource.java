package dev.lpa.model;

import dev.lpa.League;
import dev.lpa.LeagueDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataSource {

    public static final String DB_LEAGUE = "league.db";
    public static final String CONNNECTION_STRING = "D:\\peter\\Programing\\orange\\java\\Udemy - Java Masterclass 2025 130+ Hours of Expert Lessons\\Udemy - Java Masterclass 2025 130+ Hours of Expert Lessons 2025-3\\Projects\\codes\\Match\\" + DB_LEAGUE;

    //TABLE_LEAGUES
    public static final String TABLE_LEAGUES = "leagues";
    public static final String COLUMN_LEAGUES_ID = "_id"; //int
    public static final String COLUMN_LEAGUES_NAME = "name"; // String
    public static final String COLUMN_LEAGUES_REFEREE = "referee"; // int
    public static final String COLUMN_LEAGUES_TEAM = "team"; // int

    // TABLE_REFEREES
    public static final String TABLE_REFEREES = "referees";
    public static final String COLUMN_REFEREES_ID = "_id";
    public static final String COLUMN_REFEREES_NAME = "name";
    public static final String COLUMN_REFEREES_AGE = "age";

    // TABLE_TEAMS
    public static final String TABLE_TEAMS = "teams";
    public static final String COLUMN_TEAMS_ID = "_id";
    public static final String COLUMN_TEAMS_NAME = "name";
    public static final String  COLUMN_TEAMS_COACHE = "coache";
    public static final String COLUMN_TEAMS_PLAYER = "player";

    // TABLE_COACHES
    public static final String TABLE_COACHES = "coaches";
    public static final String COLUMN_COACHES_ID = "_id";
    public static final String COLUMN_COACHES_NAME = "name";
    public static final String COLUMN_COACHES_AGE = "age";

    // TABLE_PLAYERS
    public static final String TABLE_PLAYERS = "players";
    public static final String COLUMN_PLAYERS_ID = "_id";
    public static final String COLUMN_PLAYERS_NAME = "name";
    public static final String COLUMN_PLAYERS_AGE = "age";
    public static final String COLUMN_PLAYERS_POSITION = "position";


    private Connection connection;

    public  boolean open() {
        try {
            connection = DriverManager.getConnection(CONNNECTION_STRING);
            return true;
        } catch (SQLException e) {
            System.out.println("Couldn't connect to DataBase: " + e.getMessage());
            e.printStackTrace();
            return false;
        }

    }

    public void close(){
        try {
            if (connection != null){
                connection.close();
            }
        }catch (SQLException e){
            System.out.println("Couldn't close connection: " + e.getMessage());
        }
    }


    public void createLeagueTable(){
        try {
            Connection connection = DriverManager.getConnection(CONNNECTION_STRING);
            Statement statement = connection.createStatement();
            statement.execute("DROP TABLE IF EXISTS " + TABLE_LEAGUES);
            statement.execute("CREATE TABLE IF NOT EXISTS " + TABLE_LEAGUES + //someThing went wrong: [SQLITE_ERROR] SQL error or missing database (near "IF": syntax error)
                    " (" + COLUMN_LEAGUES_NAME + " text, " +
                    COLUMN_LEAGUES_ID + " integer, " +
                    COLUMN_LEAGUES_REFEREE + " integer, " +
                    COLUMN_LEAGUES_TEAM+ " integer )" );


        }catch (SQLException e){
            System.out.println("Something went wrong");
        }
    }
    private static void InsertLeagues(Statement statement ,String name , int id , int referee , int team ) throws SQLException {
        statement.execute("INSERT INTO " + TABLE_LEAGUES +
                " (" + COLUMN_LEAGUES_NAME + ", " +
                COLUMN_LEAGUES_ID + ", " +
                COLUMN_LEAGUES_REFEREE + ", " +
                COLUMN_LEAGUES_TEAM + ")" +
                "VALUES ('" + name + "'," + id + ", '" + referee + "'," + team  + "')");
    }


    public List<LeagueDB> queryLeague(){
        StringBuilder sb = new StringBuilder("SELECT " + COLUMN_LEAGUES_NAME +" FROM ");
        sb.append(TABLE_LEAGUES);
        try(Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sb.toString())) {
            List<LeagueDB> leagues = new ArrayList<>();
            while (resultSet.next()){
                LeagueDB leagueClass = new LeagueDB();
                leagueClass.setName(resultSet.getString(COLUMN_LEAGUES_NAME));
                leagues.add(leagueClass);
            }
            return leagues;

        }catch (SQLException e){
            System.out.println("Query failed: " + e.getMessage());
            e.printStackTrace();
            return null ;
        }
    }


}
