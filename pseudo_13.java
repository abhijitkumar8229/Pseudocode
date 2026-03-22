package Pseudocode;
//                        DECLARE a, b, c : INTEGER
//
//                        SET a = 4
//                        SET b = 8
//                        SET c = 57
//
//                        b = (a ^ 11) & b
//
//                        FOR c = 3 TO 6
//                        b = 3 + c
//
//                        IF (1<b || (a&c)(57-a))
//                                a = (c + 2) + c
//                        b = c + c
//                                BREAK
//                        END IF
//                        END FOR
//
//                        PRINT a + b


public class pseudo_13 {

    static int question4() {
        int a = 4, b = 8, c = 57;

        b = (a ^ 11) & b;

        for (c = 3; c <= 6; c++) {

            b = 3 + c;

            if (1 < b || ((a & c) < (57 - a))) {
                a = (c + 2) + c;
                b = c + c;
                break;

            }

        }

        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(question4());
    }
}
