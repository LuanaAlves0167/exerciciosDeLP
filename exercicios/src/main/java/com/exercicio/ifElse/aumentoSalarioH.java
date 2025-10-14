package com.exercicio.ifElse;

import java.util.Scanner;

// Monte um algoritmo que irá calcular o valor final do salário de um colaborador
//de acordo com as horas trabalhadas, o usuário deverá informar a quantidade de
//horas trabalhadas e o valor do salário base, se o valor de horas trabalhadas for
//maior ou igual a 35, aplicar 20% de aumento no salário base. 

public class aumentoSalarioH {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        double horasT, salarioI, aumento;

        System.out.println("Digite suas horas trabalhadas: ");
        horasT = ler.nextDouble();

        System.out.println("Digite o valor do seu salario base: ");
        salarioI = ler.nextDouble();

        if(horasT >= 35){
            aumento = (salarioI * 0.2) + salarioI; 
            System.out.println("Seu salario com o aumento de 20% ficou: " + aumento);  
        }else{
            System.out.println("Seu salario é: " + salarioI);  
        }
    }
}
