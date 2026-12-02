package exercicios.a02_conditionals.ex04_decodificador_seguranca;

import java.util.Scanner;

public class DecodificadorDeSeguranca {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("digite um numero entre 1000 e 9999: ");
        int numero = teclado.nextInt();

        if (numero > 9999 || numero <1000 ) {
            System.out.println("infelizmente o numero nao é valido");

        } else {
            int primeira_divisao = (numero / 100);
            int primeiro_resto = (numero % 100);

            int primeiro_numero = (primeira_divisao / 10 );
            int segundo_numero = (primeira_divisao % 10);

            int terceiro_numero = (primeiro_resto / 10);
            int quarto_numero = (primeiro_resto % 10);

            boolean soma_dos_numeros = (primeiro_numero + segundo_numero) == (terceiro_numero + quarto_numero);
            boolean numeros_diferentes = primeiro_numero != quarto_numero;

            boolean cons_caso1 = (primeiro_numero != segundo_numero);
            boolean cons_caso2 = (segundo_numero != terceiro_numero);
            boolean cons_caso3 = (terceiro_numero != quarto_numero);

            boolean numeros_consecutivos = (cons_caso1 && cons_caso2 && cons_caso3);

            if (soma_dos_numeros && numeros_diferentes && numeros_consecutivos) {
                System.out.println("Codigo válido.");
            } else {
                System.out.println("Codigo inválido");
            }
        }
    }
}
