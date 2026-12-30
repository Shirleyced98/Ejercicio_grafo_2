package ejercicio_grafo_2;

/**
 *
 * @author shirley
 */
public class Ejercicio_grafo_2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 6);
        grafo.agregarArista(6, 1);

        System.out.println("Grafo 2: 7 vertices, grado 5 y 11 aristas");
        System.out.println("Matriz de adyacencia:");
        grafo.mostrarMatriz();
        System.out.println("Grados de los vertices:");
        grafo.mostrarGrados();
        System.out.println("Vertices adyacentes:");
        for (int i = 0; i < 7; i++) {
            grafo.mostrarAdyacentes(i);
        }
        System.out.println("Numero de aristas: " + grafo.contarAristas());
    }
}
