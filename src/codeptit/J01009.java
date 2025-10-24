
package codeptit;

import java.util.Scanner;

public class J01009 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sum = 0, gt = 1;
        for(int i=1; i<=n; i++) {
            gt *=i;
            sum += gt;
        }
        System.out.println(sum);
    }
}
