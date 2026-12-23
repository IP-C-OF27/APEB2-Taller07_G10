
import java.util.Random;

/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes,
 * de los cuales al finalizar el ciclo, la Dirección de la carrera de 
 * Computación a solicitó las siguientes estadísticas en función a los 
 * promedios obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices,
 * y para el promedio por estudiante, no ingrese el valor, si se debe
 * autogenerar) .

 * Promedio del ciclo, del paralelo C.
 * Listado de estudiantes con su nota por encima del promedio.
 * Listado de estudiantes con su nota por debajo del promedio.
 * Estudiante con la mejor calificación.
 * Estudiante con la calificación más baja."
 * @author Jostyn, Edison
 * @version 1.0
 */
public class Ejercicio07_CuentaCon24Estudiantes {
    public static void main(String[] args) {
        double[] promedios = new double[24];
        Random generador = new Random();
        double suma = 0;
        double promedioGeneral;
        System.out.println("--- REGISTRO DE NOTAS AUTOGENERADAS ---");
        for (int i = 0; i < promedios.length; i++) {
            // Genera un número aleatorio entre 0.0 y 10.0
            promedios[i] = generador.nextDouble() * 10; 
            suma += promedios[i];   
            System.out.printf("Estudiante %d: %.2f\n", (i + 1), promedios[i]);
        }
        promedioGeneral = suma / promedios.length;
        System.out.println("\n=========================================");
        System.out.printf("Promedio del ciclo (Paralelo C): %.2f\n", promedioGeneral);
        System.out.println("=========================================");
        System.out.println("\n--- ESTUDIANTES POR ENCIMA DEL PROMEDIO ---");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] > promedioGeneral) {
                System.out.printf("Estudiante %d -> Nota: %.2f\n", (i + 1), promedios[i]);
            }
        }
        System.out.println("\n--- ESTUDIANTES POR DEBAJO DEL PROMEDIO ---");
        for (int i = 0; i < promedios.length; i++) {
            if (promedios[i] < promedioGeneral) {
                System.out.printf("Estudiante %d -> Nota: %.2f\n", (i + 1), promedios[i]);
            }
        }
        double notaMayor = promedios[0];
        int posMayor = 0;
        double notaMenor = promedios[0];
        int posMenor = 0;
        for (int i = 1; i < promedios.length; i++) {
            if (promedios[i] > notaMayor) {
                notaMayor = promedios[i];
                posMayor = i;
            }
            if (promedios[i] < notaMenor) {
                notaMenor = promedios[i];
                posMenor = i;
            }
        }
        System.out.println("\n=========================================");
        System.out.printf("Mejor calificación: Estudiante %d con %.2f\n", (posMayor + 1), notaMayor);
        System.out.printf("Calificación más baja: Estudiante %d con %.2f\n", (posMenor + 1), notaMenor);
        System.out.println("=========================================");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * compile-single:
 * run-single:
 * --- REGISTRO DE NOTAS AUTOGENERADAS ---
 * Estudiante 1: 8,76
 * Estudiante 2: 3,65
 * Estudiante 3: 4,62
 * Estudiante 4: 5,85
 * Estudiante 5: 1,55
 * Estudiante 6: 4,18
 * Estudiante 7: 4,87
 * Estudiante 8: 4,97
 * Estudiante 9: 2,75
 * Estudiante 10: 5,45
 * Estudiante 11: 10,00
 * Estudiante 12: 2,94
 * Estudiante 13: 3,24
 * Estudiante 14: 9,60
 * Estudiante 15: 0,23
 * Estudiante 16: 3,27
 * Estudiante 17: 1,21
 * Estudiante 18: 2,60
 * Estudiante 19: 9,65
 * Estudiante 20: 6,80
 * Estudiante 21: 7,62
 * Estudiante 22: 0,48
 * Estudiante 23: 0,56
 * Estudiante 24: 9,14
 * =========================================
 * Promedio del ciclo (Paralelo C): 4,75
 * =========================================
 * --- ESTUDIANTES POR ENCIMA DEL PROMEDIO ---
 * Estudiante 1 -> Nota: 8,76
 * Estudiante 4 -> Nota: 5,85
 * Estudiante 7 -> Nota: 4,87
 * Estudiante 8 -> Nota: 4,97
 * Estudiante 10 -> Nota: 5,45
 * Estudiante 11 -> Nota: 10,00
 * Estudiante 14 -> Nota: 9,60
 * Estudiante 19 -> Nota: 9,65
 * Estudiante 20 -> Nota: 6,80
 * Estudiante 21 -> Nota: 7,62
 * Estudiante 24 -> Nota: 9,14
 * --- ESTUDIANTES POR DEBAJO DEL PROMEDIO ---
 * Estudiante 2 -> Nota: 3,65
 * Estudiante 3 -> Nota: 4,62
 * Estudiante 5 -> Nota: 1,55
 * Estudiante 6 -> Nota: 4,18
 * Estudiante 9 -> Nota: 2,75
 * Estudiante 12 -> Nota: 2,94
 * Estudiante 13 -> Nota: 3,24
 * Estudiante 15 -> Nota: 0,23
 * Estudiante 16 -> Nota: 3,27
 * Estudiante 17 -> Nota: 1,21
 * Estudiante 18 -> Nota: 2,60
 * Estudiante 22 -> Nota: 0,48
 * Estudiante 23 -> Nota: 0,56
 * =========================================
 * Mejor calificaci�n: Estudiante 11 con 10,00
 * Calificaci�n m�s baja: Estudiante 15 con 0,23
 * =========================================
 * BUILD SUCCESSFUL (total time: 0 seconds)
 */