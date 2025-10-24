package codeptit;

import java.util.*;

class PhanSo1 {
    private long tu, mau;

    public PhanSo1(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }
    
    public long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    
    public void rutGon() {
        long GCD = gcd(tu, mau);
        tu /= GCD;
        mau /= GCD;
    }
    
    public PhanSo1 congPhanSo(PhanSo1 A) {
        long mau = this.mau * A.mau;
        long tu = this.tu * A.mau + A.tu * this.mau;
        PhanSo1 res = new PhanSo1(tu, mau);
        res.rutGon();
        return res;
    }
    
    public PhanSo1 nhanPhanSo(PhanSo1 A) {
        PhanSo1 res = new PhanSo1(this.tu * A.tu, this.mau * A.mau);
        res.rutGon();
        return res;
    }
    
    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}

public class J04014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            PhanSo1 A = new PhanSo1(sc.nextLong(), sc.nextLong());
            PhanSo1 B = new PhanSo1(sc.nextLong(), sc.nextLong());
            PhanSo1 C = A.congPhanSo(B);
            C = C.nhanPhanSo(C);
            PhanSo1 D = A.nhanPhanSo(B).nhanPhanSo(C);
            System.out.println(C + " " + D);
        }
    }
}
