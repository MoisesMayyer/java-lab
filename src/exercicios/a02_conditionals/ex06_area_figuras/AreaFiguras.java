package exercicios.a02_conditionals.ex06_area_figuras;

import java.util.Scanner;


public class AreaFiguras {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double resultado;

        System.out.println("Escolha a figura: 1 - Quadrado, 2 - Retângulo, 3 - Triângulo");
        String tipoFigura = teclado.next().toLowerCase();

        switch (tipoFigura) {
            case "1", "quadrado" -> {
                System.out.println("Digite o lado do quadrado:");
                double lado = teclado.nextDouble();
                resultado = lado * lado;
            }
            case "2", "retangulo", "retângulo" -> {
                System.out.println("Digite a base e a altura do retângulo:");
                double base = teclado.nextDouble();
                double altura = teclado.nextDouble();

                resultado = base * altura;
            }
            case "3", "triangulo", "triângulo" -> {
                System.out.println("Digite a base e a altura do triângulo:");
                double base = teclado.nextDouble();
                double altura = teclado.nextDouble();

                resultado = (base * altura) / 2;
            }
            default -> {
                System.out.println("Opção inválida");
                return;
            }
        }
        System.out.printf("Área: %.2f cm²%n", resultado);
    }
}
