package com.exercicio.atividadesIniciais;

//Faça um algoritmo que receba 2 números e ao final mostre a soma, subtração, multiplicação e a divisão dos números lidos.
public class calculadora {
    public static void main(String[] args) {
        float sub, mult, div, soma, n1 = 22, n2 = 5;

        soma = n1 + n2;
        sub = n1 - n2;
        mult = n1 * n2;
        div = n1 / n2;
        System.out.println(" A soma dos numeros é: " + soma);
        System.out.println(" A subtração dos numeros é: " + sub);
        System.out.println(" A multiplicação dos numeros é: " + mult);
        System.out.println(" A divisão dos numeros é: " + div);
    }
}