package codeptit;

import java.util.*;

public class J03024 {
    public static int check(String s) {
        int dem = 0, chan = 0, le = 0;
        if(s.charAt(0) == '0') return -1;
        for(char x : s.toCharArray()) {
            if(!Character.isDigit(x)) return -1;
            if((x - '0') % 2 == 0) chan++;
            else le++;
        }
        if(s.length() % 2 == 0 && chan > le) return 1;
        else return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.nextLine();
            if(check(s) == -1) {
                System.out.println("INVALID");
            }
            else if(check(s) == 1) {
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
