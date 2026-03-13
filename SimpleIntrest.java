package Pseudocode;
//      DECLARE P : DOUBLE
//      DECLARE R : DOUBLE
//      DECLARE T : DOUBLE
//      DECLARE SI : DOUBLE

//      P<-3
//      R<-4
//      T<-4
//        SI <- (P*R*T)
//        PRINT SI
//---------------------------------------------------
public class SimpleIntrest {
    static void si() {

        double p = 3;
        double r = 4;
        double t = 4;
        double si = (p * r * t) / 100;
        System.out.println("simpleIntrest is " + si);
    }

    public static void main(String[] args) {
        si();
    }
}