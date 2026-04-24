package dao;

import util.conexion;
import modelo.libro;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class librodao {

    public void insertarLibro(int idMaterial, libro libro) {

        String sql = "INSERT INTO libro (id_material, autor, num_paginas, editorial, isbn, anio) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMaterial);
            ps.setString(2, libro.getAutor());
            ps.setInt(3, libro.getNumPaginas());
            ps.setString(4, libro.getEditorial());
            ps.setString(5, libro.getIsbn());
            ps.setInt(6, libro.getAnio());

            ps.executeUpdate();

            System.out.println("Libro insertado correctamente");

        } catch (Exception e) {
            System.out.println("Error al insertar libro: " + e.getMessage());
        }
    }
}