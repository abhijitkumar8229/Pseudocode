package Pseudocode;
//                        DECLARE num, rem, count : INTEGER
//
//                        SET count = 0
//                        READ num
//
//                        WHILE num > 0
//                        rem = num MOD 10
//
//                        IF rem % 2 == 0 AND rem != 0 THEN
//                                count = count + 1
//                        END IF
//
//                        num = num / 10
//                        END WHILE
//
//                        PRINT count
public class evencount {
    static int evenCount(int num) {
        int count = 0;

        while (num > 0) {
            int rem = num % 10;

            if (rem % 2 == 0 && rem != 0) {
                count++;
            }

            num /= 10;
        }
        return count;
    }

    static void main(String[] args) {
        System.out.println(5);
    }
}
