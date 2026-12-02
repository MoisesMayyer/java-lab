# Exercício 04: Decodificador de Segurança

## Enunciado

Um sistema de segurança utiliza códigos numéricos de quatro dígitos.

Para que um código seja considerado válido, ele precisa atender às seguintes regras:

- A soma dos dois primeiros dígitos deve ser igual à soma dos dois últimos.
- O primeiro e o último dígito devem ser diferentes.
- O código não pode possuir dígitos consecutivos iguais, considerando suas posições no código.

Desenvolva um programa que receba um número inteiro entre 1000 e 9999 e determine se o código é válido.

O número deverá ser manipulado numericamente, sem conversão para String.

## Exemplos

**Entrada:** `4738`

**Saída:** Código válido.

**Entrada:** `1221`

**Saída:** Código inválido.

## Conceitos

- Decomposição numérica
- Operadores lógicos
- Validação de regras
