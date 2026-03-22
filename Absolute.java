package Pseudocode;
//                    FUNCTION absolute(n : INTEGER) : INTEGER
//                    IF n >= 0 THEN
//                    RETURN n
//                    ELSE
//                    RETURN -n
//                    END IF
//                    END FUNCTION
//
//                    PRINT absolute(5)
//                    PRINT absolute(-5)
public class Absolute {
    static int absolute(int n) {
        if (n >= 0)
            return n;
        else
            return -n;
    }

    static void main() {
        System.out.println("Absolute" + absolute(7));
    }
}
