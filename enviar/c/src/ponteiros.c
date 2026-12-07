#include <stdio.h>
#include <string.h>
#include "ponteiros.h"

#define NUM_TAMANHOS 3

/* Ficha de produto */
typedef struct {
    char nome[50];
    float precos[NUM_TAMANHOS];   /* 200ml, 300ml, 500ml */
} Produto;

/* Recebe o ENDERECO de um preco e altera o valor la dentro */
static void aplicarDesconto(float *preco, float percentual) {
    *preco = *preco - (*preco * percentual / 100.0f);
}

/* Troca dois valores usando seus enderecos */
static void trocar(float *a, float *b) {
    float temporario = *a;
    *a = *b;
    *b = temporario;
}

void demonstrarPonteiros(void) {
    int i;
    int tamanhos[NUM_TAMANHOS] = {200, 300, 500};

    
    printf("\n=== PARTE 1: ponteiro para uma variavel ===\n");
    float preco = 25.90f;
    float *p = &preco;

    printf("Valor de preco: %.2f\n", preco);
    printf("Endereco de preco (&preco): %p\n", (void *)&preco);
    printf("Endereco guardado em p: %p\n", (void *)p);
    printf("Valor visto por p (*p): %.2f\n", *p);

    *p = 27.50f;
    printf("Depois de *p = 27.50, preco vale: %.2f\n", preco);

    /* ---------- PARTE 2: ponteiro em funcao ---------- */
    printf("\n=== PARTE 2: ponteiro em funcao ===\n");
    printf("Preco antes do desconto: %.2f\n", preco);
    aplicarDesconto(&preco, 10.0f);
    printf("Preco depois de 10%% de desconto: %.2f\n", preco);

    /* ---------- PARTE 3: ponteiro para estrutura ---------- */
    printf("\n=== PARTE 3: ponteiro para estrutura (struct) ===\n");
    Produto combo;
    strcpy(combo.nome, "Combo Trufado");
    combo.precos[0] = 25.90f;
    combo.precos[1] = 30.89f;
    combo.precos[2] = 35.89f;

    Produto *pp = &combo;
    printf("Nome lido por ponteiro: %s\n", pp->nome);
    printf("Preco 200ml antes: %.2f\n", pp->precos[0]);
    aplicarDesconto(&pp->precos[0], 10.0f);
    printf("Preco 200ml depois do desconto de 10%%: %.2f\n", pp->precos[0]);

    /* ---------- PARTE 4: ponteiro percorrendo o array ---------- */
    printf("\n=== PARTE 4: ponteiro percorrendo o array de precos ===\n");
    float *ptr = combo.precos;
    for (i = 0; i < NUM_TAMANHOS; i++) {
        printf("  %dml: R$ %.2f\n", tamanhos[i], *(ptr + i));
    }

    /* ---------- PARTE 5: troca de valores ---------- */
    printf("\n=== PARTE 5: troca de dois valores ===\n");
    float a = 25.90f;
    float b = 35.89f;
    printf("Antes: a = %.2f e b = %.2f\n", a, b);
    trocar(&a, &b);
    printf("Depois: a = %.2f e b = %.2f\n", a, b);
}