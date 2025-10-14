package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class basico {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String nome;
        Integer idade;
        Integer proxano=0;

        System.out.println("Digite o seu nome: ");
        nome = ler.nextLine();

        System.out.println("Digite o sua idade: ");
        idade = ler.nextInt();

        proxano = idade + 1;

        System.out.println("O seu nome é " + nome + " e sua idade é " + idade + " e no proximo ano vc tera " + proxano + " anos");
    }
}