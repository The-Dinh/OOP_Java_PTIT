
package codeptit;

import java.util.Scanner;

public class J01016 {
    
    public static boolean check(long n) {
        int cnt = 0;
        while(n != 0) {
            if(n % 10 == 4 || n % 10 == 7) cnt++;
            n/=10;
        }
        return cnt == 4 || cnt == 7;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        long n = sc.nextLong();
        if(check(n)) {
            System.out.println("YES");
        }
        else System.out.println("NO");
    }
}
