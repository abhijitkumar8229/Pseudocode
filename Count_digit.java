package Pseudocode;
//                DECLARE num : INTEGER
//                DECLARE a : INTEGER
//                DECLARE d : INTEGER
//                DECLARE cnt : INTEGER
//
//                SET cnt = 0
//                READ num
//                READ d
//
//            WHILE num > 0
//                a = num MOD 10
//             IF a == d THEN
//                cnt = cnt + 1
//             END IF
//                num = num / 10
//             END WHILE
//
//                PRINT cnt
public class Count_digit {
    static int countDigit(int num, int d) {
        int count = 0;

        while (num > 0) {
            if (num % 10 == d) {
                count++;
            }
            num /= 10;
        }
        return count;
    }

    static void main(String[] args) {
        System.out.println(countDigit(10, 9));
    }
}
