package TEMA_6;

import java.util.Scanner;

public class Ej08_Sanchez_Mario {
    public static void main(String[] args) {

        int contador = 0, mayor = 0;
        double numero;
        double[] vector;
        vector = new double[100];
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriba un número entre 0 y 1: ");
        numero = sc.nextDouble();

        for (int i = 0; i < 100; i++) {
            vector[i] = Math.random();
            if (vector[i] == numero) {
                contador++;
            }
            if (numero < vector[i]) {
                mayor++;
            }
        }

        System.out.printf("El número introducido es mayor que el vector %d veces e igual %d veces",mayor, contador);
    }
}
