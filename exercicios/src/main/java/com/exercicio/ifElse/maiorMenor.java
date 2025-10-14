package com.exercicio.ifElse;

import java.util.Scanner;

// Escreva um algoritmo que calcule se o usuário é maior ou menor de idade, o
//usuário deverá informar quantos anos ele tem, e o algoritmo deverá retornar uma
//mensagem dizendo se ele é maior ou menor de idade.

public class maiorMenor {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        int idade;

        System.out.println("Digite sua idade: ");
        idade = ler.nextInt();

        if(idade >= 18){
            System.out.println("Você tem mais de 18 anos então é maior de idade.");
        }else{
            System.out.println("Você tem menos de 18 anos então é menor de idade!!!");
        }
    }
}
