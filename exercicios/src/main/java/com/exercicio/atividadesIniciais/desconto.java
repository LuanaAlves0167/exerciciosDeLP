package com.exercicio.atividadesIniciais;

import java.util.Scanner;

// O cliente irá informar o valor 4 produtos de uma possível compra, faça um 
// programa que apresente o valor final da compra, e também apresente o valor 
// final da compra com desconto de 5% se o valor total da compra for maior ou igual 
// a 350 reais.
public class desconto {
    public static void main(String[] args) {
         Scanner ler = new Scanner(System.in);

         double prod1, prod2, prod3, prod4, valorF, desconto;

         System.out.println("Digite o valor do primeiro produto: ");
         prod1 = ler.nextDouble();
         System.out.println("Digite o valor do segundo produto: ");
         prod2 = ler.nextDouble();
         System.out.println("Digite o valor do terceiro produto: ");
         prod3 = ler.nextDouble();
         System.out.println("Digite o valor do quarto produto: ");
         prod4 = ler.nextDouble();

         valorF= prod1+prod2+prod3+prod4;

         if(valorF >= 350){
            desconto= valorF * 0.05;
            desconto= valorF - desconto;

            System.out.println("Sua compra foi mais de R$350, então você receberá 5% de desconto!");
            System.out.println("o valor da sua compra é: R$" + desconto);
         }else{
            System.out.println("o valor da sua compra é: R$" + valorF);
         }
         
    }
}
