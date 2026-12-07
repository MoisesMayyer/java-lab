# Exercício 06: Sequência de Fibonacci

## Enunciado

A sequência de Fibonacci começa com `0` e `1`. Cada termo seguinte é a soma dos dois anteriores: `0, 1, 1, 2, 3, 5, 8, 13...`.

Desenvolva um programa que solicite quantos termos o usuário deseja visualizar e apresente a sequência correspondente. Aceite quantidades inteiras entre `2` e `30`, inclusive. Enquanto o valor estiver fora desse intervalo, peça novamente.

Ao final de cada sequência, apresente a soma dos termos exibidos e pergunte se o usuário deseja gerar outra sequência. Aceite apenas `s` ou `n`; caso a resposta seja inválida, repita a pergunta. A opção `s` inicia uma nova sequência e a opção `n` encerra o programa.

Considere que as entradas numéricas serão números inteiros. Não é necessário tratar entradas de texto nesses campos.

## Exemplo

**Entrada:** quantidade de termos `7`; gerar outra sequência `n`.

**Saída:**

- Sequência: `0, 1, 1, 2, 3, 5, 8`.
- Soma dos termos: `20`.
- Programa encerrado.

Para a quantidade mínima de `2` termos, a sequência deve ser `0, 1` e a soma deve ser `1`.

## Requisitos

- Utilize `while` para validar a quantidade de termos.
- Utilize `for` para gerar os termos após os dois iniciais.
- Utilize `do-while` para permitir novas sequências.
- Valide a resposta sobre gerar outra sequência usando repetição.
- Calcule cada novo termo a partir dos dois anteriores.
- Utilize um acumulador para a soma e reinicie os valores a cada nova sequência.
- Não utilize arrays, coleções ou recursão.

## Conceitos

- Estruturas de repetição `while`, `for` e `do-while`.
- Contadores e acumuladores.
- Validação de entradas.
- Atualização de valores e sequência de Fibonacci.
