/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.diego.crudapp;

/**
 *
 * @author Asus
 */
public class MainApp {
  public static void main(String[] args) {
        System.out.println("Ejecutando...");

        // Llamar a la conexión
        DbConnection.conectar();
CRUD operaciones=new CRUD();

operaciones.insertarProducto(
        "Omeprazol 20mg",
        1,
        3200.00,
        40,
        "2027-05-15",
        false,
        1
        );
        System.out.println("Proceso Finalizado");
    }  
}
