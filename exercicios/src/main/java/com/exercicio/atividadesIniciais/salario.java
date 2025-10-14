package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class salario {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double slmensal, porcen, novosl;

        System.out.println("Digite o salario mensal do seu funcionario: ");
        slmensal= ler.nextDouble();
        System.out.println("Digite o porcentual de reajuste do salrio seu funcionario: ");
        porcen= ler.nextDouble();

        novosl= (slmensal * (porcen/100)) + slmensal;

        System.out.println("O novo salario do seu funcionario é: " + novosl);
    }
}
