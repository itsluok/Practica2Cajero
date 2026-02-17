import controller.EmpleadoController;
import view.EmpleadoView;

public class Main {

    public static void main(String[] args) {

        EmpleadoView view = new EmpleadoView();
        EmpleadoController controller = new EmpleadoController(view);

        controller.iniciar();
    }
}
