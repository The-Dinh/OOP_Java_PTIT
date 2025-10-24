package codeptit;

import java.util.*;

public class J02016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i=0; i<n; i++) {
                a[i] = sc.nextLong();
            }
            Arrays.sort(a);
            int ok = 0;
            for(int i=0; i<n; i++) {
                for(int j=i+1; j<n; j++) {
                    long k = (long)Math.sqrt(a[i] * a[i] + a[j] * a[j]);
                    if(k * k != a[i] * a[i] + a[j] * a[j]) {
                        continue;
                    }
                    if(Arrays.binarySearch(a, k) > j) {
                        ok=1;
                        break;
                    }
                }
            }
            if(ok == 1) System.out.println("YES");
            else System.out.println("NO");
        }
        
    }
}
