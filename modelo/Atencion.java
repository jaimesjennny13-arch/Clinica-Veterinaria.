/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinariac.modelo;

/**
 *
 * @author Usuario
 */
public class Atencion {
    
    String descripcion;
    String fecha;
    Veterinario veterinario;

    public Atencion(String descripcion, String fecha, Veterinario veterinario) {
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.veterinario = veterinario;
    }

    @Override
    public String toString() {
        return "{" + "descripcion=" + descripcion + ", fecha=" + fecha + ", veterinario=" + veterinario.nombre + '}';
    }

}
