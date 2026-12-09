package exercicios.a04_arrays_e_colecoes.ex02_registro_velocidades;

import java.util.ArrayList;
import java.util.Scanner;

public class RegistroVelocidades {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        ArrayList<Double> speeds = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            System.out.printf("Enter speed %d (m/s): ", i + 1);
            speeds.add(keyboard.nextDouble());
        }

        double sum = 0;
        System.out.println("Recorded speeds:");
        for (double speed : speeds) {
            sum += speed;
            System.out.printf("%.2f m/s%n", speed);
        }

        double average = sum / speeds.size();
        System.out.printf("Average speed: %.2f m/s%n", average);
    }
}
