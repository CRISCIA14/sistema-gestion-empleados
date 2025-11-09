/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.gestión.de.empleados;

/**
 *
 * @author RICHARD
 */
public abstract class Empleado {
    protected String nombre;
    protected String dni;
    protected double sueldoBase;
    protected int horasExtra;

    public Empleado(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.dni = dni;
        this.sueldoBase = sueldoBase;
    }

    public double calcularSueldo(){
        return sueldoBase;
    
    
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
    }
    
    public double calcularSueldo(int horasExtra) {
        this.horasExtra = horasExtra;
        return sueldoBase + (horasExtra * 10.0);
    }

    public double calcularSueldo(double bonificacion) {
        return sueldoBase + bonificacion;
    }

    public String getNombre() {
        return nombre;
    }
}
