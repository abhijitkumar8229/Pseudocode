// -----------------------------pseudocode----------------------------------
//        DECLARE radius : REAL
//        DECLARE area : REAL
//        DECLARE cir : REAL
//        CONSTANT PI = 3.14
//
//        READ radius
//
//        area := PI * radius * radius
//        cir := 2 * PI * radius
//
//        PRINT area
//        PRINT cir
//-------------------------------------------------------------------------
package Pseudocode;
import java.util.*;

public class AreaOfCircle {
    static void areaOfCircle(double radius) {
        double area = radius * radius * Math.PI;
        System.out.println("Area of circle is: " + area);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double radius = input.nextDouble();
        areaOfCircle(radius);

    }
}
