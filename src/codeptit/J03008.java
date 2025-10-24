package codeptit;

import java.util.*;
public class J03008 {
    
    public static boolean nt(int n) {
        if(n < 2) return false;
        for(int i=2; i<=Math.sqrt(n); i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    public static boolean check(String s) {
        for(int i = 0; i<s.length(); i++) {
            if(!nt(s.charAt(i) - '0')) {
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
            String n = sc.nextLine();
            if(check(n)) {
                System.out.println("YES");
            }
            else {
                System.out.println("NO");
            }
        }
    }
}


