package exercicios.a02_conditionals.ex02_reator_experimental;

import java.util.Scanner;

public class ReatorExperimental {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Temperatura: ");
        double temperatura = teclado.nextDouble();

        System.out.println("pressão: ");
        double pressao = teclado.nextDouble();

        System.out.println("Nivel de refrigeramento: ");
        double nivel_refrigeramento = teclado.nextDouble();

        System.out.print("Refrigeração ativa (true/false): ");
        boolean refrigeracao = teclado.nextBoolean();

        boolean temperatura_aceitavel = temperatura >= 300 && temperatura <= 500;
        boolean pressao_aceitavel = pressao >= 1 && pressao <= 5;
        boolean nivel_ref = nivel_refrigeramento >= 60;

        boolean sistema_refrigeracao = refrigeracao && nivel_ref;

        boolean alerta = temperatura > 600 || pressao > 7;
        boolean operacional = temperatura_aceitavel && pressao_aceitavel
                && sistema_refrigeracao && !alerta;

        System.out.println("temperatura: " + (temperatura_aceitavel ? "adequada" : "inadequada"));
        System.out.println("pressao: " + (pressao_aceitavel ? "adequada" : "inadequada"));
        System.out.println("refrigeração: " + (sistema_refrigeracao ? "operacional" : "inoperacional"));
        System.out.println("alerta de emergencia: " + (alerta ? "ativo" : "inativo"));
        System.out.println("operação reator: " + (operacional ? "autorizado" : "não autorizada"));
    }
}
