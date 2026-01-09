package day16.assignment;

import java.util.Scanner;

class Electricity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int units = sc.nextInt();

        if (units <= 100) {
            System.out.println("Low usage");
        } else {
            if (units <= 300) {
                System.out.println("Medium Usage of electricity");
            } else {
                System.out.println("High usage of Electricity");
            }
        }
        sc.close();
    }
}

