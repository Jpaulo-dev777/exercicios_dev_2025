package com.loiane.cursojava.aula14;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        /*System.out.println("Entre com sua idade");

        int idade = sc.nextInt();

        if (idade >= 18){
            System.out.println("É maior de idade");

        }else {
            System.out.println("Não é maior de idade");
        }*/
        // outro exemplo com item :
        // barato <= 10
        // 10 < valor < 15 - pedir desconto
        // 15 <= valor 17 - pesquisar mais
        // >= 17 - muito caro

        System.out.println("Entre com o valor");
        double valor = sc.nextDouble();

        if (valor <= 10) {
            System.out.println("barato");
        } else if (valor > 10 && valor < 15) {
            System.out.println("pedir desconto");

        } else if (valor >= 15 && valor < 17) {
            System.out.println("pesquisar mais");
        } else {//valor >= 17
            System.out.println("Muito caro");

        }
    }
}
