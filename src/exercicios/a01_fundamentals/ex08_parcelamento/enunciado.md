# Exercício 08: Sistema de Análise de Parcelamento

## Enunciado

Desenvolva um programa que compare o pagamento à vista com uma compra parcelada utilizando juros compostos.

O programa deve receber:
- Valor original do produto.
- Percentual de desconto à vista (ex: 10 para 10%).
- Taxa mensal de juros do parcelamento (ex: 2.5 para 2,5%).
- Quantidade de parcelas.

O programa deve calcular e apresentar:
1. O preço com desconto à vista.
2. O valor final da compra parcelada, aplicando juros compostos ao valor original.
3. O valor de cada parcela.
4. A diferença entre o pagamento parcelado e o pagamento à vista.
5. O percentual adicional pago no parcelamento em relação ao preço à vista.

Considerações:
- Parcelas iguais e sem amortização mensal do saldo devedor.
- O montante calculado com juros compostos será dividido igualmente pelo número de parcelas.

Fórmulas:
- Preço à vista = Valor original × (1 - desconto/100)
- Montante parcelado = Valor original × (1 + taxa/100)^parcelas
- Valor da parcela = Montante parcelado / parcelas
- Diferença = Montante parcelado - Preço à vista
- Percentual adicional = (Diferença / Preço à vista) × 100

## Exemplo

**Entrada:**
- Valor original: 1000.00
- Desconto à vista: 10
- Taxa mensal: 2.5
- Parcelas: 4

**Saída:**
- Preço à vista: R$ 900.00
- Montante parcelado: R$ 1103.81
- Valor da parcela: R$ 275.95
- Diferença: R$ 203.81
- Percentual adicional: 22.65%

## Conceitos

- Tipos primitivos
- Math.pow()
- Porcentagens
- Divisão real
- Operadores aritméticos
- Entrada/saída de dados
- Saída formatada