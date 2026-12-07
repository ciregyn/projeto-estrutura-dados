#include <stdio.h>
#include "ponteiros.h"
#include "alocacao_dinamica.h"
#include "unioes.h"

/* Joga fora o que sobrou digitado na linha, para o menu nao travar */
static void limparEntrada(void) {
    int c;
    while ((c = getchar()) != '\n' && c != EOF) {
    }
}

int main(void) {
    int opcao = -1;

    do {
        printf("\n===== CATALOGO DE ACAI (PARTE EM C) =====\n");
        printf("1 - Ponteiros\n");
        printf("2 - Alocacao dinamica (lista encadeada e realloc)\n");
        printf("3 - Unioes (union)\n");
        printf("0 - Sair\n");
        printf("Escolha uma opcao: ");

        int lido = scanf("%d", &opcao);
        if (lido == EOF) {
            break;
        }
        if (lido != 1) {
            limparEntrada();
            opcao = -1;
        }

        switch (opcao) {
            case 1:
                demonstrarPonteiros();
                break;
            case 2:
                demonstrarAlocacaoDinamica();
                break;
            case 3:
                demonstrarUnioes();
                break;
            case 0:
                printf("Encerrando o programa. Ate logo!\n");
                break;
            default:
                printf("Opcao invalida. Tente de novo.\n");
        }
    } while (opcao != 0);

    return 0;
}