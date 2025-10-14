package com.exercicio.condição;

import java.util.Scanner;

public class trocadevalores {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int A, B;

        System.out.println("Digite o valor da variavel A");
        A = ler.nextInt();
        System.out.println("Digite o valor da variavel B");
        B = ler.nextInt();

        System.out.println("O valor da variavel A " + A);
        System.out.println("O valor da variavel B " + B);

        if (A >= 10) {
            A = A + 10;
            System.out.println("O  valor da variavel A é: " + A);
        } else {
            B = B + 10;
            System.out.println("O valor da variavel B é: " + B);
        }

    }
}
