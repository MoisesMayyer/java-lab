package exercicios.a03_loops.ex01_movimento_uniforme;

import java.util.Scanner;

public class MovimentoUniforme {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int tempo = 0;
        double movimento_uniforme;

        System.out.println("posiçao inicial do objeto em metros: ");
        double p_inicial = teclado.nextDouble();

        System.out.println("velocidade constante em metros por segundo: ");
        double velocidade = teclado.nextDouble();

        System.out.println("intervalo entre cada atualização, em segundos");
        int intervalo = teclado.nextInt();

        System.out.println("tempo total da simulação: ");
        int tempo_total = teclado.nextInt();

        while (tempo <= tempo_total) {
            movimento_uniforme = p_inicial + velocidade * tempo;
            System.out.println("tempo: " + tempo);

            tempo += intervalo;
            System.out.println("posição: " + movimento_uniforme);
        }
        System.out.printf("%ntempo_decorrido: %d s%nposição final: %.1f m", tempo_total, (p_inicial + velocidade * tempo_total));
    }
}
