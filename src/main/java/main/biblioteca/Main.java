/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.biblioteca;
import java.util.Scanner;
/**
 *
 * @author danie
 */

public class Main {
    public static void main(String[] args) {
        System.out.println("PROGRAMA INICIADO");
        ConexionBD.conectar();

        Scanner sc = new Scanner(System.in);
        LibroDAO dao = new LibroDAO();
        int opcion;

        do {
            System.out.println("\n--- BIBLIOTECA ---");
            System.out.println("1. Agregar libro");
            System.out.println("2. Mostrar libros");
            System.out.println("3. Buscar libro");
            System.out.println("4. Eliminar libro");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    dao.agregarLibro(new Libro(titulo, autor));
                    break;

                case 2:
                    dao.mostrarLibros();
                    break;

                case 3:
                    System.out.print("Buscar: ");
                    String busqueda = sc.nextLine();
                    dao.buscarLibro(busqueda);
                    break;

                case 4:
                    System.out.print("ID a eliminar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    dao.eliminarLibro(id);
                    break;
            }

        } while (opcion != 0);
    }
}