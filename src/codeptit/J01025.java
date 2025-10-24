
package codeptit;

import java.util.Scanner;

public class J01025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int x1a = sc.nextInt(), y1a = sc.nextInt(), x2a = sc.nextInt(), y2a = sc.nextInt();
        int x1b = sc.nextInt(), y1b = sc.nextInt(), x2b = sc.nextInt(), y2b = sc.nextInt();
        int x_min = Math.min(x1a, x1b);
        int y_min = Math.min(y1a, y1b);
        int x_max = Math.max(x2a, x2b);
        int y_max = Math.max(y2a, y2b);
        
        int canh_hinh_vuong = Math.max(x_max - x_min, y_max - y_min);
        System.out.println(canh_hinh_vuong * canh_hinh_vuong);
    }
}
