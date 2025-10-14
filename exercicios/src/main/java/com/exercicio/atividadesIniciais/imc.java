package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class imc {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float peso, altura, imc;

        System.out.println("Digite o peso: ");
        peso = ler.nextFloat();
        System.out.println("Digite a altura: ");
        altura = ler.nextFloat();

        imc= peso/(altura*altura);

        System.out.println("O IMC é: " + imc);
        System.out.printf("O IMC é: %.2f%n", imc); //diminui as casas decimais (o 2 representa o numero de casas que vc quer mostrar)
    }
}
