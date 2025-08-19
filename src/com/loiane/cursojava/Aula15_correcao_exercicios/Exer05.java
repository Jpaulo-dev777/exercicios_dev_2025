package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer05 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println(" Digite a nota1 : ");
        double nota1 = sc.nextDouble();

        System.out.println(" Digite a nota2 : ");
        double nota2 = sc.nextDouble();

        double media = (nota1 + nota2)/2;

        if(media >= 7 && media < 10){
            System.out.println("aprovado");

        } else if (media < 7) {
            System.out.println("Reprovado");
            
        }else {
            System.out.println( " Aprovado com distinção, fera!");
        }
    }
}
