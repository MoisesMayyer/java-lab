package exercicios.a02_conditionals.ex05_intersecao_circunferencias;

import java.util.Scanner;

public class IntersecaoDeCircunferencias {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite as coordenadas X1 e Y1 entre -1000 e 1000: ");
        int x1 = teclado.nextInt();
        int y1 = teclado.nextInt();

        System.out.println("Digite o valor do raio da primeira circunferência entre 1 e 1000:");
        int raio = teclado.nextInt();

        System.out.println("Digite as coordenadas X2 e Y2 entre -1000 e 1000: ");
        int x2 = teclado.nextInt();
        int y2 = teclado.nextInt();

        System.out.println("Digite o valor do raio da segunda circunferência entre 1 e 1000:");
        int raio2 = teclado.nextInt();

        int distancia_x = x1 - x2;
        int distancia_y = y1 - y2;
        int distancia_centros_quadrada = distancia_x * distancia_x + distancia_y * distancia_y;

        int soma_raios = raio + raio2;
        int diferenca_raios = Math.abs(raio - raio2);

        int soma_raios_quadrada = soma_raios * soma_raios;
        int diferenca_raios_quadrada = diferenca_raios * diferenca_raios;

        if (distancia_centros_quadrada == 0 && raio == raio2) {
            System.out.println("Coincidentes.");
        } else if (distancia_centros_quadrada > soma_raios_quadrada) {
            System.out.println("Separadas.");
        } else if (distancia_centros_quadrada == soma_raios_quadrada) {
            System.out.println("Tangentes externas.");
        } else if (distancia_centros_quadrada > diferenca_raios_quadrada) {
            System.out.println("Secantes.");
        } else if (distancia_centros_quadrada == diferenca_raios_quadrada) {
            System.out.println("Tangentes internas.");
        } else {
            System.out.println("Internas.");
        }
    }
}
