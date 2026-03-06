
package prueba;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    Scanner scanner = new Scanner(System.in);
    int opcion;
    char linea;


     int[] mostraEstaciones(){
        int inicio, fin;
        System.out.println("Desea ver las estaciones de la Linea: A(1), B(2), C(3), D(4), E(5), H(6), TODAS(7)");
        int entrada = scanner.nextInt();

        if (entrada == 1){
            System.out.println("LINEA A:");
            inicio = 0;
            fin = 17;
        } else if (entrada == 2) {
            System.out.println("LINEA B:");
            inicio = 18;
            fin = 34;
        }else if (entrada == 3) {
            System.out.println("LINEA C:");
            inicio = 35;
            fin = 43;
        }else if (entrada == 4) {
            System.out.println("LINEA D:");
            inicio = 44;
            fin = 59;
        }else if (entrada == 5) {
            System.out.println("LINEA E:");
            inicio = 60;
            fin = 77;
        }else if (entrada == 6){
            System.out.println("LINEA H:");
            inicio = 78;
            fin = 89;
        }else {
            inicio = -1;
            fin = -1;
        }
        int[] resultado = {inicio, fin};
        return resultado;
    }


    int menu(){
        int op = 0;
        boolean entradaValida = false;
        System.out.println("\n--- Menu de Metro ---");
        System.out.println("1. Mostrar estaciones");
        System.out.println("2. Buscar camino mas corto");
        System.out.println("3. Salir");

        while (!entradaValida) {
            try {
                System.out.print("Ingrese su opcion: ");
                op = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Entrada invalida, intentelo de nuevo");
                scanner.next();
            }
        }
        return op;
    }

}
