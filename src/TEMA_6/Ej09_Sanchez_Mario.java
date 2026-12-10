package TEMA_6;

import java.util.Scanner;

public class Ej09_Sanchez_Mario {
    public static void main(String[] args) {

        int numero, contador=0,j=0;
        int[] vector, posicion;
        vector = new int[100];
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriba un número y le dire en las posiciones del vector en las que se encuentra guardado el número: ");
        numero= sc.nextInt();

        for (int i=0;i<100;i++){
            vector[i]=(int)(1+Math.random()*10);
            if (numero==vector[i]){
                contador++;
            }
        }
        posicion=new int[contador];
        for (int i=0;i<100;i++){
            if (numero==vector[i]){
                posicion[j]=i;
                j++;
            }
        }
        for (int i=0;i<contador;i++){
            System.out.printf("El %d se encuentra en las posiciones %d\n", numero,posicion[i]);
        }
    }
}
