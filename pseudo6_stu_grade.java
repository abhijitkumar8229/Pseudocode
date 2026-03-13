package Pseudocode;
import java.util.Scanner;
//   DECLARE cn, ml, cd, dbms, oop : INTEGER
//    DECLARE per : REAL
//
//    READ cn, ml, cd, dbms, oop
//
//    per = (cn + ml + cd + dbms + oop) / 5
//
//     IF per >= 90 THEN
//    PRINT "A+"
//     ENDIF
public class pseudo6_stu_grade {

        static void checkGrade(int cn, int ml, int cd, int dbms, int oop) {

            double per = (cn + ml + cd + dbms + oop) / 5.0;

            if(per >= 90) {
                System.out.println("A+");
            } else {
                System.out.println("Grade below A+");
            }
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            int cn = sc.nextInt();
            int ml = sc.nextInt();
            int cd = sc.nextInt();
            int dbms = sc.nextInt();
            int oop = sc.nextInt();

            checkGrade(cn, ml, cd, dbms, oop);
        }
    }

