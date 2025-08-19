package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite  letra F ou M :");

        String letra = sc.next();
        if (letra.equalsIgnoreCase("f")){
            System.out.println("f - feminino");

        }else if (letra.equalsIgnoreCase("m")){
            System.out.println("m - masculino");
        }else {
            System.out.println("Sexo inválido");
        }

    }
}
