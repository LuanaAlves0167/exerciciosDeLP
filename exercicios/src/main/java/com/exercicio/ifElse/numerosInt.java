package com.exercicio.ifElse;

import java.util.Scanner;

// Desenvolva um programa que leia dois números inteiros. O algoritmo deve
//informar qual dos dois é maior ou se eles são iguais.

public class numerosInt {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int n1, n2;

        System.out.println("Digite o primeiro numero: ");
        n1 = ler.nextInt();

        System.out.println("Digite o valor do segundo numero: ");
        n2 = ler.nextInt();

        if(n1 < 0 || n2 < 0){
             System.out.println("Os numeros não podem ser negativos");
        }else if(n1 < n2){
            System.out.println("O numero maior é o segundo numero(" + n2 + ").");
        }else if(n1 > n2){
           System.out.println("O numero maior é o primeiro numero(" + n1 + ").");
        }else{
            System.out.println("Os dois numeros são iguais!");
        }
    }
}
