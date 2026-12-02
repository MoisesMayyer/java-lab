package exercicios.a02_conditionals.ex03_correcao_trajetoria;

import java.util.Scanner;

public class CorrecaoTrajetoria {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Posição inicial: ");
        int posicao_incial = teclado.nextInt();

        System.out.println("Deslocamento: ");
        int deslocamento = teclado.nextInt();

        System.out.println("Destino: ");
        int destino = teclado.nextInt();

        int objetivo = (posicao_incial + deslocamento);
        System.out.println("posição final: " + objetivo);

        int destino_faltando = destino - objetivo;

        if (destino_faltando > 0) {
            System.out.printf("correção: %d para direita", destino_faltando);
        } else if (destino_faltando < 0) {
            System.out.printf("correção: %d para esquerda", Math.abs(destino_faltando));
        } else {
            System.out.println("correção: chegou ao destino");
        }

    }
}