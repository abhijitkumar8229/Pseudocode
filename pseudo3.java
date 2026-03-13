package Pseudocode;
//       DECLARE a : INTEGER
//       DECLARE b : INTEGER
//       DECLARE c : INTEGER

//       SET a = 8, b = 51, c= 2
//       c = (a^b)^a
//       b = b MOD 4
//       print a+b+c

public class pseudo3 {
    static void mod(){
        int a = 8;
        int b = 51;
        int c = 2;
        c = (a^b)^a;
        b = b%4;
        System.out.println(a+b+c);
    }

     public static void main(String[] args) {
        mod();
    }

}
