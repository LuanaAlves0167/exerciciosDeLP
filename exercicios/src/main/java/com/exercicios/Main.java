package com.exercicios;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, media;

        System.out.println("Digite a primeira nota do aluno: ");
        nota1 = ler.nextDouble();
        System.out.println("Digite a segunda nota do aluno: ");
        nota2 = ler.nextDouble();
        System.out.println("Digite a terceira nota do aluno: ");
        nota3 = ler.nextDouble();
        System.out.println("Digite a quarta nota do aluno: ");
        nota4 = ler.nextDouble();

        media = (nota1 + nota2 + nota3 + nota4) / 4;
        // média abaixo de 5 = "Reprovado",
        // entre 5 e 6.9 = "Recuperação",
        // 7 ou mais = "Aprovado"

        if (media < 5) {
            System.out.println("O aluno tirou " + media + "Então ele está reprovado! ");
        } else if (media >= 5 && media <= 6.9) {
            System.out.println("O aluno tirou " + media + "Então ele está de recuperação. ");
        } else {
            System.out.println("O aluno tirou " + media + "Então ele está aprovado! ");
        }
    }
}