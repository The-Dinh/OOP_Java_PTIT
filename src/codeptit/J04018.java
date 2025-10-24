package codeptit;

import java.util.*;

class SoPhuc {
    private int a, b;

    public SoPhuc(int a, int b) {
        this.a = a;
        this.b = b;
    }
    
    public SoPhuc cong(SoPhuc p) {
        int a = this.a + p.a;
        int b = this.b + p.b;
        return new SoPhuc(a, b);
    }
    
    public SoPhuc nhan(SoPhuc p) {
        int a = this.a * p.a - this.b * p.b;
        int b = this.a * p.b + this.b * p.a;
        return new SoPhuc(a, b);
    }
    
    @Override
    public String toString() {
        if(b < 0) {
            return a + " - " + -b + "i";
        }
        else return a + " + " + b + "i";
    }
}
public class J04018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            SoPhuc A = new SoPhuc(sc.nextInt(), sc.nextInt());
            SoPhuc B = new SoPhuc(sc.nextInt(), sc.nextInt());
            SoPhuc C = A.cong(B);
            C = C.nhan(A);
            SoPhuc D = A.cong(B);
            D = D.nhan(D);
            System.out.println(C + ", " + D);
        }
    }
}
