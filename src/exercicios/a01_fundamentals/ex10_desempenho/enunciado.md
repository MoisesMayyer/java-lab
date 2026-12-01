# Exercício 10: Sistema de Análise de Desempenho

## Enunciado

Desenvolver um sistema para comparar a produtividade de três máquinas industriais.

Para cada máquina, o programa deve receber:
- Quantidade de peças produzidas.
- Tempo de funcionamento em minutos.
- Quantidade de peças defeituosas.

O programa deve calcular e apresentar:
1. A produtividade individual em peças por hora (peças válidas / horas).
2. O percentual de defeitos de cada máquina.
3. A maior e a menor produtividade entre as três máquinas.
4. A produtividade média das três máquinas.
5. A produção total de peças válidas (soma das três máquinas).
6. A diferença percentual entre a maior e a menor produtividade, utilizando a menor como referência.

Fórmulas:
- Peças válidas = Peças produzidas - Peças defeituosas
- Produtividade (peças/hora) = Peças válidas / (Tempo em minutos / 60)
- Percentual de defeitos = (Peças defeituosas / Peças produzidas) × 100
- Produtividade média = (Prod1 + Prod2 + Prod3) / 3
- Diferença percentual = ((Maior - Menor) / Menor) × 100

## Exemplo

**Entrada:**
- Máquina 1: 480 peças, 480 min, 20 defeitos
- Máquina 2: 600 peças, 600 min, 30 defeitos
- Máquina 3: 360 peças, 360 min, 10 defeitos

**Saída:**
- Produtividade Máquina 1: 57.50 peças/hora
- Produtividade Máquina 2: 57.00 peças/hora
- Produtividade Máquina 3: 58.33 peças/hora
- % Defeitos M1: 4.17%
- % Defeitos M2: 5.00%
- % Defeitos M3: 2.78%
- Maior produtividade: 58.33 (Máquina 3)
- Menor produtividade: 57.00 (Máquina 2)
- Produtividade média: 57.61 peças/hora
- Total peças válidas: 1380
- Diferença percentual (maior vs menor): 2.34%

## Conceitos

- Tipos primitivos
- Math.max()
- Math.min()
- Porcentagens
- Conversão de unidades (minutos → horas)
- Operadores aritméticos
- Entrada/saída de dados
- Saída formatada
