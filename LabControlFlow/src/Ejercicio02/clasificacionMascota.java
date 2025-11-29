package Ejercicio02;

import java.util.Scanner;

public class clasificacionMascota {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //variables

        String tipoAnimal;
        int edadAnimal;


        System.out.println("===============================================");
        System.out.println("Tipos de animal: perro, gato, ave, otro ");
        System.out.println("-----------------------------------------------");
        System.out.println("Ingrese tal cual se ve en el ejemplo de arriba");
        System.out.println("-----------------------------------------------");
        System.out.println("Por favor ingrese que tipo de animal es: ");
        tipoAnimal = scanner.nextLine();
        String animal = tipoAnimal.toLowerCase();
        System.out.println("-----------------------------------------------");
        System.out.println("Por favor ingrese la edad del animal: ");
        edadAnimal = scanner.nextInt();
        boolean vacunas = true;

        if (tipoAnimal.equals("perro")) {
            System.out.println("===============================================");
            System.out.println("Su animal necesita un medico veterinario canino");
            if (edadAnimal >= 5) {
                System.out.println("Su animal necesita vacunas");
            } else {
                System.out.println("Su animal NO necesita vacunas");

            }
        } else if (tipoAnimal.equals("gato")) {
            System.out.println("===============================================");
            System.out.println("Su animal necesita un medico veterinario felino");
            if (edadAnimal >= 5) {
                System.out.println("Su animal necesita vacunas");
            } else {
                System.out.println("Su animal NO necesita vacunas");

            }
        } else if (tipoAnimal.equals("ave")) {
            System.out.println("===============================================");
            System.out.println("Su animal necesita un medico veterinario animales exóticos");
            if (edadAnimal >= 5) {
                System.out.println("Su animal necesita vacunas");
            } else {
                System.out.println("Su animal NO necesita vacunas");

            }


        } else if (tipoAnimal.equals("otro")) {
            System.out.println("===============================================");
            System.out.println("Su animal necesita un medico veterinario general");
            if (edadAnimal >= 5) {
                System.out.println("Su animal necesita vacunas");
            } else {
                System.out.println("Su animal NO necesita vacunas");

            }

        }
    }
}