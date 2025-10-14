package com.exercicio.atividadesIniciais;

import java.util.Scanner;

// Faça um programa que criei um simulador de investimento, onde o usuário irá 
// informar o valor que deseja investir e selecionar uma das opções abaixo de 
// investimento: 
// - Tesouro Direto – Retorno esperado de 10% sob o valor aplicado; 
// - Fundos Imobiliários – Retorno esperado de 15% sob o valor aplicado; 
// - Fundo de ações – Retorno esperado de 25% sob o valor aplicado;
// Ao final mostre qual o valor inicial informado, o tipo de investimento 
// selecionado e o valor final que o cliente poderá ganhar após o investimento. 

public class simuladorInvest {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Double valori, valorf;
        int n1, n2, result = 0, opcao;

        System.out.println("Digite o valor que vc quer investir: ");
        valori = ler.nextDouble();

        System.out.println("Selecione uma das opçoes abaixo para otipo do seu investimento: ");

        System.out.println("1- Tesouro Direto: Retorno esperado de 10% sob o valor aplicado.");
        System.out.println("2- Fundos Imobiliários: Retorno esperado de 15% sob o valor aplicado");
        System.out.println("3- Fundos Imobiliários: Retorno esperado de 25% sob o valor aplicado.");
        opcao = ler.nextInt();

        if (opcao == 1) {

            valorf = valori + (valori/0.10);
            System.out.println("O valor inicial do investimento é: " + valori);
            System.out.println("O tipo do seu investimento é Tesouro Direto e o retorno será: " + valorf);

        } else if (opcao == 2) {

            valorf = valori + (valori/0.15);
            System.out.println("O valor inicial do investimento é: " + valori);
            System.out.println("o tipo do seu investimento é Fundos Imobiliários e o retorno será: " + valorf);

        } else if (opcao == 2) {

            valorf = valori + (valori/0.25);
            System.out.println("O valor inicial do investimento é: " + valori);
            System.out.println("o tipo do seu investimento é Fundos Imobiliários e o retorno será: " + valorf);

        } else {
            System.out.println("Opção invalida! ");

        }

    }

}
