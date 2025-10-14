package com.exercicio.atividadeavaliatória;

import java.util.Scanner;

public class consumo {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        float distan, combust, consumo;

        System.out.println("Digite a distancia total percorrida em kilometros(km): ");
        distan = ler.nextFloat();

        System.out.println("Digite o total de combustivel gasto na viagem em litros(l): ");
        combust = ler.nextFloat();

        consumo = distan / combust;

        System.out.println("O consumo médio do carro em km/l é: " + consumo);
    }
}
