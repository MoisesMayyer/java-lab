package exercicios.fundamentos.ex07_dados;

import java.util.Random;


public class SimuladorDeDados {
    public static void main(String[] args) {
        Random a1 = new Random();
        Random a2 = new Random();
        Random a3 = new Random();

        int n1 = a1.nextInt(1, 7);
        int n2 = a2.nextInt(1, 7);
        int n3 = a3.nextInt(1, 7);

        int soma = n1 + n2 + n3;
        int maiorValor = Math.max(Math.max(n1, n2), n3);
        int menorValor = Math.min(Math.min(n1,n2), n3);
        int diferenca = maiorValor - menorValor;
        double media = (double) soma / 3 ;

        System.out.println("dado 1: " + n1);
        System.out.println("dado 2: " + n2);
        System.out.println("dado 3: " + n3);

        System.out.printf("%nsoma: %d", soma);
        System.out.printf("%nmaiorValor: %d", maiorValor);
        System.out.printf("%nmenorValor: %d", menorValor);
        System.out.printf("%nmedia: %.1f", media);
        System.out.printf("%ndiferença: %d", diferenca);
    }
}
