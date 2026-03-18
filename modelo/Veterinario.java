/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinariac.modelo;


public class Veterinario {
    
    public int Id;
    public String nombre;
    public String direccion;
    public String telefono;

    public Veterinario(int Id, String nombre, String direccion, String telefono) {
        this.Id = Id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        
    }

    @Override
    public String toString() {
        return "Veterinario{" + "Id=" + Id + ", nombre=" + nombre + ", direccion=" + direccion + ", telefono=" + telefono + '}';
    }
    
}
