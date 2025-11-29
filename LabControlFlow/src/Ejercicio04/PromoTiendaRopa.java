package Ejercicio04;

import java.util.Scanner;

public class PromoTiendaRopa {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int precioCamisa = 30000;
        int precioPantalon = 50000;
        int precioChaqueta = 80000;

        String prendaSec;
        int prendaNum;
        String cantidadSec;
        int cantidadNum;

        System.out.println("===========================");
        System.out.println("1. Camisa\n2. Pantalón\n3. Chaqueta");
        System.out.println("===========================");
        System.out.println("Digite el NUMERO de la prenda");
        prendaSec = scanner.nextLine();
        prendaNum = Integer.parseInt(prendaSec);
        System.out.println("===========================");

        System.out.println("Digite la cantidad a comprar:");
        cantidadSec = scanner.nextLine();
        cantidadNum = Integer.parseInt(cantidadSec);
        System.out.println("===========================");

        int precioBase = 0;

        if (prendaNum == 1) {
            precioBase = precioCamisa;
            System.out.println("Seleccionó: Camisa");
        } else if (prendaNum == 2) {
            precioBase = precioPantalon;
            System.out.println("Seleccionó: Pantalón");
        } else if (prendaNum == 3) {
            precioBase = precioChaqueta;
            System.out.println("Seleccionó: Chaqueta");
        } else {
            System.out.println("Opción inválida");
            return;
        }

        int total = precioBase * cantidadNum;

        if (cantidadNum > 5) {
            total = (int)(total * 0.15);
            System.out.println("Se aplicó el 15% de descuento por comprar más de 5 unidades.");
        }

        System.out.println("Total a pagar: $" + total);
    }
}