package com.exercicio.atividade10e9;

import java.util.Scanner;

public class colaborador {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double slFinal, horasP, horasS, horasT, horasQ, porcem, porcemtransfor, valorH;

        System.out.println("Digite quantas horas o colaborador trabalhou na primeira semana: ");
        horasP = ler.nextDouble();
        System.out.println("Digite quantas horas o colaborador trabalhou na segunda semana: ");
        horasS = ler.nextDouble();
        System.out.println("Digite quantas horas o colaborador trabalhou na terceira semana: ");
        horasT = ler.nextDouble();
        System.out.println("Digite quantas horas o colaborador trabalhou na quarta semana: ");
        horasQ = ler.nextDouble();
        System.out.println("Digite quanto vale cada hora trabalhada: ");
        valorH = ler.nextDouble();
 
        slFinal = (horasP + horasS + horasT + horasQ) * valorH;

        System.out.println("Digite a porcentagem de aumento se nescessario. Caso contrario digite 0: ");
        porcem = ler.nextFloat();

        porcemtransfor = porcem / 100;
        slFinal = (porcemtransfor * slFinal) + slFinal;

        System.out.println("O salario final do colaborador com " + porcem + "% de aumento será: " + slFinal);

    }
}
