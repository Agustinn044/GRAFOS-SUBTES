
package prueba;

public class Main {
        
    public static void main(String[] args) {
        Main mainInstance = new Main();
        Pantalla panta = new Pantalla(mainInstance); 
        panta.setVisible(true);//la muestra
        panta.setLocationRelativeTo(null);//que la ponga en el medio  
    }

    public static void hallarCaminoAbreviado(int uno, int dos) {
        
        int[][] matrizAdyacencia = new int[90][90];

        matrizAdyacencia[9][84] = 1;//MISERERE - ONCE
        matrizAdyacencia[84][9] = 1;//ONCE - MISERERE
        matrizAdyacencia[14][39] = 1;//LIMA - AV DE MAYO
        matrizAdyacencia[39][14] = 1;//AV DE MAYO - LIMA
        matrizAdyacencia[16][59] = 1;//PERU - CATEDRAL D
        matrizAdyacencia[59][17] = 1;//CATEDRAL D - PLAZA DE MAYO
        matrizAdyacencia[16][74] = 1;//PERU - BOLIVAR
        matrizAdyacencia[74][16] = 1;//BOLIVAR - PERU

        matrizAdyacencia[28][85] = 1;//PUEYRREDON B - CORRIENTES
        matrizAdyacencia[85][28] = 1;//CORRIENTES - PUEYRREDON
        matrizAdyacencia[32][40] = 1;//CARLOS PELLEGRINI - DIAGONAL NORTE
        matrizAdyacencia[40][32] = 1;//DIAGONAL NORTE - CARLOS PELLEGRINI
        matrizAdyacencia[32][58] = 1;//CARLOS PELLEGRINI - 9 DE JULIO
        matrizAdyacencia[58][32] = 1;//9 DE JULIO - CARLOS PELLEGRINI
        matrizAdyacencia[34][75] = 1;//Leandro N. Alem - Correo Central
        matrizAdyacencia[75][34] = 1;//Correo Central - Leandro N. Alem

        matrizAdyacencia[37][72] = 1;//INDEPENCENCIA C - INDEPENCENCIA E
        matrizAdyacencia[72][37] = 1;//INDEPENCENCIA E - INDEPENCENCIA C
        matrizAdyacencia[40][58] = 1;//DIAGONAL NORTE - 9 DE JULIO
        matrizAdyacencia[58][40] = 1;//9 DE JULIO - DIAGONAL NORTE
        matrizAdyacencia[43][77] = 1;//RETIRO C - RETIRO E
        matrizAdyacencia[77][43] = 1;//RETIRO E - RETIRO C

        matrizAdyacencia[54][87] = 1;//PUEYRREDON D - SANTA FE
        matrizAdyacencia[87][54] = 1;//SANTA FE - PUEYRREDON D
        matrizAdyacencia[59][74] = 1;//CATEDRAL D - BOLIVAR
        matrizAdyacencia[74][59] = 1;//BOLIVAR - CATEDRAL D

        matrizAdyacencia[68][82] = 1;//JUJUY - HUMBERTO
        matrizAdyacencia[82][68] = 1;//HUMBERTO - JUJUY


        int i;

        for (i = 0; i < 17; i++) { //LINEA A
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
        for (i = 18; i < 34; i++) { //LINEA B
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
        for (i = 35; i < 43; i++) { //LINEA C
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
        for (i = 44; i < 59; i++) { //LINEA D
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
        for (i = 60; i < 77; i++) { //LINEA E
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
        for (i = 78; i < 89; i++) { //LINEA H
            matrizAdyacencia[i][i + 1] = 1;
            matrizAdyacencia[i + 1][i] = 1;
        }
Grafos g = new Grafos(matrizAdyacencia, new int[90][90], DatosEstaciones.ESTACIONES);

g.hallaCaminoCorto(uno, dos, DatosEstaciones.ESTACIONES, DatosEstaciones.LINEAS);

    } //HACE LAS CONEXIONES DE LAS MATRICES, ADEMAS DE HALLAR EL CAMINO
            
    public int BuscarEstacion1(String input){
                int numEsta = -1;
                for (String estacion : DatosEstaciones.ESTACIONES) {
                           numEsta++;
                    if (estacion.equalsIgnoreCase(input)) {
                        return numEsta; 
                    }
        }
        numEsta = -1;
        return numEsta;
    } //LE DAS EL NOMBRE DE UNA ESTACION Y TE DEVUELVE LA POS EN EL ARRAY
    
    
}
