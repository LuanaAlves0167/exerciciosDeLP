package com.exercicio.ifElse;

import java.util.Scanner;

// Escreva um algoritmo que calcule o valor final a pagar de acordo com a
//quantidade de produtos comprados e o valor final da compra que o cliente deverá
//informar. Se a quantidade de produtos for superior ou igual a 20 aplicar 15% de
//desconto, do contrário aplicar somente 5%.

public class quantidadeProd {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double valor, quanti, valorf;

        System.out.println("Digite a quantidade de pães que ira comprar: ");
        quanti = ler.nextDouble();
        System.out.println("Digite o valor final da compra: ");
        valor = ler.nextDouble();
        System.out.println("Lembrando que se a qauntidade de produtos for maior que 20 será aplicado um desconto de 15%,");
        System.out.println("Se o a quantidade for menor que 20 tera um desconto de 5%.");

        if (quanti >= 20) {
            valorf = (valor * 0.15) - valor;
            System.out.println("O valor final da compra com o deesconto de 15% será: " + valorf);
        } else {
            valorf = (valor * 0.05) - valor;
            System.out.println("O valor final da compra com o aumento de 5% será: " + valorf);
        }
    }
}
