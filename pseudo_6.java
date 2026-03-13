package Pseudocode;
//            INTEGER P,Q,R
//                    SET P = 9
//                    SET Q = 6
//                    SET R = 10
//                    IF((Q^P^R)>(R^Q))
//                 R=(11&12)+Q
//            ENDIF
//                    IF((Q^6^8)>(P^4))
//                    P = (R+3)&R
//            ENDIF
//                    PRINT P+Q+R
public class pseudo_6 {
    static void main(String[] args) {
        int p = 9;
        int q = 6;
        int r = 10;
        if ((q^p^r)>(r^q)) {
            r = (11 & 12) + q;
        }
        if ((q^6^8)>(p^4)){
            p = (r+3)&r;
        }
        System.out.println(p+q+r);
    }

}
