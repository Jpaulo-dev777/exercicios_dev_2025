package com.loiane.estruturas_de_dados.teste;

import com.loiane.estruturas_de_dados.Vetor;

public class Aula03 {
    public static void main(String[] args) {
        Vetor vetor = new Vetor(2);

        /*try {
            vetor.adiciona("1");
            vetor.adiciona("2");
            vetor.adiciona("3");
        }catch (Exception e){
            e.printStackTrace();
        }*/

        //aqui to usando o metodo 3 boolean, por isso cometei try catch;
        vetor.adiciona("1");
        vetor.adiciona("2");
        vetor.adiciona("3");

    }
}
