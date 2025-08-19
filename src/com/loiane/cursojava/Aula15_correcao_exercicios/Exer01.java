package com.loiane.cursojava.Aula15_correcao_exercicios;
import java.util.Scanner;

public class Exer01 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro número : ");
        int num1 = sc.nextInt();
        System.out.println("Digite o segundo número : ");
        int num2 = sc.nextInt();

        if(num1 > num2){
            System.out.println("O num1 é maior : " + num1);
        }else {
            System.out.println("O num2 é maior : " + num2);

    }
        sc.close();
}
}
