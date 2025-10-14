package com.exercicio.ifElse;

import java.util.Scanner;

//Escreva um programa que leia um número inteiro informado pelo usuário e
//mostre na tela se esse número é par ou ímpar.

public class imparPar {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n;

        System.out.println("Digite o um numero: ");
        n = ler.nextInt();

        if (n % 2 == 0) {
            System.out.println("O numero " + n + " é par.");
        } else {
            System.out.println("O numero " + n + " é impar.");
        }
    }
}
