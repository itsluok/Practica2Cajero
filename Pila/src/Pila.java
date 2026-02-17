import java.util.Stack;

public class Pila {

    public static void main(String[] args) {

        // Primera pila
        Stack<Integer> pila1 = new Stack<>();
        // Segunda pila
        Stack<Integer> pila2 = new Stack<>();

        // Guardar datos en la pila 1
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);
        pila1.push(4);

        System.out.println("Pila 1 original: " + pila1);

        // Vaciar pila1 y pasar los datos a pila2
        while (!pila1.isEmpty()) {
            pila2.push(pila1.pop());
        }

        System.out.println("Pila 1 vacía: " + pila1);
        System.out.println("Pila 2 orden LIFO: " + pila2);
    }
}
