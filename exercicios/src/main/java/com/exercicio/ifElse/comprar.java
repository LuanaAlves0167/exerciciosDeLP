package com.exercicio.ifElse;

import java.util.Scanner;

public class comprar {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double valor, valordesc;

        System.out.println("Digite o valor da compra: ");
        valor = ler.nextDouble();

//Menor que R$100,00 → não há desconto.
//Entre R$100,00 e R$200,00 → 10% de desconto.
//Acima de R$200,00 → 20% de desconto.
//Mostre o valor final da compra com o desconto aplicado

        if(valor < 100){
            System.out.println("O valor final da compra não tera desconto, então sua conta continuará sendo: " + valor);

        }else if( valor > 100 && valor <= 199.99){
            valordesc = (valor * 0.1) - valor;
            System.out.println("Sua compra receberá 10% de desconto! E o valor final da compra será: " + valordesc);

        }else{
            valordesc = (valor * 0.2) - valor;
            System.out.println("Sua compra receberá 20% de desconto! E o valor final da compra será: " + valordesc);
        }
    }
}
