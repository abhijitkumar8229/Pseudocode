package Pseudocode;
//        INTEGER P,Q,R
//         SET  P = 8
//        SET  Q = 4
//        SET  R = 5
//                IF((R+Q)<(Q-R)|| P>Q)
//                  Q = (Q&8) & R
//        END IF
//                PRINT P+Q+R

public class pseudo_7 {
    public static void main(String[] args) {
        int p = 8;
        int q = 4;
        int r = 5;
        if ((r+q)<(q-r) ||p>q)
        {
            q = (q&8) & r;
        }
        System.out.println(q);
        System.out.println(p+q+r);

    }

}
