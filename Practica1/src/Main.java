import controllers.FiguraController;
import views.VistaFigura;

public class Main{
    public static void main(System[] args){
        VistaFigura vista = new VistaFigura();
        FiguraController controller = new FiguraController(vista);
        controller.iniciar();
    }
}
