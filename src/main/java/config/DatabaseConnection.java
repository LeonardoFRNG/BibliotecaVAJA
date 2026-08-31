/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author leonardodicaprio
 */
public class DatabaseConnection {
    
   private static final String URL = "jdbc:mysql://localhost:3306/library_express";
   private static final String USER = "root";
   private static final String PASSWORD = "Leonardo123!";

    private DatabaseConnection() {
    }
    
    //metodo estatico que agrega la conexion
    public static  Connection getConnection() throws SQLException {
        //driver manager lee la url, busca el driver en el pom.xml y abre el tunel
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
   
}
