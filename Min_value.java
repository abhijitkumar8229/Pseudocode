package Pseudocode;
//                    DECLARE a : ARRAY [5] OF INTEGER
//                    DECLARE min : INTEGER
//
//                    FOR i = 0 TO 4
//                    READ a[i]
//                    END FOR
//
//                    SET min = a[0]
//
//                    FOR i = 1 TO 4
//                    IF a[i] < min THEN
//                            min = a[i]
//                    END IF
//                    END FOR
//
//                    PRINT min
public class Min_value {
    static int minElement(int[] arr) {
        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    static void main(String[] args) {
        System.out.println(minElement(new int[]{1,2,3,4,5,6,7,8,9}));
    }
//    op 1
}
