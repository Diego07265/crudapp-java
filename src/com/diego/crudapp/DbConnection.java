/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.diego.crudapp;

import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author Asus
 */
public class DbConnection {
    static String url = "jdbc:mysql://127.0.0.1:3306/evidencia_pharma";
    static String user = "root";
    static String pass = "1234";

    public static Connection conectar() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Conexión exitosa a la base de datos ");

        } catch (Exception e) {
            System.out.println("Error en conexión: " + e.getMessage());
            e.printStackTrace();
        }

        return con;
    }    
}
