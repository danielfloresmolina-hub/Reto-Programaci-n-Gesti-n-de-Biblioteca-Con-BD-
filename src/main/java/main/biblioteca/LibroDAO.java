/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.biblioteca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

 /**
 * @author danie
 */

public class LibroDAO {

    // INSERT
    public void agregarLibro(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor) VALUES (?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.executeUpdate();

            System.out.println("Libro agregado correctamente");

        } catch (Exception e) {
            System.out.println("Error al agregar: " + e.getMessage());
        }
    }

    // SELECT
    public void mostrarLibros() {
        String sql = "SELECT * FROM libros";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("titulo") + " - " +
                    rs.getString("autor")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al mostrar: " + e.getMessage());
        }
    }

    // BUSCAR (WHERE)
    public void buscarLibro(String texto) {
        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("titulo") + " - " +
                    rs.getString("autor")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
    }

    // DELETE
    public void eliminarLibro(int id) {
        String sql = "DELETE FROM libros WHERE id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Libro eliminado");

        } catch (Exception e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }
}