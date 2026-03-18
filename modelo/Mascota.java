/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinariac.modelo;

import java.util.ArrayList;

public class Mascota {
    
    public int Id;
    public String dueño;
    public String direccion;
    public String telefono;
    public ArrayList<Atencion> atenciones;

    public Mascota(int Id, String dueño, String direccion, String telefono) {
        this.Id = Id;
        this.dueño = dueño;
        this.direccion = direccion;
        this.telefono = telefono;
        atenciones = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Mascota{" + "Id=" + Id + ", due\u00f1o=" + dueño + ", direccion=" + direccion + ", telefono=" + telefono + ", atenciones=" + atenciones + '}';
    }
}
