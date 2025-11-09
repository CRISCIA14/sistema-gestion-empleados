/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.gestión.de.empleados;

/**
 *
 * @author RICHARD
 */
public class Obrero extends Empleado {
    private final int horasExtras;
    private final double pagoPorHora;

    public Obrero(String nombre, String dni, double sueldoBase, int horasExtras, double pagoPorHora) {
        super(nombre, sueldoBase);
        this.horasExtras = horasExtras;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + (horasExtras * pagoPorHora);
    }
    public interface Evaluable {
    void evaluarDesempeno();
}
}

