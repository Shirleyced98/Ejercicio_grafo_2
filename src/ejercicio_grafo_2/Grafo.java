package ejercicio_grafo_2;

/**
 *
 * @author shirley
 */
public class Grafo {

    private int[][] matrizAdyacencia;
    private int numVertices;

    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    public void agregarArista(int origen, int destino) {
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1;
    }

    public void mostrarMatriz() {
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int calcularGrado(int vertice) {
        int grado = 0;
        for (int j = 0; j < numVertices; j++) {
            grado = grado + matrizAdyacencia[vertice][j];
        }
        return grado;
    }

    public void mostrarGrados() {
        for (int i = 0; i < numVertices; i++) {
            System.out.println("Vertice " + i + ": grado " + calcularGrado(i));
        }
    }

    public void mostrarAdyacentes(int vertice) {
        System.out.print("Vertice " + vertice + " es adyacente a:");
        for (int j = 0; j < numVertices; j++) {
            if (matrizAdyacencia[vertice][j] == 1) {
                System.out.print(" " + j);
            }
        }
        System.out.println();
    }

    public int contarAristas() {
        int suma = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                suma = suma + matrizAdyacencia[i][j];
            }
        }
        return suma / 2;
    }
}
