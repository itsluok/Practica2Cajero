package controller;

import model.Empleado;
import view.EmpleadoView;

public class EmpleadoController {

    private EmpleadoView view;

    public EmpleadoController(EmpleadoView view) {
        this.view = view;
    }

    public void iniciar() {

        String nombre = view.solicitarNombre();
        int horas = view.solicitarHoras();
        double pagoHora = view.solicitarPagoHora();

        Empleado empleado = new Empleado(nombre, horas, pagoHora);

        double salario = empleado.calcularSalario();
        String clasificacion = empleado.clasificarSalario();

        view.mostrarResultado(nombre, salario, clasificacion);
        view.cerrarScanner();
    }
}
