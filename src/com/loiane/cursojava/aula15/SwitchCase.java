package com.loiane.cursojava.aula15;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("digite um numero :  ");
        int diaSemana = sc.nextInt();

        // Com if :

        /*if (diaSemana == 1) {
            System.out.println("domingo");
        } else if (diaSemana == 2) {
            System.out.println("segunda");

        } else if (diaSemana == 3) {
            System.out.println("terça");
        } else if (diaSemana == 4) {
            System.out.println("quarta");

        } else if (diaSemana == 5) {
            System.out.println("quinta");
        } else if (diaSemana == 6) {
            System.out.println("sexta");

        } else if (diaSemana == 7) {
            System.out.println("sabado");
        } else {
            System.out.println("Não é valido ");
        }*/


        // Com Switch :

        switch (diaSemana) {
            case 1:
                System.out.println("domingo");
                break;
            case 2:
                System.out.println("segunda");
                break;
            case 3:
                System.out.println("terça");
                break;
            case 4:
                System.out.println("quarta");
                break;
            case 5:
                System.out.println("quinta");
                break;
            case 6:
                System.out.println("sexta");
                break;
            case 7:
                System.out.println("sabado");
                break;
            default:
                System.out.println("Não é um dia da semana válido");


        }
    }
}

