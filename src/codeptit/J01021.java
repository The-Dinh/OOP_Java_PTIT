
package codeptit;

import java.util.Scanner;

public class J01021 {
    static int mod = (int)1e9 + 7;
    public static long lt(long a, long b) {
        if(b == 0) return 1;
        if(b == 1) return a;
        long tmp = lt(a, b/2);
        if(b % 2 == 0) return ((tmp % mod) * (tmp % mod)) % mod;
        else return ((tmp % mod) * (a%mod) % mod * (tmp % mod)) % mod;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true) {
            long a = sc.nextLong(), b = sc.nextLong();
            if(a == 0 && b == 0) break;
            long c = lt(a, b);
            System.out.println(c);
        }
    }
}
