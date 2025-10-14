package com.exercicio.ifElse;

import java.util.Scanner;

public class notaAluno {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double nota;

        System.out.println("Digite a primeira nota do aluno: ");
        nota = ler.nextDouble();

        if ((nota <= 0) || (nota >10)) {
            System.out.println("O aluno tirou " + nota + ", então a nota dele é Invalida!!!!!!!!!!!!");
        } else if (nota < 4) {
            System.out.println("O aluno tirou " + nota + ", então a nota dele é insuficiente!");
        } else if((nota >= 4) && (nota <= 6.9)){
            System.out.println("O aluno tirou " + nota + ", então a nota dele é Regular!");
        }else if((nota >= 7) && (nota <=8.9)){
            System.out.println("O aluno tirou " + nota + ", então a nota dele é Boa!");
        }else{
            System.out.println("O aluno tirou " + nota + ", então a nota dele é Excelente!");
        }
    }
}
