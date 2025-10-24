
package codeptit;

import java.util.Scanner;

public class J01013 {
    static int[] f = new int[2000005];
    public static void sang() {
        for(int i=2; i<=2000000; i++) {
            f[i] = i;
        }
        for(int i=2; i<=Math.sqrt(2000000); i++) {
            if(f[i] == i) {
                for(int j = i*i; j<=2000000; j+=i) {
                    f[j] = i;
                }
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        sang();
        int t = sc.nextInt();
        long ans = 0;
        while(t-- > 0) {
            int n = sc.nextInt();
            while(n != 1) {
                ans += f[n];
                n /= f[n];
            }
        }
        System.out.println(ans);
    }
}
