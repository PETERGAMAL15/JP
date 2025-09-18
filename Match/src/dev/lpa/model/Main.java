/*
package dev.lpa.model;

import dev.lpa.LeagueDB;

import java.sql.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

      */
/*  DataSource dataSource = new DataSource();
        if (!dataSource.open()){
            System.out.println("Can't open DB");
            return;
        }

        List<LeagueDB> leagueDBList = dataSource.queryLeague();
        if (leagueDBList == null){
            System.out.println("NO artists");
            return;
        }
        for (LeagueDB league : leagueDBList){
            System.out.printf(" league Name = %s %n",league.getName());
        }*//*

        DataSource dataSource = new DataSource();

        try {
            Connection connection = DriverManager.getConnection(DataSource.CONNNECTION_STRING);
            Statement statement = connection.createStatement();
            statement.execute("DROP TABLE IF EXISTS " + DataSource.TABLE_LEAGUES);
            statement.execute("CREATE TABLE IF NOT EXISTS " + DataSource.TABLE_LEAGUES + //someThing went wrong: [SQLITE_ERROR] SQL error or missing database (near "IF": syntax error)
                    " (" + DataSource.COLUMN_LEAGUES_NAME + " text, " +
                    DataSource.COLUMN_LEAGUES_ID + " integer, " +
                    DataSource.COLUMN_LEAGUES_TEAM + " integer, " +
                    DataSource.COLUMN_LEAGUES_REFEREE + " integer )" );
            InsertContacts(statement,"englishPremierLeague",1,1,1);
            InsertContacts(statement,"englishPremierLeague",1 ,2,2);
            InsertContacts(statement,"englishPremierLeague",1,3,2);
            InsertContacts(statement,"englishPremierLeague",1,4,3);


            ResultSet result = statement.executeQuery("SELECT * FROM " + DataSource.TABLE_LEAGUES);
            while (result.next()){
                System.out.printf("name = %s -- phone = %d -- email = %s",
                        result.getString(COLUMN_NAME),
                        result.getInt(COLUMN_PHONE),
                        result.getString(COLUMN_EMAIL));
                System.out.println();
            }
            result.close();


            statement.close();
            connection.close();

        } catch (SQLException e){
            System.out.println("someThing went wrong: " + e.getMessage());
            e.printStackTrace();
        }
    }
    private static void InsertContacts(Statement statement , String name , int id ,int team , int ref) throws SQLException {
        statement.execute("INSERT INTO " + DataSource.TABLE_LEAGUES +
                " (" + DataSource.COLUMN_LEAGUES_NAME + ", " +
                DataSource.COLUMN_LEAGUES_ID + ", " +
                DataSource.COLUMN_LEAGUES_TEAM + ", " +
                DataSource.COLUMN_LEAGUES_REFEREE + ")" +
                "VALUES ('" + name + "'," + id + ", '"+ team + ", '"+ ref + "')");
    }
}
*/
