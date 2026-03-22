package Pseudocode;
//                DECLARE a : ARRAY [5] OF INTEGER
//                DECLARE sum : INTEGER
//
//                SET sum = 0
//
//              FOR i = 0 TO 4
//                READ a[i]
//              END FOR
//
//              FOR i = 0 TO 4
//                sum = sum + a[i]
//              END FOR
//
//                PRINT sum
public class Sum_of_array {
    static int sumArray(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    static void main(String[] args) {
        System.out.println(sumArray(new int[]{1,2,3,4,5,6,7,8,9}));
    }
// output 45
}
