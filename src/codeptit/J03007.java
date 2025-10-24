package codeptit;

import java.util.*;
public class J03007 {
    public static boolean check(String s) {
        if((s.charAt(0) - '0') != 8 || (s.charAt(s.length()-1) - '0') != 8) return false;
        int sum = 0;
        for(int i = 0; i<s.length(); i++) {
            sum += s.charAt(i) - '0';
        }
        if(sum % 10 != 0) return false;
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

