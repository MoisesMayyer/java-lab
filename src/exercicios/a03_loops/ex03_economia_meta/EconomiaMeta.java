package exercicios.a03_loops.ex03_economia_meta;

import java.util.Scanner;

public class EconomiaMeta {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite o valor inicial guardado: ");
        double valor_inicial = teclado.nextDouble();

        System.out.println("Digite o valor da meta: ");
        double meta = teclado.nextDouble();

        System.out.println("Digite o depósito mensal: ");
        double deposito_mensal = teclado.nextDouble();

        int contador = 0;

        while (valor_inicial < meta) {
            valor_inicial += deposito_mensal;
            contador++;
        }

        System.out.println("Meses necessários: " + contador);
        System.out.printf("Valor acumulado: R$ %.2f%n", valor_inicial);
    }
}
