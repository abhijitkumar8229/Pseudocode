package Pseudocode;
//                    DECLARE x : ARRAY [2][2] OF INTEGER
//                    DECLARE y : ARRAY [2][2] OF INTEGER
//                    DECLARE z : ARRAY [2][2] OF INTEGER
//
//                    FOR i = 0 TO 1
//                    FOR j = 0 TO 1
//                    READ x[i][j]
//                    READ y[i][j]
//                    END FOR
//                    END FOR
//
//                    FOR i = 0 TO 1
//                    FOR j = 0 TO 1
//                    z[i][j] = x[i][j] + y[i][j]
//                    END FOR
//                    END FOR
//
//                    FOR i = 0 TO 1
//                    FOR j = 0 TO 1
//                    PRINT z[i][j]
//                    END FOR
//                    END FOR
public class Sum_of_2D_array {
    static int[][] sumMatrix(int[][] A, int[][] B) {
        int[][] C = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }

    static void main(String[] args) {
        int[][] A = {{1,2},{3,4}};
        int[][] B = {{5,6},{7,8}};
        int[][] C = sumMatrix(A, B);

        System.out.println("Matrix Sum:" + C[0][0] + "," + C[0][1] + "," + C[1][0]);

    }
//    Matrix Sum:6,8,10
}
