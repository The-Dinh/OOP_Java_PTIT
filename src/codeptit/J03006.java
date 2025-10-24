package codeptit;

import java.util.*;
public class J03006 {
    public static boolean check(String s) {
        for(int i=0; i<s.length(); i++) {
            if((s.charAt(i) - '0') % 2 == 1) {
                return false;
            }
        }
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();
        return sb.toString().equals(s);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0) {
            String s = sc.nextLine();
            if(check(s)) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        } 
    }
}

