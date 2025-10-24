
package codeptit;

import java.util.Scanner;

public class J01010 {
    public static void convert(long n){
        long tmp = 1, ans = 0;
        while(n != 0) {
            long a = n % 10;
            if(a == 0 || a == 8 || a == 9){
                ans += 0 * tmp;
            }
            else if(a == 1){
                ans += 1 * tmp;
            }
            else{
                System.out.print("INVALID");
                return;
            }
            n /= 10;
            tmp *= 10;
        }
        if(ans == 0){
            System.out.print("INVALID");
        }
        else{
            System.out.print(ans);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        while(t-- > 0){
            long n = sc.nextLong();
            convert(n);
            System.out.println();
        }
    }
}
