package sistema.de.gestión.de.empleados;

import java.util.Scanner;

public class SistemaDeGestiónDeEmpleados {

    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese el nombre del empleado: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el salario base: ");
            double salario = Double.parseDouble(sc.nextLine());

            Empleado emp = new Empleado(nombre, salario) {};
            System.out.println("Sueldo base: " + emp.calcularSueldo());

        } catch (NumberFormatException e) {
            System.out.println("⚠ Error: Debes ingresar un número válido para el salario.");
        } catch (Exception e) {
            System.out.println("⚠ Error inesperado: " + e.getMessage());
        } finally {
            System.out.println("Ejecucion finalizada.");
        }
        
        Departamento dpto = new Departamento("Recursos Humanos");
        dpto.agregarEmpleado(new Empleado("Ana", 1300) {});
        dpto.agregarEmpleado(new Empleado("Luis", 1500) {});
        dpto.listarEmpleados();
        System.out.println("Total empleados: " + dpto.cantidadEmpleados());

    }
}