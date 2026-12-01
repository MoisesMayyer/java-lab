package exercicios.a02_conditionals.ex01_limite_velocidade;


import java.util.Scanner;

public class LimiteDeVelocidade {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("digite a distancia percorrida em KM: ");
        double distancia = teclado.nextDouble();

        System.out.print("Digite o tempo de viagem em minutos: ");
        int minutos = teclado.nextInt();

        System.out.print("informe o limite de velocidade da rodavia em KM/h: ");
        int limite_velocidade = teclado.nextInt();

        double tempo_horas = (double) minutos / 60;
        double velocidade_media = distancia / tempo_horas;
        String limite = (velocidade_media > limite_velocidade)?"acima do limite":"dentro do limite";

        System.out.printf("tempo em horas: %.2f h %n", tempo_horas);
        System.out.printf("velocidade média: %.2f km/h %n", velocidade_media);
        System.out.println("situação: " + limite);
    }
}
