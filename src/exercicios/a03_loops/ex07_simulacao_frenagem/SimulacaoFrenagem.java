package exercicios.a03_loops.ex07_simulacao_frenagem;

import java.util.Scanner;

public class SimulacaoFrenagem {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String option;

        do {
            System.out.print("Enter the initial speed (m/s): ");
            double initialSpeed = keyboard.nextDouble();
            while (initialSpeed <= 0) {
                System.out.print("Enter a speed greater than zero: ");
                initialSpeed = keyboard.nextDouble();
            }

            System.out.print("Enter the deceleration (m/s², positive value): ");
            double deceleration = keyboard.nextDouble();
            while (deceleration <= 0) {
                System.out.print("Enter a deceleration greater than zero: ");
                deceleration = keyboard.nextDouble();
            }

            System.out.print("Enter the maximum duration (whole seconds): ");
            int maxTime = keyboard.nextInt();
            while (maxTime <= 0) {
                System.out.print("Enter a duration greater than zero: ");
                maxTime = keyboard.nextInt();
            }

            double speed = initialSpeed;
            int simulatedTime = 0;
            System.out.printf("%d s: %.2f m/s%n", simulatedTime, speed);

            for (int time = 1; time <= maxTime; time++) {
                speed = initialSpeed - deceleration * time;
                if (speed < 0) {
                    speed = 0;
                }

                simulatedTime = time;
                System.out.printf("%d s: %.2f m/s%n", time, speed);

                if (speed == 0) {
                    break;
                }
            }

            System.out.println("Simulated time: " + simulatedTime + " s");
            System.out.printf("Final speed: %.2f m/s%n", speed);
            if (speed == 0) {
                System.out.println("The vehicle has stopped.");
            } else {
                System.out.println("The vehicle has not stopped yet.");
            }

            do {
                System.out.print("Do you want to run another simulation? [s/n]: ");
                option = keyboard.next();
                if (!option.equals("s") && !option.equals("n")) {
                    System.out.println("Invalid option. Enter s or n.");
                }
            } while (!option.equals("s") && !option.equals("n"));
        } while (option.equals("s"));

        System.out.println("Program finished.");
        keyboard.close();
    }
}
