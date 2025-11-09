/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistema.de.gestión.de.empleados;

import sistema.de.gestión.de.empleados.Obrero.Evaluable;

/**
 *
 * @author RICHARD
 */
public class Practicante extends Empleado implements Evaluable {
    private final int horas;
    private final double pagoPorHora;

    public Practicante(String nombre, String dni, double sueldoBase, int horas, double pagoPorHora) {
        super(nombre, sueldoBase);
        this.horas = horas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSueldo() {
        return horas * pagoPorHora;
    }

    @Override
    public void evaluarDesempeno() {
        System.out.println(nombre + " ha sido evaluado con desempeño satisfactorio.");
    }
}
