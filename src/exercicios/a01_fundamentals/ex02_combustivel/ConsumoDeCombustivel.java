package exercicios.fundamentos.ex02_combustivel;

import java.util.Scanner;

public class ConsumoDeCombustivel {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("digite a quantidade percorrida em KM: ");
        double quilometros = teclado.nextDouble();

        System.out.print("digite a quantidade consumida de gasolina em litros: ");
        double gasolinaConsumida = teclado.nextDouble();

        System.out.print("digite o valor da gasolina por litro: ");
        double valorGasolina = teclado.nextDouble();

        double consumoMedio = quilometros / gasolinaConsumida;

        double custoTotal = valorGasolina * gasolinaConsumida;

        double custoPorQuilometro = custoTotal / quilometros;

        System.out.println("consumo medio: " + consumoMedio);
        System.out.println("custo total: " + custoTotal);
        System.out.println("custo por quilômetro: " + custoPorQuilometro);
    }
}
