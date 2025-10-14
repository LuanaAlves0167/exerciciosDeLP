package com.exercicio.ifElse;

import java.util.Scanner;

public class posinega {
    public static void main(String[] args) {
                Scanner ler = new Scanner(System.in);

                int n;
                System.out.println("Digite um numero: ");
                n = ler.nextInt();

                if( n >= 0){
                    System.out.println("Seu numero é positivo");
                }else{
                    System.out.println("O numero é negativo");
                }
    }
}
