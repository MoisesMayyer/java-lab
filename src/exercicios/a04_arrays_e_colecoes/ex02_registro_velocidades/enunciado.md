# Exercício 02: Registro de Velocidades

## Enunciado

Um experimento registra a velocidade de um objeto em três instantes. Desenvolva um programa que leia essas três velocidades, em metros por segundo, e armazene os valores em uma lista.

Depois da leitura, percorra a lista para apresentar as velocidades na ordem em que foram registradas e calcular a média aritmética das três medições.

Considere que as entradas serão números maiores ou iguais a zero. Não é necessário validar as entradas. A média solicitada é a média aritmética das medições, sem calcular deslocamento ou tempo de percurso.

## Exemplo

**Entrada:** velocidades `2`, `4` e `6 m/s`.

**Saída:**

- Velocidades registradas: `2.00`, `4.00` e `6.00 m/s`.
- Média das medições: `4.00 m/s`.

## Requisitos

- Utilize `ArrayList<Double>` para armazenar as velocidades.
- Utilize um laço para ler e adicionar os três valores.
- Depois, utilize outro laço para percorrer a lista, apresentar as velocidades e acumular a soma.
- Calcule a média utilizando a quantidade de elementos da lista.
- Apresente os resultados com duas casas decimais.

## Conceitos

- Declaração de listas com `ArrayList`.
- Adição de elementos e tamanho da lista.
- Percurso de listas com repetição.
- Acumuladores e média aritmética de medições físicas.
