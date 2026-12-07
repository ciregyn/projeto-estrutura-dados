package estruturas;

import modelos.Produto;

public class Fila {

    // Uma "pessoa" da fila: guarda um produto e sabe quem é a próxima pessoa atrás dela
    private static class No {
        Produto produto;
        No proximo;

        No(Produto produto) {
            this.produto = produto;
            this.proximo = null;
        }
    }

    private No inicio;       // a FRENTE da fila (o primeiro a ser atendido)
    private No fim;          // o FINAL da fila (o último que chegou)
    private int quantidade;  // quantos estão esperando

    public Fila() {
        inicio = null;
        fim = null;
        quantidade = 0;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // ENFILEIRAR: o novo produto entra no FINAL da fila
    public void enfileirar(Produto produto) {
        No novo = new No(produto);
        if (fim == null) {
            // fila vazia: o novo é, ao mesmo tempo, a frente e o final
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;  // engata atrás do último
            fim = novo;          // agora o novo é o último
        }
        quantidade++;
    }

    // DESENFILEIRAR: tira o primeiro da fila e devolve ele (ou null se a fila está vazia)
    public Produto desenfileirar() {
        if (inicio == null) {
            return null;
        }
        Produto atendido = inicio.produto;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;  // a fila ficou vazia, então não existe mais "último"
        }
        quantidade--;
        return atendido;
    }

    // CONSULTAR A FRENTE: só olha quem é o primeiro, sem tirar da fila
    public Produto consultarFrente() {
        if (inicio == null) {
            return null;
        }
        return inicio.produto;
    }

    // PERCORRER: mostra a fila, do primeiro ao último
    public void listar() {
        if (inicio == null) {
            System.out.println("A fila de preparo está vazia.");
            return;
        }
        int posicao = 1;
        No atual = inicio;
        while (atual != null) {
            System.out.println(posicao + ". " + atual.produto.getNome()
                    + " (" + atual.produto.getCategoria() + ")");
            atual = atual.proximo;
            posicao++;
        }
    }
}