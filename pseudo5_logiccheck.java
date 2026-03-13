package Pseudocode;
import java.util.Scanner;
//  DECLARE uid : STRING
//  DECLARE pass : STRING
//
//   READ uid
//   READ pass
//
//   IF uid == "admin" AND pass == "1234" THEN
//    PRINT "WELCOME"
//  ELSE
//    PRINT "Wrong ID or Password"
//    ENDIF
//----------------------------------------------
public class pseudo5_logiccheck {

        static void checkLogin(String uid, String pass) {
            if(uid.equals("admin") && pass.equals("1234")) {
                System.out.println("WELCOME");
            } else {
                System.out.println("Wrong ID or Password");
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            String uid = sc.nextLine();
            String pass = sc.nextLine();

            checkLogin(uid, pass);
        }
    }

