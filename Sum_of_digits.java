package Pseudocode;
//                    DECLARE num : INTEGER
//                    DECLARE a : INTEGER
//                    DECLARE b : INTEGER
//
//                    SET b = 0
//                    READ num
//
//                WHILE num > 0
//                    a = num MOD 10
//                    b = b + a
//                            num = num / 10
//                 ND WHILE
//
//                    PRINT b
public class Sum_of_digits {

    static int sumOfDigits(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    static void main(String[] args) {
        System.out.println(sumOfDigits(10));
    }
}
