# 🍧 Catálogo de Produtos — Açaiteria

**Projeto Integrador de Estrutura de Dados I** (Java + C)

| | |
|---|---|
| **Aluno** | Eric Gonçalves Andrade |
| **Tema** | Catálogo de produtos (cardápio de uma açaiteria) |

---

## 📖 Descrição

Um catálogo com 6 produtos de açaí, cada um com nome, descrição e preços para três tamanhos (200ml, 300ml e 500ml). Em volta dele foram construídas as estruturas de dados da disciplina:

- o **catálogo** (Array) pode ser listado, buscado e ordenado por nome;
- o **histórico de buscas** (Pilha) guarda as últimas buscas e permite desfazer;
- os **favoritos** (Lista encadeada) guardam produtos escolhidos pelo cliente;
- a **fila de preparo** (Fila encadeada) guarda os pedidos na ordem de chegada;
- duas **buscas/contagens recursivas** percorrem o catálogo.

A parte em **Java** é um programa de menu no console. A parte em **C** é um segundo programa, também com menu, que demonstra os recursos que o Java não possui: ponteiros, alocação dinâmica e uniões.

---

## ✅ Itens da ementa e linguagem utilizada

| Item da ementa | Linguagem | Onde está | Entrega |
|---|---|---|---|
| Array (criação, percurso, busca, ordenação) | Java | `java/src/estruturas/Catalogo.java` | N1 |
| Enum | Java | `java/src/modelos/Tamanho.java`, `Categoria.java` | N1 |
| Pilha | Java | `java/src/estruturas/Pilha.java` | N1 |
| Tipos de dados estruturados | Java | `java/src/modelos/Produto.java` (com os enums `Tamanho` e `Categoria`) | N1/N2 |
| Lista | Java | `java/src/estruturas/Lista.java` | N2 |
| Fila | Java | `java/src/estruturas/Fila.java` | N2 |
| Recursividade | Java | `java/src/util/Recursao.java` | N2 |
| Métodos de programação modular | Java | `Main.java` e todas as classes (cada método com uma tarefa só) | N1/N2 |
| Ponteiros | C | `c/src/ponteiros.c` | N2 |
| Alocação dinâmica de memória (`malloc`, `realloc`, `free`) | C | `c/src/alocacao_dinamica.c` | N2 |
| Uniões (`union`) | C | `c/src/unioes.c` | N2 |

---

## 📁 Estrutura do projeto

```
projeto-estrutura-dados/
├── java/
│   └── src/
│       ├── Main.java                 menu principal (integra tudo)
│       ├── modelos/
│       │   ├── Produto.java
│       │   ├── Tamanho.java          enum
│       │   └── Categoria.java        enum
│       ├── estruturas/
│       │   ├── Catalogo.java         array + busca + Bubble Sort
│       │   ├── Pilha.java
│       │   ├── Lista.java
│       │   └── Fila.java
│       └── util/
│           └── Recursao.java
├── c/
│   └── src/
│       ├── main.c                    menu do programa em C
│       ├── ponteiros.c / .h
│       ├── alocacao_dinamica.c / .h
│       └── unioes.c / .h
└── README.md
```

---

## ▶️ Como compilar e executar

### Java

Pré-requisito: JDK instalado (`javac -version` deve funcionar).

Abra o terminal na pasta **`java`** e rode:

```
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

O primeiro comando compila (e cria a pasta `out`); o segundo executa o programa.

**Menu do programa Java**

| Opção | O que faz | Estrutura |
|---|---|---|
| 1 | Listar produtos | Array |
| 2 | Buscar produto por nome (guarda a busca no histórico) | Array + Pilha |
| 3 | Ordenar produtos por nome | Array (Bubble Sort) |
| 4 | Ver a última busca | Pilha (topo) |
| 5 | Desfazer a última busca | Pilha (desempilhar) |
| 6 | Adicionar produto aos favoritos | Lista |
| 7 | Remover produto dos favoritos | Lista |
| 8 | Buscar nos favoritos | Lista |
| 9 | Listar favoritos | Lista |
| 10 | Enviar produto para a fila de preparo | Fila (enfileirar) |
| 11 | Preparar o próximo da fila | Fila (desenfileirar) |
| 12 | Ver o próximo da fila | Fila (frente) |
| 13 | Listar a fila | Fila |
| 14 | Buscar produto por nome (recursivo) | Recursividade |
| 15 | Contar produtos por categoria (recursivo) | Recursividade |
| 0 | Sair | — |

### C

Pré-requisito: compilador `gcc` instalado (`gcc --version` deve funcionar). No Windows foi usado o MSYS2/MinGW-w64.

Abra o terminal na pasta **`c`** e rode:

```
gcc -Wall -o catalogo src/main.c src/ponteiros.c src/alocacao_dinamica.c src/unioes.c
```

Execute:

- Windows: `.\catalogo.exe`
- Linux/macOS: `./catalogo`

**Menu do programa C**

| Opção | O que faz |
|---|---|
| 1 | Ponteiros |
| 2 | Alocação dinâmica (lista encadeada e `realloc`) |
| 3 | Uniões (`union`) |
| 0 | Sair |

> Os textos do programa em C estão sem acentos de propósito, para aparecerem corretamente no terminal do Windows.

---

## 🔎 Como cada conceito foi aplicado

### Recursividade (Java — `Recursao.java`)

Dois métodos percorrem o catálogo chamando a si mesmos, sempre com o índice do produto seguinte:

- `buscarPorNome(catalogo, termo, indice)`: se o nome do produto da posição `indice` contém o termo digitado, mostra o produto; depois chama a si mesmo para `indice + 1` e soma os resultados.
- `contarPorCategoria(catalogo, categoria, indice)`: conta 1 se o produto é da categoria pedida, 0 se não é, e soma com a contagem do restante.

Nos dois, o **caso base** é `indice >= catalogo.getQuantidade()` (passou do último produto), que devolve 0 e encerra as chamadas. O **passo recursivo** trata um produto e delega o resto. São as opções 14 e 15 do menu Java.

### Ponteiros (C — `ponteiros.c`)

Cinco demonstrações em sequência:

1. ponteiro para uma variável, lendo e alterando o valor com `&` e `*`;
2. passagem de ponteiro a uma função (`aplicarDesconto`), que altera a variável original;
3. ponteiro para `struct` (`Produto`), acessando os campos com `->`;
4. percurso de um array com aritmética de ponteiros;
5. troca de dois valores por ponteiros (`trocar`).

### Alocação dinâmica de memória (C — `alocacao_dinamica.c`)

- **Parte A — lista encadeada com `malloc`/`free`:** cada produto vira um nó criado com `malloc` (`criarNo`). Há inserção no final, busca por nome, remoção por nome e listagem. Ao final, `liberarLista` percorre a lista e dá `free` em cada nó, sem deixar memória perdida.
- **Parte B — array que cresce com `realloc`:** começa com 4 posições e dobra de tamanho (4 → 8 → 16 → 32) conforme os preços são inseridos. No fim, a memória é liberada com `free`.

### Uniões (C — `unioes.c`)

`union ValorAtributo` guarda **um** valor por vez entre `texto`, `preco` (float) e `ml` (int). Um `enum TipoAtributo` funciona como etiqueta que indica qual campo está em uso, dentro de `struct Atributo`. O programa mostra o `sizeof` da união (60 bytes, o tamanho do maior campo) comparado ao da soma dos campos (68 bytes) e demonstra que gravar um novo valor sobrescreve o anterior.

### Estruturas próprias em Java

- **Pilha** (LIFO): array de textos com `empilhar`, `desempilhar` e `consultarTopo`; usada como histórico de buscas, com capacidade de 10.
- **Lista** (encadeada): nós ligados um ao outro; inserção no final (sem repetidos), remoção por posição, busca por nome e listagem; usada nos favoritos.
- **Fila** (FIFO, encadeada com início e fim): `enfileirar`, `desenfileirar`, `consultarFrente` e `listar`; usada como fila de preparo, onde o primeiro a entrar é o primeiro a ser preparado.

### Programação modular e tipos estruturados

O código é dividido em pacotes (`modelos`, `estruturas`, `util`). Cada método tem uma responsabilidade (por exemplo, `Main` separa leitura de número, escolha de produto e cada ação do menu em métodos próprios). `Produto` é o tipo estruturado do domínio, apoiado pelos enums `Tamanho` e `Categoria`. No C, cada tema fica em um par `.c`/`.h`.

---

## 🧪 Testes no console

Cada estrutura pode ser testada pelo menu:

| Estrutura | Teste |
|---|---|
| Array | opção 1 (listar), opção 2 (buscar), opção 3 (ordenar) |
| Pilha | opção 2 (guarda busca), opção 4 (ver topo), opção 5 (desfazer) |
| Lista | opções 6, 7, 8 e 9 |
| Fila | opções 10, 11, 12 e 13 (a ordem de saída é a de entrada) |
| Recursividade | opções 14 e 15 |
| Ponteiros, alocação dinâmica, uniões | opções 1, 2 e 3 do programa em C |

---

## 📌 Observações


- Entrega N1: Array, Enum e Pilha em Java. Entrega N2: Lista, Fila, recursividade e modularização em Java; ponteiros, alocação dinâmica e uniões em C; integração com a N1.