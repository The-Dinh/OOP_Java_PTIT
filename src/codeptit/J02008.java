
package codeptit;

import java.util.*;

public class J02008 {
    
    public static long gcd(long a, long b) {
        if(b == 0) return a;
        else return gcd(b, a%b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long[] lcm = new long[105];
        lcm[1] = 1;
        lcm[2] = 2;
        for(int i=3; i<=100; i++) {
            lcm[i] = (long)i * lcm[i-1] / gcd((long)i, lcm[i-1]);
        }
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            System.out.println(lcm[n]);
        }
    }
}
