package Pseudocode;

//      DECLARE x : INTEGER
//      DECLARE y : INTEGER
//
//      FUNCTION calculate()
//          x ← 3
//          y ← 5
//
//         INCREMENT x
//
//          y ← x + y
//          x ← y
//
//          x ← y * 2
//
//         PRINT x
//        END FUNCTION
//
//-------------------------------------------------------------

public class pseudo2 {
        static void calculate() {
            int x = 3;
            int y = 5;

            x++;          // increment x

            y = x + y;
            y++;

            x = y * 2;

            System.out.println("x = " + x);
        }

        public static void main(String[] args) {

            calculate();
        }
    }