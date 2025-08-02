/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.de.pendientes;

/**
 *
 * @author sayur
 */
public class TareaDePendientes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    public class Tareadependientes {
    private final String titulo;
    private final String descripcion;

    public Tareadependientes(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }
    @Override
    public String toString() {
        return String.format("        ", titulo, descripcion);
    }
    } 
}