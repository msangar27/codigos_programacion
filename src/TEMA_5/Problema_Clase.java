package TEMA_5;

import java.util.Scanner;

public class Problema_Clase {
    public static void main(String[] args) {

        String nombre;
        int numeroAlumno, asignaturas;
        double nota, notaMedia = 0, mediaClase = 0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe el número de alumnos de tu clase: ");
        numeroAlumno = sc.nextInt();
        while (numeroAlumno <= 0) {
            System.out.print("\nNúmero de alumnos no valido. Escriba un número válido: ");
            numeroAlumno = sc.nextInt();
        }
        System.out.print("\nEscribe el número de materias: ");
        asignaturas = sc.nextInt();
        while (asignaturas <= 0) {
            System.out.print("\nNúmero de materias no valido. Escriba un número válido: ");
            asignaturas = sc.nextInt();

        }

        for (int i = 1; i <= numeroAlumno; i++) {
            sc.nextLine();
            System.out.printf("\nNombre del alumno %d:  ", i);
            nombre = sc.nextLine();
            for (int j = 1; j <= asignaturas; j++) {
                System.out.printf("\nNota de la materia %d: ", j);
                nota = sc.nextDouble();
                while (nota > 10) {
                    System.out.print("\nNota no válida. Introduzca una nota válida.");
                    nota = sc.nextDouble();
                }
                notaMedia += nota;
            }
            notaMedia /= asignaturas;
            System.out.printf("\nLa nota media del alumno %S es: %.2f ", nombre, notaMedia);
            mediaClase += notaMedia;
            notaMedia = 0;
        }
        mediaClase /= numeroAlumno;
        System.out.printf("\nLa nota media de la clase es: %.2f ", mediaClase);
    }
}
