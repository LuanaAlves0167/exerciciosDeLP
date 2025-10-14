package com.exercicio.atividade10e9;

import java.util.Scanner;

public class investimento15por100to {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double valorF, invesF, imposto;

        System.out.println("Digite o valor do seu investimento total: ");
        valorF = ler.nextDouble();
        
        imposto = (valorF * 0.15);
        invesF= valorF - imposto;

        System.out.println("O valor do seu imposto a pagar é: " + imposto);

        System.out.println("O valor do seu investimento após o imposto é: " + invesF);
    }
}



        //     /\____/\          __
        //   = -- . --  =       / __\
        //    \________/_______/ /
        //      |       \  \ \  /
        //      | ___   ______ |
        //      |/    \/   \/ \/