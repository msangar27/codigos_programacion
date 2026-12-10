package TEMA_5;

import java.util.Scanner;

public class Ej05_Sanchez_Mario {
    public static void main(String[] args) {

        int num;
        Scanner sc = new Scanner(System.in);

        System.out.print("Escribe un número y le pondre su factorial: ");
        num= sc.nextInt();

        do {
            System.out.print("Escribe un número válido: ");
            num= sc.nextInt();
        } while (num<0);

        for (int i=1;i<num;i++){

        }
    }
}
