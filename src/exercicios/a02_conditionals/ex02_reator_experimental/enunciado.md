# Exercício 02: Segurança de um Reator Experimental

## Enunciado

Desenvolva um sistema simplificado de monitoramento de um reator experimental fictício.

O programa deve receber:

- Temperatura interna em graus Celsius.
- Pressão interna em atmosferas.
- Nível de líquido refrigerante em porcentagem.
- Estado do sistema de refrigeração (true ou false).

O reator possui os seguintes parâmetros simulados:

- Temperatura aceitável: entre 300 e 500 °C, inclusive.
- Pressão aceitável: entre 1 e 5 atm, inclusive.
- Nível mínimo de refrigerante: 60%.
- Sistema de refrigeração obrigatoriamente ativo.

O programa deve determinar e apresentar:

1. Se a temperatura está adequada ou inadequada.
2. Se a pressão está adequada ou inadequada.
3. Se o sistema de refrigeração está operacional, considerando o nível de refrigerante e seu estado.
4. Se o alerta de emergência deve ser ativado, caso a temperatura seja superior a 600 °C ou a pressão seja superior a 7 atm.
5. Se o reator está autorizado a operar. A autorização exige que todos os parâmetros estejam adequados e que não exista alerta de emergência.

Requisitos:

- Utilize os operadores lógicos AND (&&), OR (||) e NOT (!).
- Utilize operadores ternários para apresentar os resultados.
- Utilize variáveis booleanas para armazenar as condições.
- Não utilize if/else.
- Considere entradas válidas.
- Os parâmetros são fictícios e exclusivamente educacionais.

## Exemplo

**Entrada:**
- Temperatura: 450 °C
- Pressão: 8 atm
- Nível de refrigerante: 75%
- Refrigeração ativa: true

**Saída:**
- Temperatura: Adequada
- Pressão: Inadequada
- Refrigeração: Operacional
- Alerta de emergência: Ativado
- Operação do reator: Não autorizada

## Conceitos

- Operadores ternários
- Operadores lógicos
- Operadores relacionais
- Expressões booleanas
- Álgebra booleana
- Monitoramento de sistemas
- Entrada/saída de dados