package com.exercicio.ifElse;

import java.util.Scanner;

public class voto {
    public static void main(String[] args) {
       Scanner ler = new Scanner(System.in);

       int idade;
       
       System.out.println("Digite a sua idade: ");
       idade = ler.nextInt();

       if(idade >= 16){
        System.out.println("Você pode votar, pois é maior de 16!");
       }else{
        System.out.println("Você é menor de idade então não pode votar!!!");
       }
    }
}
