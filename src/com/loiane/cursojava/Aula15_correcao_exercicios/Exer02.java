package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer02 {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor :");
        int valor = sc.nextInt();

        if (valor > 0) {
            System.out.println("valor positivo");

        } else if (valor == 0) {
            System.out.println("Neutro");
        } else {
            System.out.println("valor negativo");
        }
    }
}