package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class conversao {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float cel, fah;

        System.out.println("Digite a temperatura em graus celsius: ");
        cel = ler.nextFloat();

         fah=(9*cel+160) / 5;

         System.out.println("A temperatura em Fahrenheit é: " + fah);

    }
}
