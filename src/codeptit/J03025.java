package codeptit;

import java.util.*;
public class J03025 {
    public static boolean check(String s) {
        int dem = 0;
        int n = s.length();
        for(int i=0; i<n/2; i++) {
            if(s.charAt(i) != s.charAt(n-1-i)) dem++;
        }
        if(dem == 1) return true;
        if(dem == 0 && n % 2 == 1) return true;
        return false;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int t = sc.nextInt();
       while(t-- > 0) {
           String s = sc.next();
           if(check(s)) {
               System.out.println("YES");
           }
           else System.out.println("NO");
       } 
    }
}
