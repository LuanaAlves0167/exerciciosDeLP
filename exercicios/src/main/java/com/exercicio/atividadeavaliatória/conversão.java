package com.exercicio.atividadeavaliatória;

import java.util.Scanner;

public class conversão {
        public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float cel, fah, kel;

        System.out.println("Digite a temperatura em graus celsius: ");
        cel = ler.nextFloat();

         fah=(9*cel+160) / 5;

         kel = cel + 273.15f;

         System.out.printf("A temperatura em Fahrenheit é:  %.2f%n", fah);
         System.out.printf("A temperatura em Kelvin é:  %.2f%n", kel);

    }
}
