package com.exercicio.ifElse;

import java.util.Scanner;

public class nivelTemperatura {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double cel;

        System.out.println("Digite a temperatura: ");
        cel = ler.nextDouble();

        if(cel < 0){
            System.out.println("A temperatura é congelante!!!");
        }else if( cel >=0 & cel <=25){
            System.out.println("A temperatura esta agradavel.");
        }else{
            System.out.println("A temperatura esta quente~");
        }
    }
}
