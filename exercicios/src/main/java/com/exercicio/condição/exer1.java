package com.exercicio.condição;

import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float nt1, nt2, nt3, nt4, media, n = 0;
        String nome;

        System.out.println("Digite o nome do(a) aluno(a): ");
        nome = ler.nextLine();
        System.out.println("Digite a primeira nota: ");
        nt1 = ler.nextFloat();
        System.out.println("Digite a segunda nota: ");
        nt2 = ler.nextFloat();
        System.out.println("Digite a terceira nota: ");
        nt3 = ler.nextFloat();
        System.out.println("Digite a quarta nota: ");
        nt4 = ler.nextFloat();

        media = (nt1 + nt1 + nt1 + nt1) / 4;

        if (media >= 7) {
            System.out.println("A media final do(a) aluno(a) " + nome + " é: " + media);
            System.out.println("O aluno foi aprovado!!!");
        } else {
            System.out.println("A media final do(a) aluno(a) " + nome + " é: " + media);
            System.out.println("O aluno foi reprovado...");
        }

    }
}
