
package prueba;
import java.util.*;
import javax.swing.JOptionPane;


public class Grafos {
    private int mat [][];
    private Cola [] lista;
    private int costos[][];
    private HashSet<Arista> tree;
    private String letras[];

    public Grafos(int mat[][], int costos[][], String nom[])
    {
        this.mat = mat;
        int n = mat.length;
        lista = new Cola[mat.length];
        for(int i = 0; i <lista.length; i++)
            lista[i] = new ColaEstatica(mat.length);
        this.costos = costos;
        tree = new HashSet<>();
        letras = nom;
    }


    public boolean hallaCaminoCorto(int origen, int llegada, String[] estaciones, String[] lineas) {

        boolean[] visitado = new boolean[mat.length];
        Queue<Integer> cola = new LinkedList<>();
        cola.add(origen);
        visitado[origen] = true;

        int[] padre = new int[mat.length];
        Arrays.fill(padre, -1);

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            for (int i = 0; i < mat.length; i++) {
                if (mat[actual][i] == 1 && !visitado[i]) {
                    visitado[i] = true;
                    cola.add(i);
                    padre[i] = actual;

                    if (i == llegada) {
                        reconstruirYMostrarCamino(padre, origen, llegada, estaciones, lineas);
                        return true;
                    }
                }
            }
        }

        return false;
    }

    private void reconstruirYMostrarCamino(int[] padre, int origen, int llegada, String[] estaciones, String[] lineas) {
        List<String> camino = new ArrayList<>();
        int paso = llegada;
        while (paso != origen) {
            camino.add(estaciones[paso] + " (" + lineas[paso] + ")");
            paso = padre[paso];
        }
        camino.add(estaciones[origen] + " (" + lineas[origen] + ")");

        Collections.reverse(camino);
        
        // Aquí convertimos el camino en un string y mostramos el cuadro de diálogo
        String mensaje = String.join(" -> ", camino);
        JOptionPane.showMessageDialog(null, mensaje, "Camino Más Corto", JOptionPane.INFORMATION_MESSAGE);
    }


}