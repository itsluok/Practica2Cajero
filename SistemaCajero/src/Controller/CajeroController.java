package Controller;
import model.Banco;
import model.Usuario;
import view.CajeroView;

public class CajeroController {
    private Banco banco;
    private CajeroView vista;
    private Usuario usuarioActual;

    public CajeroController(){
        banco = new Banco();
        vista = new CajeroView();
    }

    public void iniciar(){
        int intentos = 0;

        while (intentos < 3 && usuarioActual == null){
            String pin = vista.pedirPin();
            usuarioActual = banco.autenticar(pin);
            if(usuarioActual == null){

                vista.mostrarMensaje("PIN incorrecto");
                intentos++;
            }
        }

        if(usuarioActual == null){
            vista.mostrarMensaje("Demasiados intentos fallidos. Adiós");
            return;
        }

        vista.mostrarMensaje("Bienvenido, "+ usuarioActual.getNombre());

        boolean salir = false;
        while(!salir){
            int opcion = vista.mostrarMenu();

            switch (opcion){
                case 1:
                    vista.mostrarMensaje("Saldo: $" + usuarioActual.getSaldo());
                    break;
                case 2:
                    double retiro = vista.pedirMonto("Ingrese monto a retirar");
                    if(usuarioActual.retirar(retiro)){
                        vista.mostrarMensaje("Retiro exitoso.");
                    } else {
                        vista.mostrarMensaje("Fondos insuficientes");
                    }
                    break;
                case 3:
                    double deposito = vista.pedirMonto("Ingrese monto a depositar: ");
                    break;
                case 4:
                    salir = true;

                    vista.mostrarMensaje("Gracias por usar el cajero.");
                    break;
                default:

                    vista.mostrarMensaje("Opción inválida");
            }
        }
    }
}
