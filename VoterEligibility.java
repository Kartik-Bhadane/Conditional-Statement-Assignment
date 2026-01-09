package day16.assignment;
import java.util.Scanner;

public class VoterEligibility {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("ELIGIBLE");
        } else {
            System.out.println("NOT ELIGIBLE");
        }
        sc.close();
    }

}
