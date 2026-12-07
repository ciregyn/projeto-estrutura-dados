package util;

import estruturas.Catalogo;
import modelos.Categoria;
import modelos.Produto;

public class Recursao {

    // BUSCA RECURSIVA por nome.
    // Olha o produto da posição "indice" e depois chama a si mesma para a posição seguinte.
    // Mostra cada produto encontrado e devolve QUANTOS foram encontrados daquela posição até o fim.
    public static int buscarPorNome(Catalogo catalogo, String termo, int indice) {
        // CASO BASE: passou do último produto, então não há mais o que olhar
        if (indice >= catalogo.getQuantidade()) {
            return 0;
        }

        // Passo atual: olha o produto desta posição
        Produto atual = catalogo.getProduto(indice);
        int encontradoAqui = 0;
        if (atual.getNome().toLowerCase().contains(termo.toLowerCase())) {
            System.out.println((indice + 1) + ". " + atual.getNome()
                    + " (" + atual.getCategoria() + ")");
            encontradoAqui = 1;
        }

        // PASSO RECURSIVO: o método chama a si mesmo para a próxima posição
        return encontradoAqui + buscarPorNome(catalogo, termo, indice + 1);
    }

    // CONTAGEM RECURSIVA por categoria.
    // Devolve quantos produtos da categoria existem da posição "indice" até o fim.
    public static int contarPorCategoria(Catalogo catalogo, Categoria categoria, int indice) {
        // CASO BASE: passou do último produto
        if (indice >= catalogo.getQuantidade()) {
            return 0;
        }

        // Passo atual: este produto é da categoria procurada?
        int daqui = 0;
        if (catalogo.getProduto(indice).getCategoria() == categoria) {
            daqui = 1;
        }

        // PASSO RECURSIVO: soma com a contagem do resto do catálogo
        return daqui + contarPorCategoria(catalogo, categoria, indice + 1);
    }
}