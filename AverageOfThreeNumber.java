package Pseudocode;

import java.util.Scanner;

public class AverageOfThreeNumber {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();
        double c = sc.nextInt();
        System.out.println((a + b + c)/3);
    }
}
