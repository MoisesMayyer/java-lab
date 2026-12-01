# Exercício 05: Simulador de Investimento

## Enunciado

Desenvolva um simulador de investimentos com juros compostos.

O programa deve receber:
- Capital inicial.
- Taxa mensal de juros (em percentual, ex: 1.5 para 1,5%).
- Quantidade de meses.

O programa deve calcular e apresentar:
1. O montante final.
2. O lucro obtido.
3. O rendimento percentual acumulado.
4. Todos os valores monetários arredondados para duas casas decimais.

Fórmula: **M = C × (1 + i)^t**
- M = montante final
- C = capital inicial
- i = taxa de juros (decimal, ex: 0.015 para 1,5%)
- t = tempo em meses

## Exemplo

**Entrada:**
- Capital inicial: 1000.00
- Taxa mensal: 1.5
- Meses: 12

**Saída:**
- Montante final: R$ 1195.62
- Lucro: R$ 195.62
- Rendimento acumulado: 19.56%

## Conceitos

- Tipos primitivos
- Math.pow()
- Math.round()
- Porcentagens
- Operações aritméticas
- Entrada/saída de dados
- Saída formatada