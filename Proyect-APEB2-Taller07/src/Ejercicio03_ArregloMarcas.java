import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un
 * arreglo de cadenas. El arreglo almacena el número de elementos que el usuario
 * lo disponga. Se puede plantear el escenario que se ingresen nombres de marcas
 * de vehículos. Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo
 * solo debe permitir ingresar ese número de elementos. Considerar las
 * siguientes excepciones, no se contabilizan dentro del número de elementos,
 * marcas que empiecen con las letras A, C, T."
 * @authors: Edison, Jostyn
 * @version 1.0
 */
public class Ejercicio03_ArregloMarcas {
    public static void main(String[] args) {
        int tamanio = 0;
        String marca;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Ingrese tamanio: ");
        tamanio = tcl.nextInt();
        String marcas[] = new String[tamanio];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.print("Ingrese marca: ");
                marca = tcl.next();
                char ini = marca.charAt(0);
                if (ini != 'A' && ini != 'C' && ini != 'T') {
                    break;
                } else {
                    System.out.println("Error marca");
                }
            }
            marcas[i] = marca;
        }
        System.out.print("Ingresos excitosos las marc son: ");
        System.out.print(Arrays.toString(marcas));
    }
}
/**
* *
* run:
* Ingrese tamanio: 2
* Ingrese marca: Toyota
* Error marca
* Ingrese marca: Casa
* Error marca
* Ingrese marca: Lapiz
* Ingrese marca: Pastel
* Ingresos excitosos las marc son: [Lapiz, Pastel]BUILD SUCCESSFUL (total time: 28 seconds)
 */