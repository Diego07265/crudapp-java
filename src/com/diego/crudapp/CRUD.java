/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.diego.crudapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class CRUD {

    DbConnection db = new DbConnection();

    
    // INSERTAR PRODUCTO
    
    public void insertarProducto(String nombre, int categoriaId, double precio, int stock,
                                 String fechaVencimiento, boolean requiereReceta, int proveedorId) {

        String query = "INSERT INTO producto(nombre, categoria_id, precio, stock, fecha_vencimiento, requiere_receta, proveedor_id) "
                     + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = db.conectar();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, nombre);
            ps.setInt(2, categoriaId);
            ps.setDouble(3, precio);
            ps.setInt(4, stock);
            ps.setString(5, fechaVencimiento);
            ps.setBoolean(6, requiereReceta);
            ps.setInt(7, proveedorId);

            ps.executeUpdate();
            System.out.println("✔ Producto insertado con éxito");

        } catch (SQLException ex) {
            System.out.println("✘ Error al insertar dato: " + ex.getMessage());
        }
    }

    
    // CONSULTAR PRODUCTOS
    
    public void consultarProductos() {

        String sql = "SELECT * FROM producto";

        try (Connection con = db.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n=== LISTA DE PRODUCTOS ===");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   " | Nombre: " + rs.getString("nombre") +
                                   " | Precio: " + rs.getDouble("precio") +
                                   " | Stock: " + rs.getInt("stock"));
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar: " + e.getMessage());
        }
    }


//Actualizar Producto

    public void actualizarProducto(int id, String nombre, double precio, int stock) {

        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ? WHERE id = ?";

        try (Connection con = db.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setDouble(2, precio);
            ps.setInt(3, stock);
            ps.setInt(4, id);
            
            ps.executeUpdate();
            System.out.println("Producto actualizado correctamente. ");
        } catch (SQLException e)
         {
          System.out.println("Error al actualizar: " + e.getMessage());  
         }
        } 

//Eliminar Producto
    
    public void eliminarProducto(int id) {

        String sql = "DELETE FROM producto WHERE id = ?";

        try (Connection con = db.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✔ Producto eliminado correctamente.");

        } catch (SQLException e) {
            System.out.println("✘ Error al eliminar: " + e.getMessage());
        }
    }
}

