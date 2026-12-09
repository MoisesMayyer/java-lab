package exercicios.a04_arrays_e_colecoes.ex01_analise_numeros;


public class AnaliseNumeros {
    public static void main(String[] args) {
        int[] list = {4,7,10,13,16};

        int sum =0;
        int number_par = 0;
        for (int i = 0; i < list.length; i++) {
            int number = list[i];

            System.out.printf("%d, ",number);

            sum+=number;

            if (number % 2 == 0) {
                number_par++;
            }
        }
        System.out.printf("%nsum: %d%n",sum);
        System.out.printf("number of par: %d",number_par);

    }
}
