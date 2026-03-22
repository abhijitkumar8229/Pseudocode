package Pseudocode;
//                    DECLARE a, b, c : INTEGER
//
//                    SET a = 4
//                    SET b = 4
//                    SET c = 7
//
//                    FOR c = 3 TO 5
//                    a = (c + c) ^ b
//
//                    IF (a + c) < (c + a) THEN
//                            b = (a + 1) + c
//                    ELSE
//                            c = b + b
//                    a = 3 + b
//                            CONTINUE
//                    END IF
//                    END FOR
//
//                    PRINT a + b
public class pseudo_11 {

        public static void main(String[] args) {
            System.out.println(question1());   // Output: 11
        }

        static int question1() {
            int a = 4;
            int b = 4;
            int c = 7;   // initial value (will be ignored by loop)

            for (c = 3; c <= 5; c++) {

                a = (c + c) ^ b;   // XOR operation

                if ((a + c) < (c + a)) {
                    b = (a + 1) + c;
                } else {
                    c = b + b;     // changing loop variable
                    a = 3 + b;
                    continue;
                }
            }

            return a + b;
        }
//        11
    }

