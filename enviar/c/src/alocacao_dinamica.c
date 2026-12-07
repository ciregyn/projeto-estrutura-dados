#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "alocacao_dinamica.h"

#define TAM_NOME 60
#define TOTAL_PRODUTOS 6
#define NUM_TAMANHOS 3
#define PRECO_200ML 25.90f

/* Os 6 produtos do catalogo (sem acento para o terminal do Windows) */
static const char *NOMES[TOTAL_PRODUTOS] = {
    "Creme de Avela com Morango",
    "Acai Trufado Ninho",
    "Leite Ninho com Leite Condensado e Banana",
    "Morango com Leite Ninho",
    "Pacoca com Leite Ninho",
    "Combo Trufado"
};

/* Uma "caixinha" (no) da lista encadeada: dados + endereco da proxima caixinha */
typedef struct No {
    char nome[TAM_NOME];
    float preco;
    struct No *proximo;
} No;

/* Pede memoria com malloc e monta uma caixinha. Devolve NULL se faltar memoria. */
static No *criarNo(const char *nome, float preco) {
    No *novo = (No *)malloc(sizeof(No));
    if (novo == NULL) {
        return NULL;
    }
    strncpy(novo->nome, nome, TAM_NOME - 1);
    novo->nome[TAM_NOME - 1] = '\0';
    novo->preco = preco;
    novo->proximo = NULL;
    return novo;
}

/* Insere no final. Recebe o ENDERECO do ponteiro da cabeca (No **). */
static int inserirNoFinal(No **cabeca, const char *nome, float preco) {
    No *novo = criarNo(nome, preco);
    if (novo == NULL) {
        return 0;
    }
    if (*cabeca == NULL) {
        *cabeca = novo;
        return 1;
    }
    No *atual = *cabeca;
    while (atual->proximo != NULL) {
        atual = atual->proximo;
    }
    atual->proximo = novo;
    return 1;
}

/* Procura pelo nome. Devolve o endereco da caixinha ou NULL. */
static No *buscarPorNome(No *cabeca, const char *nome) {
    No *atual = cabeca;
    while (atual != NULL) {
        if (strcmp(atual->nome, nome) == 0) {
            return atual;
        }
        atual = atual->proximo;
    }
    return NULL;
}

/* Remove pelo nome e devolve a memoria com free. Devolve 1 se removeu, 0 se nao achou. */
static int removerPorNome(No **cabeca, const char *nome) {
    No *atual = *cabeca;
    No *anterior = NULL;
    while (atual != NULL) {
        if (strcmp(atual->nome, nome) == 0) {
            if (anterior == NULL) {
                *cabeca = atual->proximo;       /* era o primeiro */
            } else {
                anterior->proximo = atual->proximo;  /* pula a caixinha removida */
            }
            free(atual);
            return 1;
        }
        anterior = atual;
        atual = atual->proximo;
    }
    return 0;
}

/* Mostra a lista na tela */
static void listar(No *cabeca) {
    int posicao = 1;
    No *atual = cabeca;
    if (atual == NULL) {
        printf("  (lista vazia)\n");
        return;
    }
    while (atual != NULL) {
        printf("  %d. %s - R$ %.2f\n", posicao, atual->nome, atual->preco);
        atual = atual->proximo;
        posicao++;
    }
}

/* Devolve TODAS as caixinhas com free */
static void liberarLista(No **cabeca) {
    No *atual = *cabeca;
    int liberados = 0;
    while (atual != NULL) {
        No *proximo = atual->proximo;   /* guarda o endereco do proximo ANTES do free */
        free(atual);
        atual = proximo;
        liberados++;
    }
    *cabeca = NULL;
    printf("  %d nos liberados com free.\n", liberados);
}

/* demonstracao da lista encadeada */
static void demonstrarLista(void) {
    No *lista = NULL;
    int i;

    printf("\n=== PARTE A: lista encadeada (malloc e free) ===\n");

    printf("\n1) Inserindo os 6 produtos no final da lista (malloc):\n");
    for (i = 0; i < TOTAL_PRODUTOS; i++) {
        if (!inserirNoFinal(&lista, NOMES[i], PRECO_200ML)) {
            printf("Falta de memoria!\n");
            liberarLista(&lista);
            return;
        }
    }
    listar(lista);

    printf("\n2) Buscando 'Combo Trufado':\n");
    No *achado = buscarPorNome(lista, "Combo Trufado");
    if (achado != NULL) {
        printf("  Encontrado: %s - R$ %.2f\n", achado->nome, achado->preco);
    } else {
        printf("  Nao encontrado.\n");
    }

    printf("\n   Buscando 'Pizza':\n");
    if (buscarPorNome(lista, "Pizza") != NULL) {
        printf("  Encontrado.\n");
    } else {
        printf("  Nao encontrado.\n");
    }

    printf("\n3) Removendo 'Morango com Leite Ninho' (do meio) com free:\n");
    if (removerPorNome(&lista, "Morango com Leite Ninho")) {
        printf("  Removido.\n");
    } else {
        printf("  Nao encontrado.\n");
    }

    printf("\n4) Removendo 'Creme de Avela com Morango' (o primeiro) com free:\n");
    if (removerPorNome(&lista, "Creme de Avela com Morango")) {
        printf("  Removido.\n");
    } else {
        printf("  Nao encontrado.\n");
    }

    printf("\n   Lista depois das remocoes:\n");
    listar(lista);

    printf("\n5) Tentando remover 'Pizza' (nao existe):\n");
    if (removerPorNome(&lista, "Pizza")) {
        printf("  Removido.\n");
    } else {
        printf("  Nao encontrado, nada foi removido.\n");
    }

    printf("\n6) Liberando toda a lista antes de sair:\n");
    liberarLista(&lista);
}

/*  demonstracao do realloc */
static void demonstrarRealloc(void) {
    const float tabela[NUM_TAMANHOS] = {25.90f, 30.89f, 35.89f};  /* 200ml, 300ml, 500ml */
    int total = TOTAL_PRODUTOS * NUM_TAMANHOS;   /* 18 precos */
    int capacidade = 4;
    int quantidade = 0;
    int i;

    printf("\n=== PARTE B: array que cresce (realloc) ===\n");
    printf("Comecando com capacidade %d (malloc).\n", capacidade);

    float *precos = (float *)malloc(capacidade * sizeof(float));
    if (precos == NULL) {
        printf("Falta de memoria!\n");
        return;
    }

    for (i = 0; i < total; i++) {
        if (quantidade == capacidade) {
            int novaCapacidade = capacidade * 2;
            float *aumentado = (float *)realloc(precos, novaCapacidade * sizeof(float));
            if (aumentado == NULL) {
                printf("Falta de memoria!\n");
                free(precos);
                return;
            }
            printf("  Array cheio (%d de %d). realloc: capacidade %d -> %d\n",
                   quantidade, capacidade, capacidade, novaCapacidade);
            precos = aumentado;
            capacidade = novaCapacidade;
        }
        precos[quantidade] = tabela[i % NUM_TAMANHOS];
        quantidade++;
    }

    printf("Precos guardados: %d (capacidade final: %d)\n", quantidade, capacidade);
    for (i = 0; i < quantidade; i++) {
        if (i % NUM_TAMANHOS == 0) {
            printf("  Produto %d:", i / NUM_TAMANHOS + 1);
        }
        printf(" %.2f", precos[i]);
        if (i % NUM_TAMANHOS == NUM_TAMANHOS - 1) {
            printf("\n");
        }
    }

    free(precos);
    precos = NULL;
    printf("Memoria do array liberada com free.\n");
}

/* Funcao publica chamada pelo main.c */
void demonstrarAlocacaoDinamica(void) {
    demonstrarLista();
    demonstrarRealloc();
}