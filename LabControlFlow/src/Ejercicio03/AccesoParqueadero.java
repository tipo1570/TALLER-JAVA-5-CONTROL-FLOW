package Ejercicio03;

import java.util.Scanner;

public class AccesoParqueadero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final double precioRecargo = 0.20;
        int tarifaAuto = 5000;
        int tarifaMoto = 3000;
        int tarifaBici = 1000;
        String vehiculoSec;
        String horaEntrada;
        double subTotal;
        double total;
        double recargo;

        System.out.println("======================================================");
        System.out.println("1.Auto\n2.Moto\n3.Bici");
        System.out.println("======================================================");
        System.out.println("Digite el NUMERO de su vehiculo: ");
        vehiculoSec = scanner.nextLine();
        int vehiculoNum = Integer.parseInt(vehiculoSec);
        System.out.println("======================================================");
        System.out.println("Digite la hora de entrada del vehiculo: ");
        horaEntrada = scanner.nextLine();
        int hora = Integer.parseInt(horaEntrada);
        System.out.println("======================================================");


        if (vehiculoNum == 1) {
            System.out.println("Seleccionó Auto\n");
            if (hora >= 20){
                subTotal = hora * tarifaAuto;
                recargo = subTotal * precioRecargo;
                total = recargo + subTotal;
                System.out.println("Su total con recargo es: " + total );
            }
            else {
                total = hora * tarifaAuto;
                System.out.println("Su total es: " + total );
            }

        } else if (vehiculoNum == 2) {
            System.out.println("Seleccionó Moto\n");
            if (hora >= 20){
                subTotal = hora * tarifaMoto;
                recargo = subTotal * precioRecargo;
                total = recargo + subTotal;
                System.out.println("Su total con recargo es: " + total );
            }
            else {
                total = hora * tarifaMoto;
                System.out.println("Su total es: " + total );
            }

        } else if (vehiculoNum == 3) {
            System.out.println("Seleccionó Bici\n");
            if (hora >= 20){
                subTotal = hora * tarifaBici;
                recargo = subTotal * precioRecargo;
                total = recargo + subTotal;
                System.out.println("Su total con recargo es: " + total );
            }
            else {
                total = hora * tarifaBici;
                System.out.println("Su total es: " + total );
            }

        } else {
            System.out.println("Opción inválida");

        }

    }
}
