package Pseudocode;
import java.util.Scanner;
//                DECLARE num : INTEGER
//                DECLARE b : INTEGER
//                DECLARE a : INTEGER
//                DECLARE n : INTEGER
//
//                SET b = 0
//                READ num
//                n = num
//
//                WHILE num > 0
//                a = num MOD 10
//                b = b * 10 + a
//                        num = num / 10
//                END WHILE
//
//                IF b == n THEN
//                PRINT "PALINDROME"
//                ELSE
//                PRINT "NOT PALINDROME"
//                END IF
public class palindrome_1 {
    static boolean isPalindrome(int num) {
        int rev = 0, original = num;

        while (num > 0) {
            int a = num % 10;
            rev = rev * 10 + a;
            num /= 10;
        }
        return rev == original;
    }
    public static void main(String[] args) {
        System.out.println("Palindrome: " + isPalindrome(121));
    }
//    Palindrome: true output;
}
