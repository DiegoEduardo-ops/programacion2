import java.util.Stack;

public class holaMundo {public static void main(String[] args) {

    Stack<String> pila = new Stack<>();

    pila.push("Juan");
    pila.push("María");
    pila.push("Pedro");

    System.out.println("Contenido de la pila:");
    System.out.println(pila);

    System.out.println("Elemento eliminado: " + pila.pop());

    System.out.println("Pila actual:");
    System.out.println(pila);
}
}
