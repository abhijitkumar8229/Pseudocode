package Pseudocode;
//                DECLARE n, count : INTEGER
//
//                SET count = 0
//                READ n
//
//                WHILE n > 0
//                count = count + (n MOD 2)
//                n = n / 2
//                END WHILE
//
//                PRINT count
public class pseudo_12 {
    static int countOnes(int n) {
        int count = 0;

        while (n > 0) {
            count += (n % 2);
            n /= 2;
        }

        return count;
    }

    static void main(String[] args) {
        System.out.println(countOnes(42));
    }
//    3
}
