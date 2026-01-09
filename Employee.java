package day16.assignment;

import java.util.Scanner;

class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int salary = sc.nextInt();
        int experience = sc.nextInt();

        if (salary >= 30000 && experience >= 3) {
            System.out.println("Bonus elligible");
        } else {
            System.out.println("No Elliegible");
        }
        sc.close();
    }
}
