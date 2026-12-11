/*
Autor: Mario Sánchez García
Curso: 1ºDAW
Asignatura: Programación
Resumen: El programa realiza la factura y calcula el total de un paquete.
 */


import java.util.Scanner;

public class Paqueteria {
    public static void main(String[] args) {

        //DECLARACIÓN DE VARIABLES
        Scanner sc = new Scanner(System.in);
        final double IVA = 0.21;
        final double RESTO_PENINSULA = 3.20;
        final double ZONA_BALEARES = 9.40;
        final double RECARGO_URGENTE = 6.30;
        final double NO_RECARGO_URGENCIA = 0;
        final double RECARGO_PESO_LIGERO = 4.90;
        final double RECARGO_PESO_MEDIO = 7.90;
        final double RECARGO_PESO_PESADO = 13.90;
        final int ZONA_CADIZ = 0;
        final int PESO_MAXIMO = 20000;
        final int PESO_MINIMO = 0;
        final int PESO_LIGERO_MAXIMO = 1000;
        final int PESO_MEDIO_MAXIMO = 5000;
        double tarifaBase = 0;
        double precioBase;
        boolean urgencia = false;

        //ENTRADA DE DATOS
        System.out.print("Peso del paquete en gramos: ");
        int pesoGramos = sc.nextInt();
        System.out.print("Zona de destino (1: Provincia de Cádiz, 2: Resto de la Península, 3: Baleares): ");
        int zona = sc.nextInt();
        System.out.print("Envio urgente (S/N): ");
        char urgente = Character.toUpperCase(sc.next().charAt(0));
        sc.nextLine();
        System.out.print("Nombre completo de quien lo recibe: ");
        String nombre = sc.nextLine();
        sc.close();

        //VALIDACIÓN DE DATOS
        if (pesoGramos <= PESO_MINIMO || pesoGramos > PESO_MAXIMO) {
            System.out.printf("\n ERROR: Peso no válido");
            System.exit(0);
        }
        if (zona != 1 && zona != 2 && zona != 3) {
            System.out.printf("\n ERROR: Zona no válido");
            System.exit(0);
        }
        if (urgente == 'S') {
            urgencia = true;
        }

        // PROCESO DE CÁLCULO
        if (pesoGramos <= PESO_LIGERO_MAXIMO) {
            tarifaBase = RECARGO_PESO_LIGERO;
        }
        if (pesoGramos > PESO_LIGERO_MAXIMO && pesoGramos <= PESO_MEDIO_MAXIMO) {
            tarifaBase = RECARGO_PESO_MEDIO;
        }
        if (pesoGramos > PESO_MEDIO_MAXIMO) {
            tarifaBase = RECARGO_PESO_PESADO;
        }
        double suplementoZona = switch (zona) {
            case 1 -> ZONA_CADIZ;
            case 2 -> RESTO_PENINSULA;
            case 3 -> ZONA_BALEARES;
            default -> 0;
        };
        if (urgencia) {
            precioBase = tarifaBase + suplementoZona + RECARGO_URGENTE;
        } else {
            precioBase = tarifaBase + suplementoZona;
        }
        double precioIva = precioBase * IVA;
        double precioTotal = precioBase + precioIva;

        //SALIDA DE DATOS
        System.out.printf("----------- TICKET -----------%n");
        System.out.printf("Destinatario: %S%n", nombre);
        System.out.printf("Peso: %d g%n", pesoGramos);
        System.out.printf("Zona: %d%n", zona);
        System.out.printf("%-18s%8.2f EUR%n", "Tarifa base:", tarifaBase);
        System.out.printf("%-18s%8.2f EUR%n", "Suplemento zona:", suplementoZona);
        if (urgencia) {
            System.out.printf("%-18s%8.2f EUR%n", "Recargo urgente:", RECARGO_URGENTE);
        } else {
            System.out.printf("%-18s%8.2f EUR%n", "Recargo urgente:", NO_RECARGO_URGENCIA);

        }
        System.out.printf("%-18s%8.2f EUR%n", "Subtotal:", precioBase);
        System.out.printf("%-18s%8.2f EUR%n", "IVA (21%): ", precioIva);
        System.out.printf("%-18s%8.2f EUR%n", "TOTAL:", precioTotal);
    }
}
