package Ejercicio01;

import java.util.Scanner;

public class SistemaFacturacion {
    public static void main(String[] args) {


    Scanner scanner = new Scanner(System.in);


    //descuentos

    final double desMemebresia = 0.10 ;
    final double desproductos = 0.5 ;


    //
    int valorCompra;
    int cantidadProductos;
    String tieneMembresia;
    double total;
    double descuento;

    System.out.println("Ingrese el Valor de la compra: ");
    valorCompra = scanner.nextInt();

    System.out.println("Ingrese la cantidad de productos: ");
    cantidadProductos = scanner.nextInt();


    System.out.println("----------Por favor digite 'si' solo si posee una cuenta premium----------");
    System.out.println("---------- De lo contrario por favor digite 'no' ----------");

    System.out.println("Posee una cuenta premium: ");
    tieneMembresia = scanner.nextLine();
    String membresia = tieneMembresia.toLowerCase();

    System.out.println("\n--- Su total es ---");

    if (tieneMembresia.equals("si") & cantidadProductos >= 5 ){
        descuento = valorCompra * desMemebresia;
        descuento += valorCompra * desproductos;
        total = descuento - valorCompra;
        System.out.println("\n======== TICKET DE COMPRA ========");
        System.out.println("\nPor ser cliente premium");
        System.out.println("\ny llevar mas de 5 productos");
        System.out.println("\nSu total a pagar es:" + total  );
        System.out.println("\n======== TICKET DE COMPRA ========");

    }


    else if ( tieneMembresia.equals("si") ){
        descuento = valorCompra * desMemebresia;
        total = descuento - valorCompra;
        System.out.println("\n======== TICKET DE COMPRA ========");
        System.out.println("\nPor ser cliente premium");
        System.out.println("\nSu total a pagar es:" + total  );
        System.out.println("\n======== TICKET DE COMPRA ========");

    }

    else if (cantidadProductos >= 5){
        descuento = valorCompra * desproductos;
        total = descuento - valorCompra;
        System.out.println("\n======== TICKET DE COMPRA ========");
        System.out.println("\nPor ser cliente premium");
        System.out.println("\ny llevar mas de 5 productos");
        System.out.println("\nSu total a pagar es:" + total  );
        System.out.println("\n======== TICKET DE COMPRA ========");

    }

    else {
        System.out.println("\n======== TICKET DE COMPRA ========");
        System.out.println("\nGracias por su compra");
        System.out.println("\nSu total a pagar es:" +  valorCompra );
        System.out.println("\n======== TICKET DE COMPRA ========");

    }

    }
}
