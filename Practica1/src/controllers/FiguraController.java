package controllers;
import models.*;
import views.VistaFigura;

public class FiguraController {
    private VistaFigura vista;

    public FiguraController(VistaFigura vista){
        this.vista = vista;
    }

    public void iniciar(){
        int opcion;
        do{
            opcion = vista.mostrarMenu();
            Figura figura = null;

            switch (opcion){
                case 1:
                    double lado = vista.pedirDatos("Ingresa el lado del cuadrado");
                    figura = new Cuadrado(lado);
                    break;
                case 2:
                    double radio = vista.pedirDatos("Ingresa el radio del ciirculo");
                    figura = new Circulo(radio);
                    break;
                case 3:
                    double base = vista.pedirDatos("Ingresa la base");
                    double altura = vista.pedirDatos("Ingresa la altura");
                    figura = new Rectangulo(base, altura);
                    break;
                default:
                    vista.mostrarMensaje("Opción incorrecta");
            }

            if(figura != null){
                vista.mostrarResultado(figura.calculaArea(),figura.calculaPerimetro());
            }

            //opcion = vista.pedirDatos();
        }while(opcion != 4);
    }
}

