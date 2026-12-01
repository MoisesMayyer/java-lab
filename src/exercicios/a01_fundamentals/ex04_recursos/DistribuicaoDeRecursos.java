package exercicios.fundamentos.ex04_recursos;

import java.util.Scanner;

public class DistribuicaoDeRecursos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("digite a quantidade total de equipamentos: ");
        int equipamentos = teclado.nextInt();

        System.out.println("digite a quantidade de funcionarios: ");
        int quantidadeFuncionarios = teclado.nextInt();

        System.out.println("digite a quantidade minima por funcionario: ");
        int quantidadePorFuncionario = teclado.nextInt();

        int distribuicaoPorFuncionario = equipamentos / quantidadeFuncionarios;
        int equipamentosRestantes = equipamentos % quantidadeFuncionarios;
        int necessidadeTotal = quantidadeFuncionarios * quantidadePorFuncionario;

        int diferencaEquipamentos = equipamentos - necessidadeTotal;

        System.out.println("distribuição por funcionário: " + distribuicaoPorFuncionario);
        System.out.println("equipamentos restante: " + equipamentosRestantes);
        System.out.println("necessidade total: " + necessidadeTotal);
        System.out.println("saldo (positivo = excedente; negativo = déficit): " + diferencaEquipamentos);
    }
}
