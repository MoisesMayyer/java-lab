package exercicios.fundamentos.ex05_investimento;

import java.util.Scanner;

import static java.lang.Math.pow;

public class SimuladorDeInvestimento {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("digite o valor da capital inicial:");
        double capitalInicial = teclado.nextDouble();

        System.out.println("digite a taxa de juros mensal: ");
        double taxaJuros = teclado.nextDouble();

        System.out.println("quantidade de meses: ");
        int quantidadeMeses = teclado.nextInt();


        double montante = capitalInicial * pow(1 + taxaJuros / 100, quantidadeMeses);
        double lucro = montante - capitalInicial;
        double rendimento = (pow( (taxaJuros/100 + 1), quantidadeMeses) -1) * 100;

        System.out.printf(
                "Montante: %.2f%nLucro: %.2f%nRendimento_acumulado: %.2f%n ", montante, lucro, rendimento
        );
    }
}
