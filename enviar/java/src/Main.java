import estruturas.Catalogo;
import estruturas.Fila;
import estruturas.Lista;
import estruturas.Pilha;
import java.util.Scanner;
import modelos.Categoria;
import modelos.Produto;
import util.Recursao;

public class Main {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Catalogo catalogo = new Catalogo();
        Pilha historico = new Pilha(10);
        Lista favoritos = new Lista();
        Fila filaPreparo = new Fila();
        int opcao;

        do {
            exibirMenu();
            opcao = lerNumero(leitor, "Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    catalogo.listar();
                    break;
                case 2:
                    buscar(leitor, catalogo, historico);
                    break;
                case 3:
                    catalogo.ordenarPorNome();
                    System.out.println("Produtos ordenados por nome.");
                    break;
                case 4:
                    verUltimaBusca(historico);
                    break;
                case 5:
                    desfazerUltimaBusca(historico);
                    break;
                case 6:
                    adicionarFavorito(leitor, catalogo, favoritos);
                    break;
                case 7:
                    removerFavorito(leitor, favoritos);
                    break;
                case 8:
                    buscarFavoritos(leitor, favoritos);
                    break;
                case 9:
                    favoritos.listar();
                    break;
                case 10:
                    enviarParaFila(leitor, catalogo, filaPreparo);
                    break;
                case 11:
                    prepararProximo(filaPreparo);
                    break;
                case 12:
                    verProximoDaFila(filaPreparo);
                    break;
                case 13:
                    filaPreparo.listar();
                    break;
                case 14:
                    buscarRecursivo(leitor, catalogo);
                    break;
                case 15:
                    contarPorCategoria(leitor, catalogo);
                    break;
                case 0:
                    System.out.println("Encerrando o programa. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente de novo.");
            }
        } while (opcao != 0);

        leitor.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("===== CATÁLOGO DE AÇAÍ =====");
        System.out.println("1 - Listar produtos");
        System.out.println("2 - Buscar produto por nome");
        System.out.println("3 - Ordenar produtos por nome (Bubble Sort)");
        System.out.println("4 - Ver a última busca");
        System.out.println("5 - Desfazer a última busca");
        System.out.println("6 - Adicionar produto aos favoritos");
        System.out.println("7 - Remover produto dos favoritos");
        System.out.println("8 - Buscar nos favoritos");
        System.out.println("9 - Listar favoritos");
        System.out.println("10 - Enviar produto para a fila de preparo");
        System.out.println("11 - Preparar o próximo da fila");
        System.out.println("12 - Ver o próximo da fila");
        System.out.println("13 - Listar a fila");
        System.out.println("14 - Buscar produto por nome (recursivo)");
        System.out.println("15 - Contar produtos por categoria (recursivo)");
        System.out.println("0 - Sair");
    }

    // Mostra a mensagem, lê o que o usuário digitou e transforma em número.
    // Se não for um número, devolve -1.
    private static int lerNumero(Scanner leitor, String mensagem) {
        System.out.print(mensagem);
        String texto = leitor.nextLine();
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Mostra o catálogo numerado, lê o número e devolve o produto escolhido.
    // Se o número for inválido, devolve null.
    private static Produto escolherProduto(Scanner leitor, Catalogo catalogo) {
        System.out.println("Produtos do catálogo:");
        for (int i = 0; i < catalogo.getQuantidade(); i++) {
            System.out.println((i + 1) + " - " + catalogo.getProduto(i).getNome());
        }

        int numero = lerNumero(leitor, "Digite o número do produto: ");
        if (numero < 1 || numero > catalogo.getQuantidade()) {
            return null;
        }
        return catalogo.getProduto(numero - 1);
    }

    private static void buscar(Scanner leitor, Catalogo catalogo, Pilha historico) {
        System.out.print("Digite o nome (ou um pedaço) do produto: ");
        String termo = leitor.nextLine().trim();

        if (termo.isEmpty()) {
            System.out.println("Você não digitou nada. Busca cancelada.");
            return;
        }

        catalogo.buscarPorNome(termo);

        if (!historico.empilhar(termo)) {
            System.out.println("Histórico cheio, esta busca não foi guardada.");
        }
    }

    private static void verUltimaBusca(Pilha historico) {
        String ultima = historico.consultarTopo();
        if (ultima == null) {
            System.out.println("Nenhuma busca no histórico.");
        } else {
            System.out.println("Última busca: " + ultima);
        }
    }

    private static void desfazerUltimaBusca(Pilha historico) {
        String removida = historico.desempilhar();
        if (removida == null) {
            System.out.println("Nenhuma busca para desfazer.");
        } else {
            System.out.println("Busca removida do histórico: " + removida);
        }
    }

    private static void adicionarFavorito(Scanner leitor, Catalogo catalogo, Lista favoritos) {
        Produto escolhido = escolherProduto(leitor, catalogo);
        if (escolhido == null) {
            System.out.println("Número inválido. Nada foi adicionado.");
            return;
        }

        if (favoritos.inserirNoFinal(escolhido)) {
            System.out.println("Adicionado aos favoritos: " + escolhido.getNome());
        } else {
            System.out.println("Esse produto já está nos favoritos.");
        }
    }

    private static void removerFavorito(Scanner leitor, Lista favoritos) {
        if (favoritos.estaVazia()) {
            System.out.println("Nenhum favorito para remover.");
            return;
        }

        System.out.println("Favoritos atuais:");
        favoritos.listar();

        int posicao = lerNumero(leitor, "Digite o número do favorito a remover: ");
        Produto removido = favoritos.removerPorPosicao(posicao);
        if (removido == null) {
            System.out.println("Número inválido. Nada foi removido.");
        } else {
            System.out.println("Removido dos favoritos: " + removido.getNome());
        }
    }

    private static void buscarFavoritos(Scanner leitor, Lista favoritos) {
        System.out.print("Digite o nome (ou um pedaço) do favorito: ");
        String termo = leitor.nextLine().trim();

        if (termo.isEmpty()) {
            System.out.println("Você não digitou nada. Busca cancelada.");
            return;
        }

        if (favoritos.buscarPorNome(termo) == 0) {
            System.out.println("Nenhum favorito encontrado.");
        }
    }

    private static void enviarParaFila(Scanner leitor, Catalogo catalogo, Fila filaPreparo) {
        Produto escolhido = escolherProduto(leitor, catalogo);
        if (escolhido == null) {
            System.out.println("Número inválido. Nada foi enviado para a fila.");
            return;
        }

        filaPreparo.enfileirar(escolhido);
        System.out.println("Entrou na fila de preparo (posição " + filaPreparo.getQuantidade()
                + "): " + escolhido.getNome());
    }

    private static void prepararProximo(Fila filaPreparo) {
        Produto preparado = filaPreparo.desenfileirar();
        if (preparado == null) {
            System.out.println("A fila de preparo está vazia. Nada para preparar.");
        } else {
            System.out.println("Preparando agora: " + preparado.getNome());
        }
    }

    private static void verProximoDaFila(Fila filaPreparo) {
        Produto proximo = filaPreparo.consultarFrente();
        if (proximo == null) {
            System.out.println("A fila de preparo está vazia.");
        } else {
            System.out.println("Próximo da fila: " + proximo.getNome());
        }
    }

    private static void buscarRecursivo(Scanner leitor, Catalogo catalogo) {
        System.out.print("Digite o nome (ou um pedaço) do produto: ");
        String termo = leitor.nextLine().trim();

        if (termo.isEmpty()) {
            System.out.println("Você não digitou nada. Busca cancelada.");
            return;
        }

        int encontrados = Recursao.buscarPorNome(catalogo, termo, 0);
        if (encontrados == 0) {
            System.out.println("Nenhum produto encontrado.");
        } else {
            System.out.println("Encontrados: " + encontrados);
        }
    }

    private static void contarPorCategoria(Scanner leitor, Catalogo catalogo) {
        Categoria[] categorias = Categoria.values();
        System.out.println("Categorias:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + " - " + categorias[i]);
        }

        int numero = lerNumero(leitor, "Digite o número da categoria: ");
        if (numero < 1 || numero > categorias.length) {
            System.out.println("Número inválido.");
            return;
        }

        Categoria escolhida = categorias[numero - 1];
        int total = Recursao.contarPorCategoria(catalogo, escolhida, 0);
        System.out.println("Produtos da categoria " + escolhida + ": " + total);
    }
}