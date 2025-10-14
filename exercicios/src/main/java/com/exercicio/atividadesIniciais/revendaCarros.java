package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class revendaCarros {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double vendas, slFixo, slFinal;

        System.out.println("Digite o valor total das vendas faturadas do seu funcionario: ");
        vendas = ler.nextDouble();

        System.out.println("Digite o salario fixo de seu funcionario: ");
        slFixo = ler.nextDouble();

        slFinal = (vendas * 0.05) + slFixo ;

        System.out.println("O valor do salario final do funcionario é: " + slFinal);

    }
}


//COM FLOAT

// slFinal = (vendas * 0.05f) + slFixo;

// Sufixo f: Ao multiplicar vendas * 0.05, o valor 0.05 precisa ser declarado como 0.05f, porque o float exige o sufixo f para números de ponto flutuante.