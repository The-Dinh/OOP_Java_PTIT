package codeptit;

import java.util.Scanner;

public class J01007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0) {
            long n = sc.nextLong();
            long[] f = new long[100];
            f[1] = 0;
            f[2] = 1;
            for(int i=3; i<=92; i++) {
                f[i] = f[i-1] + f[i-2];
            }
            int ok = 0;
            for(int i=1; i<=92; i++) {
                if(n == f[i]){
                    ok = 1;
                    break;      
                }
            }
            if(ok == 1) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}