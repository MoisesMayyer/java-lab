package exercicios.fundamentos.ex09_populacao;

import java.util.Scanner;

public class CrescimentoPopulacional {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("população atual: ");
        int populacaoAtual = teclado.nextInt();

        System.out.println("taxa anual de crescimento (%): ");
        double taxaAnual = teclado.nextDouble();

        System.out.println("quantidade de anos: ");
        int anos = teclado.nextInt();

        System.out.println("área territorial em km²: ");
        double area = teclado.nextDouble();

        double populacaoFutura = populacaoAtual * Math.pow(1 + taxaAnual / 100, anos);
        double aumentoAbsoluto = populacaoFutura - populacaoAtual;
        double crescimentoAcumulado = (populacaoFutura / populacaoAtual - 1) * 100;
        double densidadeFutura = populacaoFutura / area;
        long populacaoArredondada = Math.round(populacaoFutura);

        System.out.printf("população futura: %.0f habitantes%n", populacaoFutura);
        System.out.printf("aumento absoluto: %.0f habitantes%n", aumentoAbsoluto);
        System.out.printf("crescimento acumulado: %.2f%%%n", crescimentoAcumulado);
        System.out.printf("densidade demográfica futura: %.2f hab/km²%n", densidadeFutura);
        System.out.println("população arredondada: " + populacaoArredondada + " habitantes");

        teclado.close();
    }
}
