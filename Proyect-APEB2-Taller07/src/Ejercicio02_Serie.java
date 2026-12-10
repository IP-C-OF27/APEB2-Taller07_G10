/**
 * Ejercicio 02: "Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos"
 * @authors: Edison, Jostyn
 * @version 1.0
 */
public class Ejercicio02_Serie {
    public static void main(String[] args) {
        boolean esPrimo = true;
        int a = 0, b = 1, fib, cantP = 1, sec = 2, lim = 10;
        fib = a + b;
        System.out.println("FIBO");
        while (cantP <= lim) {
            for (int j = 2; j < sec; j++) {
                if (sec % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                fib = a + b;
                a = b;
                b = fib;
                System.out.print(fib + "/" + sec + ", ");
                cantP++;
            }
            sec++;
            esPrimo = true;
        }
        System.out.println("");
    }
}
/***
* EVIDENCIA DEL RUN:
*run:
* FIBO
1/2, 2/3, 3/5, 5/7, 8/11, 13/13, 21/17, 34/19, 55/23, 89/29, 
BUILD SUCCESSFUL (total time: 0 seconds)
 */