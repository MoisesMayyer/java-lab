package exercicios.a03_loops.ex04_menu_conversao;

import java.util.Scanner;

public class MenuConversao {
    public static void main(String[] args) {
        Scanner teclaodo = new Scanner(System.in);

        int opcao;
        double distancia;
        double conversao;

        do {
            System.out.println("[1] - converter quilômetros para metro");
            System.out.println("[2] - converter metros para centimetros");
            System.out.println("[0] - encerrar o programa");

            opcao = teclaodo.nextInt();

            switch (opcao){
                case 1 -> {
                    System.out.println("digite a distancia: ");
                    distancia = teclaodo.nextDouble();

                    conversao =  distancia * 1000;
                    System.out.printf("%.1f km = %.1f m %n", distancia, conversao);
                }
                case 2 -> {
                    System.out.println("digite a distancia: ");
                    distancia = teclaodo.nextDouble();

                    conversao = distancia * 100;

                    System.out.printf("%.1f m = %.1f cm %n", distancia, conversao);
                }
                case 0 -> System.out.println("encerrando");
                default -> System.out.println("opção invalida");
            }
        } while (opcao != 0);
    }
}
