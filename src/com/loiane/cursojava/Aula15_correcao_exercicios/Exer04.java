package com.loiane.cursojava.Aula15_correcao_exercicios;

import java.util.Scanner;

public class Exer04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma letra para saber se vogal ou consoante :");
        String letra = sc.next();
        //Com o cursor nessa linha e pressionando Ctrl + D,dica para copiar para baixo ,

        /*if (letra.equalsIgnoreCase("a") ||
                letra.equalsIgnoreCase("e") ||
                letra.equalsIgnoreCase("i") ||
                letra.equalsIgnoreCase("o") ||
                letra.equalsIgnoreCase("u")) {
                System.out.println("É uma vogal");
        }else {
            System.out.println("consoante");
        }
        {
        }*/

        // Eu posso ver quantos caracteres eu tenho nessa String
        if (letra.length() > 1) {
            System.out.println("Não é uma letra válida ");
        }else {
            //Outra forma é usar o switch case
            switch (letra) {
                case "a":
                case "e":
                case "i":
                case "o":
                case "u":
                case "A":
                case "E":
                case "I":
                case "O":
                case "U":
                    System.out.println("vogal");
                    break;
                default:
                    System.out.println("consoante");

            }


        }
    }
}
