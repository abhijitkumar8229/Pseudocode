package Pseudocode;
//                    PROCEDURE cube(n : INTEGER)
//                    PRINT n * n * n
//                    END PROCEDURE
//
//                    CALL cube(5)
public class Cube {
    static int cube(int n) {
        return n * n * n;
    }

    static void main() {
        System.out.println("Cube"+ cube(10));
    }
}
