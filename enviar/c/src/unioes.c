#include <stdio.h>
#include <string.h>
#include "unioes.h"

#define TAM_TEXTO 60

/* Etiqueta: diz qual campo da uniao esta valendo agora */
typedef enum {
    ATRIB_TEXTO,
    ATRIB_PRECO,
    ATRIB_TAMANHO_ML
} TipoAtributo;


typedef union {
    char texto[TAM_TEXTO];
    float preco;
    int ml;
} ValorAtributo;


typedef struct {
    TipoAtributo tipo;
    ValorAtributo valor;
} Atributo;

static void definirTexto(Atributo *a, const char *texto) {
    a->tipo = ATRIB_TEXTO;
    strncpy(a->valor.texto, texto, TAM_TEXTO - 1);
    a->valor.texto[TAM_TEXTO - 1] = '\0';
}

/* Guarda um preco e coloca a etiqueta PRECO */
static void definirPreco(Atributo *a, float preco) {
    a->tipo = ATRIB_PRECO;
    a->valor.preco = preco;
}

/* Guarda um tamanho em ml e coloca a etiqueta TAMANHO */
static void definirTamanho(Atributo *a, int ml) {
    a->tipo = ATRIB_TAMANHO_ML;
    a->valor.ml = ml;
}

/* Olha a etiqueta e mostra o campo certo da uniao */
static void mostrarAtributo(const Atributo *a) {
    switch (a->tipo) {
        case ATRIB_TEXTO:
            printf("  [texto] %s\n", a->valor.texto);
            break;
        case ATRIB_PRECO:
            printf("  [preco] R$ %.2f\n", a->valor.preco);
            break;
        case ATRIB_TAMANHO_ML:
            printf("  [tamanho] %dml\n", a->valor.ml);
            break;
    }
}

void demonstrarUnioes(void) {
    Atributo atributos[3];
    Atributo unico;
    int i;
    int tamTexto = (int)sizeof(char[TAM_TEXTO]);
    int tamPreco = (int)sizeof(float);
    int tamMl = (int)sizeof(int);

    printf("\n=== UNIOES (union): atributos do produto 'Combo Trufado' ===\n");

    /* ---------- PARTE 1: tamanho da uniao ---------- */
    printf("\n1) Quanto espaco a uniao ocupa:\n");
    printf("  texto (60 letras): %d bytes\n", tamTexto);
    printf("  preco (float): %d bytes\n", tamPreco);
    printf("  tamanho em ml (int): %d bytes\n", tamMl);
    printf("  Soma, se fossem campos separados: %d bytes\n", tamTexto + tamPreco + tamMl);
    printf("  Tamanho real da uniao: %d bytes (o do maior campo)\n", (int)sizeof(ValorAtributo));

    /* ---------- PARTE 2: tres atributos, cada um com sua etiqueta ---------- */
    printf("\n2) Tres atributos do produto, cada um com sua etiqueta:\n");
    definirTexto(&atributos[0], "Combo Trufado");
    definirPreco(&atributos[1], 25.90f);
    definirTamanho(&atributos[2], 200);
    for (i = 0; i < 3; i++) {
        mostrarAtributo(&atributos[i]);
    }

    /* ---------- PARTE 3: guardar um valor novo apaga o anterior ---------- */
    printf("\n3) Guardar um valor novo apaga o anterior:\n");
    definirTexto(&unico, "Combo Trufado");
    printf("  Guardei um texto:\n");
    mostrarAtributo(&unico);
    printf("  Primeira letra do texto: '%c'\n", unico.valor.texto[0]);

    definirPreco(&unico, 25.90f);
    printf("  Guardei um preco na MESMA uniao:\n");
    mostrarAtributo(&unico);
    printf("  Primeira letra do texto agora: '%c' (o preco escreveu por cima)\n", unico.valor.texto[0]);
    printf("  A etiqueta agora diz PRECO, entao o texto nao vale mais.\n");
}