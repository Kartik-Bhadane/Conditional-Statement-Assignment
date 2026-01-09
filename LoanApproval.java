package day16.assignment;

import java.util.Scanner;

class LoanApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        double salary = sc.nextDouble();
        int creditScore = sc.nextInt();

        if (age >= 21) {
            if (salary >= 25000) {
                if (creditScore >= 700) {
                    System.out.println("Loan approved");
                } else {
                    System.out.println("Loan Rejected");
                }
            } else {
                System.out.println("Loan Rejecte");
            }
        } else {
            System.out.println("Loan Rejecte");
        }
        sc.close();
    }
}

