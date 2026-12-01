package exercicios.fundamentos.ex03_salario;

import java.util.Scanner;

public class CalculoSalarial {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("digite o valor da hora trabalhada: ");
        double valorHora = teclado.nextDouble();

        System.out.println("digite a quantidade de horas trabalhadas: ");
        double horasTrabalhadas = teclado.nextDouble();

        System.out.println("digite o percentual de desconto: ");
        double percentualDesconto = teclado.nextDouble();

        double salarioBruto = horasTrabalhadas * valorHora;

        double valorDescontado = (salarioBruto * percentualDesconto) / 100;
        double salarioLiquido =  salarioBruto - valorDescontado;


        System.out.printf("Salário bruto: R$ %.2f%n", salarioBruto);
        System.out.printf("valor descontado: R$ %.2f%n", valorDescontado);
        System.out.printf("valor final: R$ %.2f%n", salarioLiquido);
    }
}
