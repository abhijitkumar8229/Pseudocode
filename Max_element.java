package Pseudocode;
//                    DECLARE a : ARRAY [5] OF INTEGER
//                    DECLARE max : INTEGER
//
//                    FOR i = 0 TO 4
//                    READ a[i]
//                    END FOR
//
//                    SET max = a[0]
//
//                    FOR i = 1 TO 4
//                  IF a[i] > max THEN
//                    max = a[i]
//                  END IF
//                 END FOR
//
//                    PRINT max
public class Max_element {
    static int maxElement(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static void main(String[] args) {
        System.out.println(maxElement(new int[]{1,2,3,4,5,6,7,8,9}));
    }
//    output 9
}
