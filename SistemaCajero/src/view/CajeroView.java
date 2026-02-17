package view;
import java.util.Scanner;

public class CajeroView {
    private Scanner scanner = new Scanner(System.in);

    public String pedirPin(){
        System.out.println("Ingrese su PIN: ");
        return scanner.nextLine();
    }

    public int mostrarMenu(){
        System.out.println("\n1. Ver Saldo");
        System.out.println("2. Retirar dinero");
        System.out.println("3. Depositar dinero");
        System.out.println("4. Sair");
        System.out.println("Seleccione una opción: ");
        return scanner.nextInt();
    }

    public double pedirMonto(String mensaje){
        System.out.println(mensaje);
        return scanner.nextDouble();
    }

    public void mostrarMensaje(String mensaje){
        System.out.println(mensaje);
    }
}
