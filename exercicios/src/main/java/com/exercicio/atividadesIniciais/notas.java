package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float nt1, nt2, nt3, nt4, media, n=0;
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
 
        media = (nt1 + nt1 + nt1 + nt1) /4;
        System.out.println("A media final do(a) aluno(a) " + nome + " é: " + media);

    }
}
