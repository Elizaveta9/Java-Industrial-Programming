package com.example;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        ElevatorService service = new ElevatorService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            service.showElevators();
            System.out.print("На какой этаж вызвать лифт (1-9)? ");

            if (!scanner.hasNext()) {
                break;
            }
            if (!scanner.hasNextInt()) {
                System.out.println("Введите число от 1 до 9.");
                scanner.next();
                continue;
            }

            int floor = scanner.nextInt();
            if (floor < 1 || floor > 9) {
                System.out.println("Этаж должен быть от 1 до 9.");
                continue;
            }

            service.callElevator(floor);
        }
    }
}
