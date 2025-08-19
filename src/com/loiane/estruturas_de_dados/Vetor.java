package com.loiane.estruturas_de_dados;

public class Vetor {
    private String[] elementos;
    private int tamanho;

    // vou criar um construtor
    public Vetor(int capacidade) {
        this.elementos = new String[capacidade];
        this.tamanho = 0;

      /*metodo 1-  para adicionar um elemento no vetor -
     esse algoritmo não é eficiente, pois tem que passar por todos
    elementos até encontrar um nulo.
    Para termos um algoritmo massa! seria guardar a última posição do vetor*/

    /*public void adiciona(String elemento){
        for (int i=0; i<this.elementos.length; i++){
            if(this.elementos[i] == null){
                this.elementos[i] = elemento;
                break;
            }
        }
    }*/
        //Metodo 2-  melhorado para adicionar
   /* public void adiciona(String elemento) throws Exception {
        if (this.tamanho < this.elementos.length) {
            this.elementos[this.tamanho] = elemento;
            this.tamanho++;

        } else {
            throw new Exception("vetor já está cheio, não é possivel adicionar mais elementos");
        }
    }*/
    }
// outra forma massa!, metodo 3- seria com boolean , e não precisaria da exception;

    public boolean adiciona(String elemento) {
        if (tamanho < elementos.length) {
            elementos[tamanho] = elemento;
            tamanho++;
            return true;

        }
        return false;

    }
}
