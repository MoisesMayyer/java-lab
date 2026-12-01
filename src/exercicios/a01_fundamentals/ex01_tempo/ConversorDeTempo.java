package exercicios.fundamentos.ex01_tempo;

import java.util.Scanner;

public class ConversorDeTempo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("digite seu numero em segundos: ");
        int totalSegundos = teclado.nextInt();

        int horas =  totalSegundos / 3600;
        int minutos = (totalSegundos % 3600) / 60;
        int segundos = (totalSegundos % 60);

        System.out.printf("Convertido para horas é %d horas, %d minutos e %d segundos\n", horas, minutos, segundos);


    }
}
