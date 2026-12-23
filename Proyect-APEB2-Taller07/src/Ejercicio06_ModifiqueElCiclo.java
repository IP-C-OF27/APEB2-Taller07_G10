
import java.util.Scanner;

/**
 * Ejercicio 06: "Analice el siguiente código

Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
* "Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario
* ingrese por teclado una letra que coincida con la primera letra de los
* "nombres" contenidos en el arreglo estudiantes . Debe usar un ciclo repetitivo
* para recorrer el arreglo estudiantes , y no quemar de forma constante dichos 
* iniciales, imagine que los estudiantes podrían contener millones de nombres, 
* por lo que fijar iniciales, es ineficiente."
 * @author Jostyn, Edison
 * @version 1.0
 */
public class Ejercicio06_ModifiqueElCiclo {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
            String ini;
            boolean bandera = true;
            while(bandera){
                System.out.println("Ingrese una letra");
                ini = entrada.nextLine();
                for (String estudiante : estudiantes) {
                    String primeraLetra = estudiante.substring(0, 1);
                    if (ini.equalsIgnoreCase(primeraLetra)){
                        bandera = false;
                        break;
                    }
                }
            }
            System.out.println("¡Coincidencia encontrada! Saliendo del programa.");
        }
    }
/***
 * EVIDENCIA DEL RUN:
 * compile-single:
 * run-single:
 * Ingrese una letra
 * g
 * Ingrese una letra
 * t
 * �Coincidencia encontrada! Saliendo del programa.
 * BUILD SUCCESSFUL (total time: 27 seconds)
 */
}
