# Exercício 07: Simulação de Frenagem

## Enunciado

Um veículo começa com uma velocidade positiva e freia com uma desaceleração constante. Desenvolva um programa que solicite:

- A velocidade inicial, em metros por segundo.
- A desaceleração, em metros por segundo ao quadrado, informada como um valor positivo.
- A duração máxima da simulação, em segundos inteiros.

Todos os valores devem ser maiores que zero. Enquanto uma entrada for inválida, solicite novamente apenas esse valor.

Mostre a velocidade no instante `0` e ao final de cada segundo, usando a fórmula `velocidade = velocidade inicial − desaceleração × tempo`.

Se o resultado for negativo, considere a velocidade igual a zero. Encerre a simulação assim que a velocidade exibida chegar a zero ou quando alcançar a duração máxima, incluindo esse último instante.

Ao final, informe o tempo simulado, a velocidade final e se o veículo parou. Depois, pergunte se o usuário deseja realizar outra simulação. Aceite apenas `s` ou `n`; caso a resposta seja inválida, repita a pergunta. A opção `s` inicia uma nova simulação e a opção `n` encerra o programa.

Considere que as entradas numéricas terão os tipos solicitados. Não é necessário tratar entradas de texto nesses campos. A simulação verifica a velocidade somente em segundos inteiros; não é necessário calcular o instante exato da parada entre duas atualizações.

## Exemplo

**Entrada:** velocidade inicial `10 m/s`; desaceleração `3 m/s²`; duração máxima `8 s`; realizar outra simulação `n`.

**Saída:**

| Tempo | Velocidade |
| --- | --- |
| 0 s | 10.00 m/s |
| 1 s | 7.00 m/s |
| 2 s | 4.00 m/s |
| 3 s | 1.00 m/s |
| 4 s | 0.00 m/s |

- Tempo simulado: `4 s`.
- Velocidade final: `0.00 m/s`.
- O veículo parou.
- Programa encerrado.

Se a duração máxima fosse `2 s`, a simulação terminaria nesse instante com velocidade final de `4.00 m/s`, informando que o veículo ainda não parou.

## Requisitos

- Utilize `while` para validar as entradas numéricas.
- Apresente o instante `0` e utilize `for` para percorrer os segundos seguintes.
- Utilize `break` para interromper o laço da simulação quando o veículo parar.
- Utilize `do-while` para permitir novas simulações.
- Valide a resposta sobre realizar outra simulação usando repetição.
- Reinicie os valores a cada nova simulação.
- Apresente as velocidades com duas casas decimais.
- Não utilize arrays ou coleções.

## Conceitos

- Estruturas de repetição `while`, `for` e `do-while`.
- Interrupção de laços com `break`.
- Validação de entradas e controle do tempo.
- Movimento com desaceleração constante.
- Condições de encerramento de uma simulação.
