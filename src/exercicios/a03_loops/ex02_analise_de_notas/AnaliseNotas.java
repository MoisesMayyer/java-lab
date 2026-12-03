package exercicios.a03_loops.ex02_analise_de_notas;

import java.util.Scanner;

public class AnaliseNotas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double soma = 0;
        int contadorNotasValidas = 0;
        double maiorNota = 0;
        double menorNota = 10;
        double media = 0;

        while (true) {
            System.out.print("Digite uma nota entre 0 e 10 (-1 para sair): ");
            double nota = teclado.nextDouble();

            if (nota >= 0 && nota <= 10) {
                if (maiorNota < nota) {
                    maiorNota = nota;
                }

                if (menorNota > nota) {
                    menorNota = nota;
                }

                contadorNotasValidas++;
                soma += nota;
                media = soma / contadorNotasValidas;
            } else if (nota == -1) {
                break;
            } else {
                System.out.println("Digite uma nota válida.");
            }
        }

        if (contadorNotasValidas != 0) {
            System.out.println("\nNotas válidas: " + contadorNotasValidas);
            System.out.println("Maior nota: " + maiorNota);
            System.out.println("Menor nota: " + menorNota);
            System.out.printf("Média: %.2f%n", media);
        } else {
            System.out.println("nenhuma nota valida foi digitada");
        }
    }
}
