//        DECLARE a : INTEGER
//        DECLARE b : INTEGER
//
//         a ← 5
//         b ← 10
//
//        a ← a + 5
//        b ← a + 2
//        a ← a - 1
//        a ← a * 3
//        b ← a + b
//
//       PRINT "a =", a
//       PRINT "b =", b
//-----------------------------------------------------------------------------------------
package Pseudocode;
//            DECLARE a : INTEGER
//            DECLARE b : INTEGER
//
//            SET a = 5
//            SET b = 10
//
//            SET a = a + 5
//            SET b = a + 2
//            SET a = a - 1
//            SET a = a * 3
//            SET b = a + b
//
//            PRINT "a = ", a, " b = ", b




public class pseudo1 {
    static void main(String[] args) {
        int a = 5;
        int b = 10;
        a = a + 5;
        b = a + 2;
        a = a - 1;
        a = a * 3;
        b = a + b;
        System.out.println("a = " + a + " b = " + b);
    }
}
