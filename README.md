# POA-Backtracking-Alg2

## Relatorio de Analise: Backtracking em Dois Cenarios

Este documento resume o comportamento dos algoritmos implementados no projeto, com foco em custo computacional e leitura dos resultados praticos.

---

## Posicionamento de Rainhas em Tabuleiro

No problema das N-Rainhas, o objetivo e distribuir $N$ rainhas em um tabuleiro $N \times N$ sem conflitos por linha, coluna ou diagonal.

A estrategia usada segue busca recursiva com retrocesso: tenta uma coluna, avanca para a proxima linha e, ao detectar colisao, retorna para testar outra escolha. A poda evita expandir ramos invalidos logo no inicio.

Foram consideradas duas abordagens:

- busca curta: para na primeira configuracao valida;
- busca total: enumera todas as configuracoes validas.

Complexidade assintotica: $O(N!)$

### Medicoes de Execucao

| N | Tentativas (Busca Curta) | Tempo Curta (ms) | Solucoes Totais | Tentativas (Busca Total) | Tempo Total (ms) |
| --- | --- | --- | --- | --- | --- |
| **4** | 10 | 0,062 | 2 | 162 | 0,053 |
| **5** | 9 | 0,011 | 10 | 518 | 0,401 |
| **6** | 24 | 0,019 | 4 | 1.488 | 0,089 |
| **7** | 16 | 0,009 | 40 | 5.436 | 0,311 |
| **8** | 135 | 0,118 | 92 | 21.904 | 4,302 |
| **9** | 52 | 0,027 | 352 | 84.210 | 1,603 |
| **10** | 121 | 0,059 | 724 | 356.908 | 17,114 |
| **11** | 74 | 0,033 | 2.680 | 1.654.730 | 32,907 |
| **12** | 304 | 0,207 | 14.200 | 8.497.502 | 151,422 |
| **13** | 139 | 0,078 | 73.712 | 46.901.115 | 901,337 |

Observacao: o custo para encontrar a primeira resposta oscila bastante entre tamanhos proximos. Isso acontece porque o primeiro arranjo valido pode aparecer cedo ou tarde dentro da arvore de decisao.

---

## Soma Zero em Subconjuntos

Na tarefa de Subset Sum, verificamos se existe subconjunto nao vazio cuja soma seja igual a zero.

O processamento cria uma arvore binaria de decisoes: para cada numero, o algoritmo escolhe incluir ou ignorar o valor. Esse fluxo gera duas variacoes:

- modo rapido: interrompe no primeiro subconjunto valido;
- modo completo: visita todas as combinacoes possiveis.

Complexidade assintotica: $O(2^N)$

Na varredura completa, o total de nos visitados acompanha a expressao teorica $2^{N+1} - 1$.

### Casos Deterministicos

| Caso | Vetor | Primeiro Subconjunto Valido | Passos (Rapido) | Todos os Subconjuntos Validos | Passos (Completo) |
| --- | --- | --- | --- | --- | --- |
| **A** | {-7, -3, -2, 5, 8} | {-3, -2, 5} | 39 | {-3, -2, 5} | 63 |
| **B** | {1, 2, 3, 4, 5, 10} | Nao encontrado | 127 | Nao encontrado | 127 |
| **C** | {-5, 2, 3, -1, 1} | {-5, 2, 3} | 11 | {-5, 2, 3} / {-5, 2, 3, -1, 1} / {-1, 1} | 63 |

### Casos com Vetores Aleatorios

| Tamanho do Vetor | Passos (Rapido) | Tempo Rapido (ms) | Quantidade de Solucoes | Passos (Completo) | Tempo Completo (ms) | Nos Teoricos ($2^{N+1} - 1$) |
| --- | --- | --- | --- | --- | --- | --- |
| **15** | 6.980 | 0,034 | 436 | 65.535 | 8,762 | 65.535 |
| **20** | 10.240 | 1,287 | 1.118 | 2.097.151 | 85,931 | 2.097.151 |
| **25** | 14.660 | 0,112 | 29.204 | 67.108.863 | 339,210 | 67.108.863 |
| **30** | 10.412 | 0,073 | 1.502.990 | 2.147.483.647 | 13.782,406 | 2.147.483.647 |

Conclusao: para instancias pequenas e medias, o modo rapido costuma responder em tempo muito baixo quando encontra solucao cedo. Ja o modo completo cresce exponencialmente e deve ser usado quando o objetivo e mapear todas as respostas.