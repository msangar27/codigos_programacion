package TEMA_6;

import java.util.Scanner;

public class Ej_10_Sanchez_Mario {
    public static void main(String[] args) {

        int numeroPersonas, arribaMedia = 0, abajoMedia = 0;
        double[] alturas;
        double media = 0, alturaMaxima = 0, alturaMinima = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántas personas pertenecen a tu grupo? ");
        numeroPersonas = sc.nextInt();
        while (numeroPersonas <= 0) {
            System.out.print("Número introducido no válido. Introduce un numero válido: ");
            numeroPersonas = sc.nextInt();
        }
        alturas = new double[numeroPersonas];

        for (int i = 0; i < numeroPersonas; i++) {
            System.out.printf("La persona %d mide: ", i + 1);
            alturas[i] = sc.nextDouble();
            while (alturas[i]<=0){
                System.out.print("Escribe una altura válida: ");
                alturas[i] = sc.nextDouble();
            }
            media += alturas[i];
            alturas[i] = alturaMinima;
            if (alturas[i] > alturaMaxima) {
                alturaMaxima = alturas[i];
            }
            if (alturas[i] < alturaMinima) {
                alturaMinima = alturas[i];
            }
        }
        media /= numeroPersonas;
        for (int i = 0; i < numeroPersonas; i++) {
            if (alturas[i] > media) {
                arribaMedia++;
            }
            if (alturas[i] < media) {
                abajoMedia++;
            }
        }

        System.out.println("-----------------------");
        System.out.printf("La altura media es: %.2f\n", media);
        System.out.printf("La altura máxima es: %.2f\n", alturaMaxima);
        System.out.printf("La altura mínima es: %.2f\n", alturaMinima);
        System.out.printf("Hay %d personas que miden por encima de la media:\n", arribaMedia);
        System.out.printf("Hay %d personas que miden por debajo de la media:\n", abajoMedia);

    }
}
