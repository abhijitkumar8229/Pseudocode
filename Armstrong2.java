package Pseudocode;
//                DECLARE num : INTEGER
//                DECLARE a : INTEGER
//                DECLARE b : INTEGER
//                DECLARE n : INTEGER
//
//                SET b = 0
//                READ num
//                n = num
//
//            WHILE num > 0
//                a = num MOD 10
//                b = b + (a * a * a)
//                num = num / 10
//           END WHILE
//
//           IF b == n THEN
//                PRINT "ARMSTRONG"
//           ELSE
//                PRINT "NOT ARMSTRONG"
//           END IF
public class Armstrong2 {
    static boolean isArmstrong(int num) {
        int sum = 0, original = num;

        while (num > 0) {
            int a = num % 10;
            sum += a * a * a;
            num /= 10;
        }
        return sum == original;
    }

    static void main(String[] args) {
        System.out.println(isArmstrong(4));
    }
//    output is false;
}
