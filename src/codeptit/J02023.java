package codeptit;

import java.util.*;

public class J02023 {
    public static String nhoNhat(int n, int s){
        String ans = "";
        for(int i=0; i<n-1; i++) {
            if(s > 9) {
                ans = '9' + ans;
                s -= 9;
            }
            else {
                ans = Integer.toString(s-1) + ans;
                s = 1;
            }
        }
        ans = Integer.toString(s) + ans;
        return ans;
    }
    
    public static String lonNhat(int n, int s) {
        String ans = "";
        for(int i=0; i<n; i++) {
            if(s > 9) {
                ans = ans + '9';
                s -= 9;
            } 
            else {
                ans = ans + Integer.toString(s);
                s = 0;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), s = sc.nextInt();
        if(n * 9 < s || (n > 1 && s == 0)) {
            System.out.println("-1 -1");
        }
        else{
            System.out.println(nhoNhat(n, s) + " " + lonNhat(n, s));
        }
    }
}
