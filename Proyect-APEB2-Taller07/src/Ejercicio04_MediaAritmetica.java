/**
*Ejercicio 04: "Dado el arreglo; determinar cuantos elementos están arriba de 
*la media aritmética y cuantos están por debajo de la medía aritmética.
*int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21}"
 * @authors: Jostyn, Edison
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
    int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
    int sumatoria = 0, conteoInf = 0, conteoSup = 0; double media=0;
        for (int valor : arreglo) {
            sumatoria += valor;
        }
        media = sumatoria / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo [i] < media)
            conteoSup++; 
            else
                conteoInf++;
        }
        System.out.println("Por arriba de " +media+ "hay: " +conteoSup);
        System.out.println("Por debajo de " +media+ "hay: " +conteoInf);
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: Pegue aquí la evidencia de la ejecución del .java
 */
