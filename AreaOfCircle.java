package Pseudocode;
import java.util.*;

public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double radius = input.nextDouble();
        double area = radius * radius * Math.PI;
        System.out.println("Area of circle is: " + area);
    }
}
