package exercicios.a03_loops.ex06_fibonacci;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String option;

        do {
            int n_term;
            int first_term = 0;
            int second_term = 1;
            int soma = 0;

            System.out.println("enter the number of terms: ");
            n_term = keyboard.nextInt();

            if (n_term <=2 || n_term > 30) {
                System.out.println("Invalid input. Please enter a valid number");
            } else {

                for (int count = 1; count <= n_term; count++) {
                    System.out.printf("%d, ", first_term);

                    int next_term = first_term + second_term;

                    soma += first_term;

                    first_term = second_term;
                    second_term = next_term;

                }
                System.out.println("sum of terms: " + soma);

                do {
                    System.out.printf("%nDo you want to continue? [s/n]%n");
                    option = keyboard.next();

                    switch (option) {
                        case "s" -> System.out.println("continuing...");
                        case "n" -> {
                            System.out.println("exit...");
                            return;
                        }
                        default -> System.out.println("Invalid option, try again.");
                    }
                } while (!option.equals("s"));
            }
        } while (true);
    }
}
