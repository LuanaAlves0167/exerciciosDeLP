package com.exercicio.atividadesIniciais;

import java.util.Scanner;

public class retangulo {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        float base, altura, area;

        System.out.println("Digite o valor da base do retangulo: ");
        base = ler.nextFloat();

        System.out.println("Digite o valor da altura do retangulo: ");
        altura = ler.nextFloat();

        area =(base*altura) / 2;

        System.out.println("A area do retangulo: " + area);
    }
}
