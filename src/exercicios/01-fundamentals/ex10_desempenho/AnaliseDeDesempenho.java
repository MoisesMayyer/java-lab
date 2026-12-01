package exercicios.fundamentos.ex10_desempenho;

import java.util.Scanner;

public class AnaliseDeDesempenho {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("máquina 1 - quantidade de peças produzidas: ");
        int pecasProduzidas1 = teclado.nextInt();

        System.out.println("máquina 1 - tempo de funcionamento em minutos: ");
        int tempoFuncionamento1 = teclado.nextInt();

        System.out.println("máquina 1 - quantidade de peças defeituosas: ");
        int pecasDefeituosas1 = teclado.nextInt();

        System.out.println("máquina 2 - quantidade de peças produzidas: ");
        int pecasProduzidas2 = teclado.nextInt();

        System.out.println("máquina 2 - tempo de funcionamento em minutos: ");
        int tempoFuncionamento2 = teclado.nextInt();

        System.out.println("máquina 2 - quantidade de peças defeituosas: ");
        int pecasDefeituosas2 = teclado.nextInt();

        System.out.println("máquina 3 - quantidade de peças produzidas: ");
        int pecasProduzidas3 = teclado.nextInt();

        System.out.println("máquina 3 - tempo de funcionamento em minutos: ");
        int tempoFuncionamento3 = teclado.nextInt();

        System.out.println("máquina 3 - quantidade de peças defeituosas: ");
        int pecasDefeituosas3 = teclado.nextInt();

        int pecasValidas1 = pecasProduzidas1 - pecasDefeituosas1;
        int pecasValidas2 = pecasProduzidas2 - pecasDefeituosas2;
        int pecasValidas3 = pecasProduzidas3 - pecasDefeituosas3;

        double produtividade1 = pecasValidas1 / (tempoFuncionamento1 / 60.0);
        double produtividade2 = pecasValidas2 / (tempoFuncionamento2 / 60.0);
        double produtividade3 = pecasValidas3 / (tempoFuncionamento3 / 60.0);

        double percentualDefeitos1 = (double) pecasDefeituosas1 / pecasProduzidas1 * 100;
        double percentualDefeitos2 = (double) pecasDefeituosas2 / pecasProduzidas2 * 100;
        double percentualDefeitos3 = (double) pecasDefeituosas3 / pecasProduzidas3 * 100;

        double maiorProdutividade = Math.max(Math.max(produtividade1, produtividade2), produtividade3);
        double menorProdutividade = Math.min(Math.min(produtividade1, produtividade2), produtividade3);
        double produtividadeMedia = (produtividade1 + produtividade2 + produtividade3) / 3;
        int totalPecasValidas = pecasValidas1 + pecasValidas2 + pecasValidas3;
        double diferencaPercentual = (maiorProdutividade - menorProdutividade) / menorProdutividade * 100;

        System.out.printf("produtividade máquina 1: %.2f peças/hora%n", produtividade1);
        System.out.printf("produtividade máquina 2: %.2f peças/hora%n", produtividade2);
        System.out.printf("produtividade máquina 3: %.2f peças/hora%n", produtividade3);
        System.out.printf("%% defeitos M1: %.2f%%%n", percentualDefeitos1);
        System.out.printf("%% defeitos M2: %.2f%%%n", percentualDefeitos2);
        System.out.printf("%% defeitos M3: %.2f%%%n", percentualDefeitos3);
        System.out.printf("maior produtividade: %.2f%n", maiorProdutividade);
        System.out.printf("menor produtividade: %.2f%n", menorProdutividade);
        System.out.printf("produtividade média: %.2f peças/hora%n", produtividadeMedia);
        System.out.println("total de peças válidas: " + totalPecasValidas);
        System.out.printf("diferença percentual (maior vs menor): %.2f%%%n", diferencaPercentual);

        teclado.close();
    }
}
