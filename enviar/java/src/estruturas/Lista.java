package estruturas;

import modelos.Produto;

public class Lista {

    // Um "vagão" do trem: guarda um produto e sabe quem é o próximo vagão
    private static class No {
        Produto produto;
        No proximo;

        No(Produto produto) {
            this.produto = produto;
            this.proximo = null;
        }
    }

    private No inicio;       // primeiro vagão do trem (null = trem vazio)
    private int quantidade;  // quantos vagões existem

    public Lista() {
        inicio = null;
        quantidade = 0;
    }

    public boolean estaVazia() {
        return quantidade == 0;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Confere se o produto já está na lista (compara pelo nome)
    public boolean contem(Produto produto) {
        No atual = inicio;
        while (atual != null) {
            if (atual.produto.getNome().equalsIgnoreCase(produto.getNome())) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    // INSERIR: coloca um vagão novo no final do trem.
    // Devolve false se o produto já estava na lista.
    public boolean inserirNoFinal(Produto produto) {
        if (contem(produto)) {
            return false;
        }
        No novo = new No(produto);
        if (inicio == null) {
            inicio = novo;
        } else {
            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        quantidade++;
        return true;
    }

    // REMOVER: tira o vagão de uma posição (1 = primeiro).
    // Devolve o produto removido, ou null se a posição não existe.
    public Produto removerPorPosicao(int posicao) {
        if (posicao < 1 || posicao > quantidade) {
            return null;
        }
        No removido;
        if (posicao == 1) {
            removido = inicio;
            inicio = inicio.proximo;
        } else {
            No anterior = inicio;
            for (int i = 1; i < posicao - 1; i++) {
                anterior = anterior.proximo;
            }
            removido = anterior.proximo;
            anterior.proximo = removido.proximo;
        }
        quantidade--;
        return removido.produto;
    }

    // BUSCAR: mostra os favoritos que têm o pedaço digitado no nome.
    // Devolve quantos encontrou.
    public int buscarPorNome(String termo) {
        String procurado = termo.toLowerCase();
        int encontrados = 0;
        int posicao = 1;
        No atual = inicio;
        while (atual != null) {
            if (atual.produto.getNome().toLowerCase().contains(procurado)) {
                exibir(posicao, atual.produto);
                encontrados++;
            }
            atual = atual.proximo;
            posicao++;
        }
        return encontrados;
    }

    // PERCORRER: mostra todos os favoritos, do primeiro ao último vagão
    public void listar() {
        if (inicio == null) {
            System.out.println("Nenhum favorito na lista.");
            return;
        }
        int posicao = 1;
        No atual = inicio;
        while (atual != null) {
            exibir(posicao, atual.produto);
            atual = atual.proximo;
            posicao++;
        }
    }

    // Escreve uma linha: "1. Nome do produto (Categoria)"
    private void exibir(int posicao, Produto produto) {
        System.out.println(posicao + ". " + produto.getNome() + " (" + produto.getCategoria() + ")");
    }
}