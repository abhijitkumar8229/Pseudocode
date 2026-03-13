package Pseudocode;
//    DECLARE a : INTEGER
//    DECLARE b : INTEGER
//    DECLARE c : INTEGER
//    SET c=8,b=2
//           SET a =c/b
//           SET c =b>>a
//            PRINT c

public class pseudo_4 {
    public static void cal(int a, int b, int c) {

        a = c / b;
        c = b >> a;
        System.out.println(c);
    }

   public static void main(String[] args) {
        cal(0,2,8);
   }
}


