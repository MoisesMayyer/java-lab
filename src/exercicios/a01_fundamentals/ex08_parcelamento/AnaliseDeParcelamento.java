package exercicios.fundamentos.ex08_parcelamento;


import java.util.Scanner;

public class AnaliseDeParcelamento {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("valor original: ");
        double valorOriginal = teclado.nextDouble();

        System.out.println("percentual de desconto a vista: ");
        double percentualDesconto = teclado.nextDouble();

        System.out.println("taxa mensal de juros: ");
        double taxaMensalJuros = teclado.nextDouble();

        System.out.println("quantidade de parcelas: ");
        int quantidadeParcelas = teclado.nextInt();

        double precoAVista = valorOriginal * (1 - percentualDesconto /100);
        double montanteParcelado = valorOriginal * Math.pow((1 + taxaMensalJuros/100), quantidadeParcelas);
        double valorParcela = montanteParcelado / quantidadeParcelas;
        double diferenca = montanteParcelado - precoAVista;
        double percentualAdicional = (diferenca/ precoAVista) * 100;


        System.out.printf("preço com desconto a vista: %.2f%n", precoAVista);
        System.out.printf("montante parcelado: %.2f%n",montanteParcelado);
        System.out.printf("valor da parcela: %.2f%n",valorParcela);
        System.out.printf("diferença: %.2f%n", diferenca);
        System.out.printf("percentualAdicional: %.2f%n", percentualAdicional);

        teclado.close();
    }
}
