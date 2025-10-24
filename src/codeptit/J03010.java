package codeptit;

import java.util.*;

public class J03010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        Map<String, Integer> mp = new HashMap<String, Integer>();
        while(t-- > 0) {
            String s = sc.nextLine();
            String[] a = s.trim().toLowerCase().split("\\s+");
            int n = a.length;
            String ans = a[n-1];
            for(int i=0; i<n-1; i++) {
                ans += a[i].charAt(0);
            }
            if(mp.containsKey(ans)) {
                mp.put(ans, mp.get(ans) + 1);
            }
            else {
                mp.put(ans, 1);
            }
            if(mp.get(ans) > 1) {
                ans += mp.get(ans) + "@ptit.edu.vn";
            }
            else ans += "@ptit.edu.vn";
            System.out.println(ans);
            
        }
    }
}
