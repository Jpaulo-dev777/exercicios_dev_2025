package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o preço1 : ");
        double price1 = sc.nextDouble();
        System.out.println("Digite o preço2 : ");
        double price2 = sc.nextDouble();
        System.out.println("Digite o preço3 : ");
        double price3 = sc.nextDouble();

        if(price1 < price2 && price1 < price3){
            System.out.println("price 1 é o mais barato ");
        } else if (price2 < price1 && price2 < price3) {
            System.out.println("price 2 é o menor ");
        }else {
            System.out.println("price 3 é o menor ");
        }
        // Formatar com 2 casas decimais e pular linha
        System.out.printf("Preço 1: %.2f%n", price1);
        System.out.printf("Preço 2: %.2f%n", price2);
        System.out.printf("Preço 3: %.2f%n", price3);

        sc.close();


    }
}
