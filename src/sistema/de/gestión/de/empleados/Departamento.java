/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.gestión.de.empleados;

/**
 *
 * @author RICHARD
 */
import java.util.ArrayList;

public class Departamento {
    private final String nombre;
    private final ArrayList<Empleado> empleados;

    public Departamento(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
    }

    public void listarEmpleados() {
        System.out.println("Departamento: " + nombre);
        for (Empleado e : empleados) {
            System.out.println("- " + e.getNombre());
        }
    }

    public int cantidadEmpleados() {
        return empleados.size();
    }
}