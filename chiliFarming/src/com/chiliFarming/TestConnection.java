package com.chiliFarming;

import java.sql.Connection;
import com.chiliFarmingHelperClass.DatabaseConnection;
//this will test the connection between Java and MySQL
public class TestConnection {

    public static void main(String[] args) {

        Connection conn =
                DatabaseConnection.getConnection();

        if(conn != null) {
            System.out.println("Connected!");
        } else {
            System.out.println("Failed!");
        }
    }
}