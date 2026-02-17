package views;
import java.util.Scanner;

public class VistaFigura {
    private Scanner scanner = new Scanner(System.in);


    public int mostrarMenu(){
        System.out.println("Calculo de Áreas y Perimetros de Figuras");
        System.out.println("1.- Cuadrado");
        System.out.println("2.- Circulo");
        System.out.println("3.- Rectangulo");
        System.out.println("4.- Salir");
        System.out.println("Seleccione una opción");
        return scanner.nextInt();
    }

    public  double pedirDatos(String mensaje){
        System.out.println(mensaje);
        return scanner.nextDouble();
    }

    public double mostrarResultado(Double area, Double perimetro){
        System.out.println("Área: " + area);
        System.out.println("Perimetro: " + perimetro);
    }

    public void mostrarMensaje (String mensaje){
        System.out.println(mensaje);
    }
}
