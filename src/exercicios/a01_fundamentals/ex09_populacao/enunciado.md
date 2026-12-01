# Exercício 09: Simulador de Crescimento Populacional

## Enunciado

Projetar o crescimento populacional de uma cidade.

O programa deve receber:
- População atual.
- Taxa anual de crescimento (em percentual, ex: 2.5 para 2,5%).
- Quantidade de anos.
- Área territorial em km².

O programa deve calcular e apresentar:
1. A população futura projetada.
2. O aumento absoluto de habitantes.
3. O crescimento percentual acumulado no período.
4. A densidade demográfica futura (habitantes/km²).
5. A população projetada arredondada para o número inteiro mais próximo.

Fórmula: **Pf = Pi × (1 + r)^t**
- Pf = população futura
- Pi = população inicial
- r = taxa de crescimento (decimal, ex: 0.025 para 2,5%)
- t = tempo em anos

## Exemplo

**Entrada:**
- População atual: 50000
- Taxa anual: 2.5
- Anos: 10
- Área: 250.0 km²

**Saída:**
- População futura: 64004 habitantes
- Aumento absoluto: 14004 habitantes
- Crescimento acumulado: 28.01%
- Densidade demográfica futura: 256.02 hab/km²

## Conceitos

- Tipos primitivos
- Math.pow()
- Math.round()
- Porcentagens
- Divisão
- Operações aritméticas
- Entrada/saída de dados
- Saída formatada