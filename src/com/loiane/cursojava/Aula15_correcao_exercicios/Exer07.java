package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor1 :");
        double valor1 = sc.nextDouble();
        System.out.println("Digite o valor2 :");
        double valor2 = sc.nextDouble();
        System.out.println("Digite o valor3 :");
        double valor3 = sc.nextDouble();

        if(valor1 >= valor2 && valor1 >= valor3){
            System.out.println("valor1 é maior ");
        } else if (valor2 >= valor1 && valor2 >= valor3) {
            System.out.println("valor2 é maior ");

        }else {
            System.out.println("valor3 é maior ");
        }
        if(valor1 <= valor2 && valor1 <= valor3){
            System.out.println(" valor1 é menor");
        } else if (valor2 <= valor1 && valor2 <= valor3) {
            System.out.println("valor2 é menor");

        }else {
            System.out.println("valor3 é menor");
        }
    }
}
