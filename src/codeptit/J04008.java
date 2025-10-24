package codeptit;

import java.util.*;

class Point {
    private double x, y;
    
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public double distance(Point p) {
        double x0 = this.x - p.x;
        double y0 = this.y - p.y;
        return Math.sqrt(x0 * x0 + y0 * y0);
    }
    
    double checkTamGiac(Point a, Point b) {
        double A = this.distance(a);
        double B = this.distance(b);
        double C = a.distance(b);
        if(A + B > C && B + C > A && A + C > B) {
            return A + B + C;
        }
        return -1;
    }
}
public class J04008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            Point A = new Point(sc.nextDouble(), sc.nextDouble());
            Point B = new Point(sc.nextDouble(), sc.nextDouble());
            Point C = new Point(sc.nextDouble(), sc.nextDouble());
            double k = A.checkTamGiac(B, C);
            if(k != -1) {
                System.out.printf("%.3f\n", k);
            }
            else {
                System.out.println("INVALID");
            }
        }
    }
}
