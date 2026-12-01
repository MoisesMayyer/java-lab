package exercicios.fundamentos.ex06_distancias;

import java.util.Scanner;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class DistanciaEntreCoordenadas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("cordenada x do primeiro ponto: ");
        double pontoX1 = teclado.nextDouble();

        System.out.println("cordenada y do primeiro ponto: ");
        double pontoY1 = teclado.nextDouble();

        System.out.println("cordenada x do segundo ponto: ");
        double pontoX2 = teclado.nextDouble();

        System.out.println("cordenada y do segundo ponto: ");
        double pontoY2 = teclado.nextDouble();

        double deltaX = Math.abs(pontoX2 - pontoX1);
        double deltaY = Math.abs(pontoY2 - pontoY1);

        double distanciaEuclidiana = sqrt(pow(deltaX, 2) + pow(deltaY, 2));
        double distanciaManhattan = deltaX + deltaY;

        System.out.println("Diferença horizontal (Δx): " + deltaX);
        System.out.println("Diferença vertical (Δy): " + deltaY);
        System.out.println("Distância euclidiana: " + distanciaEuclidiana);
        System.out.println("Distância de Manhattan: " + distanciaManhattan);
    }
}
