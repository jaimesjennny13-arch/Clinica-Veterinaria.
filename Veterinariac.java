/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veterinariac;

import veterinariac.modelo.Veterinario;
import veterinariac.modelo.Mascota;
import java.util.ArrayList;
import java.util.Scanner;
import veterinariac.modelo.Atencion;


public class Veterinariac {

    public static void main(String[] args) {
       
        Scanner sc = new Scanner (System.in);
        ArrayList<Veterinario> veterinarios = new ArrayList<>();
        ArrayList<Mascota> mascotas = new ArrayList<>();
        
        while(true){
            
             System.out.println("MENU = \n"
                    + "1. Registrar Veterinarios.\n "
                    + "2. Registrar mascotas.\n"
                    + "3. Listar veterinarios\n"
                    + "4. Listar mascotas\n"
                    + "5. Registrar atenciones\n"
                    + "6. Salir.\n");
             
             int menu = sc.nextInt();
            
            switch (menu) {
                case 1:
                    registrarveterinarios(veterinarios);
                    break;
                case 2:
                    registrarmascotas(mascotas);
                    break;
                case 3:
                    listarveterinarios(veterinarios);
                    break;
                case 4:
                    listarmascotas(mascotas);
                    break;
                case 5:
                    registraratenciones(veterinarios, mascotas);
                    break;
                case 6:
                    System.exit(0);
                    break;
                
            }
        }
    }
    public static void registrarveterinarios(ArrayList<Veterinario> veterinarios) {
        
        Scanner sc = new Scanner (System.in);
                
        System.out.println("Escriba el id del veterinario: ");
        int Id = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Escriba el nombre del veterinario: ");
        String nombre = sc.nextLine();
        
        System.out.println("Escriba la direccion del veterinario: ");
        String direccion = sc.nextLine();
        
        System.out.println("Escriba el telefono del  veterinario: ");
        String telefono = sc.nextLine();
        
        Veterinario nuevo = new Veterinario(Id,nombre, direccion,telefono);
        veterinarios.add(nuevo);
        
        System.out.println("Veterinario registrado con exito!!!!!!!");
    }
    public static void registrarmascotas(ArrayList<Mascota> mascotas) {
        
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Escriba el id de la mascota: ");
        int Id = sc.nextInt();
        
        sc.nextLine();
        
        System.out.println("Escriba del dueño de la mascota: ");
        String dueño = sc.nextLine();
        
        System.out.println("Escriba la direccion en donde vive la mascota: ");
        String direccion = sc.nextLine();
        
        System.out.println("Escriba el numero de telefono del dueño de la mascota: ");
        String telefono = sc.nextLine();
        
        Mascota nuevo = new Mascota(Id, dueño, direccion, telefono);
        mascotas.add(nuevo);
        
        System.out.println("Mascota registrada con exito!!");
        
    }
    public static void listarveterinarios(ArrayList<Veterinario> veterinarios) {
        
        Scanner sc = new Scanner (System.in);
        
        for (Veterinario veterinario : veterinarios) {
            
            System.out.println("LISTA DE VETERINARIOS: \n"
                    + "El id del veterinario es: " + veterinario.Id + "\n"
                    + "El nombre del veterinario es: " + veterinario.nombre + "\n"
                    + "La direccion del veterinario es: " +veterinario.direccion + "\n"
                    + "El telefono del veterinario es: " + veterinario.telefono + "\n");
            
        }
        
    }
    public static void listarmascotas(ArrayList<Mascota> mascotas) {
        
        Scanner sc = new Scanner(System.in);
        
        for (Mascota mascota : mascotas) {
            
            System.out.println("LISTA DE MASCOTAS: \n"
                    + "El id de la mascota es: " + mascota.Id + "\n"
                    + "El dueño de la mascota es: " + mascota.dueño + "\n"
                    + "La direccion del dueño de la mascota es: " + mascota.direccion + "\n"
                    + "El telefono del dueño de la mascota es: " + mascota.telefono + "\n"
                    + "Las atenciones que posee la mascota es: " + mascota.atenciones);
            
        }
        
    }
    
    public static void registraratenciones (ArrayList<Veterinario> veterinarios, ArrayList<Mascota> mascotas) {
        
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Escriba el id de la mascota a la cual le quiere escribir las atenciones: ");
        int idbuscarm = sc.nextInt();
        
        sc.nextLine();
        
        Mascota encontrada = null;
        for (Mascota mascota : mascotas) {
            
            if (mascota.Id == idbuscarm) {
                
                encontrada = mascota;
                break;
                
            }

        }
        if (encontrada == null){
                
                System.out.println("Mascota no encontrada. Por favor registre primero.");
                return;
        }
        
        System.out.println("Escriba el id del veterinario de su mascota: ");
        int idbuscarv = sc.nextInt();
        
        sc.nextLine();
        
        Veterinario encontradav = null;
        for (Veterinario veterinario : veterinarios) {
            
            if (veterinario.Id == idbuscarv) {
                
                encontradav = veterinario;
                break;
            }
        }
        if (encontradav == null) {
                
                System.out.println("Veterinario NO EXITENTE!!");
                return;
        }
        System.out.println("Escriba la descripcion de la atencion de la mascota: ");
            String descripcion = sc.nextLine();
            
            System.out.println("Escriba la fecha de la atencion de la mascota(de forma: aa-mm-dd): ");
            String fecha = sc.nextLine();
        Atencion nuevaatencion = new Atencion(descripcion, fecha, encontradav);
        encontrada.atenciones.add(nuevaatencion);
        
        
}
}

    

