package Pseudocode;
//                DECLARE marks : INTEGER
//
//                SET marks = 75
//
//                IF marks >= 90 THEN
//                PRINT "Grade A"
//                ELSE IF marks >= 75 THEN
//                PRINT "Grade B"
//                ELSE IF marks >= 60 THEN
//                PRINT "Grade C"
//                ELSE IF marks >= 40 THEN
//                PRINT "Grade D"
//                ELSE
//                PRINT "Fail"
//                END IF
public class pseudo_5 {

        public static void main(String[] args) {

            int marks = 75;

            if (marks >= 90) {
                System.out.println("Grade A");
            }
            else if (marks >= 75) {
                System.out.println("Grade B");
            }
            else if (marks >= 60) {
                System.out.println("Grade C");
            }
            else if (marks >= 40) {
                System.out.println("Grade D");
            }
            else {
                System.out.println("Fail");
            }

        }
    }

