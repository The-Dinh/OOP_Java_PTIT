  
package codeptit;

import java.util.*;
        
public class J02005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt(), m = sc.nextInt();
        TreeSet<Integer> a = new TreeSet<>();
        TreeSet<Integer> b = new TreeSet<>();
        for(int i=0; i<n; i++) {
            int x = sc.nextInt();
            a.add(x);
        }
        for(int i=0; i<m; i++) {
            int x = sc.nextInt();
            b.add(x);
        }
        a.retainAll(b);
        for(int x : a) {
            System.out.print(x + " ");
        }
    }
}
