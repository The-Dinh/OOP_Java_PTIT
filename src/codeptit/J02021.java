
package codeptit;

import java.util.*;

public class J02021 {
    static int n, k, cnt;
    static int[] a = new int[100];
    
    public static void Try(int i, int bd) {
        for(int j = bd; j<=n; j++) {
            a[i] = j;
            if(i == k) {
                for (int t = 1; t <= k; t++) {
                    System.out.print(a[t]);
                }
                cnt++;
                System.out.print(" ");
            }
            else Try(i+1, j+1);
        } 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt(); 
        k = sc.nextInt();
        Try(1, 1);
        System.out.println();
        System.out.println("Tong cong co " + cnt + " to hop");
    }
}
