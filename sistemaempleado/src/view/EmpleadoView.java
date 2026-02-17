package view;

import java.util.Scanner;

public class EmpleadoView {

    private Scanner sc = new Scanner(System.in);

    public String solicitarNombre() {
        System.out.println("Nombre del empleado:");
        return sc.nextLine();
    }

    public int solicitarHoras() {
        System.out.println("Horas trabajadas:");
        return sc.nextInt();
    }

    public double solicitarPagoHora() {
        System.out.println("Pago por hora:");
        return sc.nextDouble();
    }

    public void mostrarResultado(String nombre, double salario, String clasificacion) {
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario calculado: $" + salario);
        System.out.println(clasificacion);
    }

    public void cerrarScanner() {
        sc.close();
    }
}
