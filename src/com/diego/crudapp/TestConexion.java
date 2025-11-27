/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.diego.crudapp;
import java.sql.Connection;
/**
 *
 * @author Asus
 */
public class TestConexion {
    public static void main(String[] args) {
        Connection con = DbConnection.conectar();

        if (con != null) {
            System.out.println("La conexión se ha probado correctamente.");
        } else {
            System.out.println("La conexión NO funciona.");
        }
    }
}