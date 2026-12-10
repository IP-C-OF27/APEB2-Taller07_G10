import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un 
 * arreglo de cadenas. El arreglo almacena el número de elementos que el 
 * usuario lo disponga. Se puede plantear el escenario que se ingresen nombres 
 * de marcas de vehículos.
 * Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
 * permitir ingresar ese número de elementos.
 * Considerar las siguientes excepciones, no se contabilizan dentro del número de elementos, marcas que empiecen con las letras A, C, T."
 * @authors: Jostyn, Edison
 * @version 1.0
 */
public class Ejercicio03_ArregloMarcas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        //SINTAXIS
        //DECLARACION DEL ARREGLO   INICIALIZACION DEL ARREGLO
        //tipoArreglo nomArr [] = new tipoArreglo [cantidadValores]
        int cont = 0, lim;
        System.out.print("Ingrese limite: ");
        lim = tcl.nextInt();
        String marcas[] = new String[lim];
        String marca;
        while(cont < lim) {
            while (true) {
            System.out.print("Ingrese la marca: ");
            marca = tcl.next();
            if (marca.charAt(0)!= 'A'&& marca.charAt(0)!= 'C' && 
                marca.charAt(0)!= 'T') {
                break;
            }
        }
        marcas [cont] = marca;
        cont ++;
        }
        System.out.println("MARCAS INGRESADAS: " + Arrays.toString(marcas));
    }
    }
/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
