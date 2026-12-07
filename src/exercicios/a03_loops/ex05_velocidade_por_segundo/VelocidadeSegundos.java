package exercicios.a03_loops.ex05_velocidade_por_segundo;

import java.util.Scanner;

public class VelocidadeSegundos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String opcao;
        double velocidade;

        do {
            System.out.println("deseja utilizar o programa [s/n]: ");
            opcao = teclado.next().toLowerCase();

            switch (opcao){
                case "s" -> System.out.println("programa iniciando");
                case "n" -> {
                    System.out.println("programa encerrando");
                    return;
                }
                default -> System.out.println("digite uma opção valida: ");
            }
        } while (!opcao.equals("s"));

        System.out.println("digite a aceleração: ");
        double aceleracao = teclado.nextDouble();

        System.out.println("digite o temp total: ");
        int tempo = teclado.nextInt();

        for (int contador = 1; contador <= tempo; contador++) {
            velocidade = 0 + aceleracao * contador;

            System.out.printf("%nTempo: %d s Velocidade: %.2f m/s", contador, velocidade);
        }
    }
}
