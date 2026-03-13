package Pseudocode;

import java.util.Scanner;

//       DECLARE n : INTEGER
//
//      READ n
//
//      IF n MOD 2 = 0
//        PRINT "Even"
//      ELSE
//        PRINT "Odd"
//      END IF
//----------------------------------------------------


public class pseudo4even_odd {

        static void check(int n) {
            if (n % 2 == 0) {
                System.out.println("Even");
            } else {
                System.out.println("Odd");
            }
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int n = input.nextInt();
            check(n);
        }
    }

