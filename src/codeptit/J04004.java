package codeptit;

import java.util.*;

class PhanSo2 {
    private long tu;
    private long mau;
    public PhanSo2(){
        
    }
    public PhanSo2(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }
    public void setTu(long tu) {
        this.tu = tu;
    }
    public void setMau(long mau) {
        this.mau = mau;
    }
    public long getTu(){
        return tu;
    }
    public long getMau(){
        return mau;
    }
    public long gcd(long tu, long mau) {
        if(mau == 0) return tu;
        return gcd(mau, tu % mau);
    }
    public PhanSo2 rutGon() {
        long n = gcd(tu, mau);
        tu /= n;
        mau /= n;
        return new PhanSo2(tu, mau);
    }
    public PhanSo2 cong(PhanSo2 b) {
        long newTu = tu * b.mau + b.tu * mau;
        long newMau = mau * b.mau;
        return new PhanSo2(newTu, newMau);
    }
    @Override
    public String toString(){
        return tu + "/" + mau;
    }
}
public class J04004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        PhanSo2 p = new PhanSo2(a, b);
        long c = sc.nextLong();
        long d = sc.nextLong();
        PhanSo2 q = new PhanSo2(c, d);
        
        PhanSo2 ans = p.cong(q).rutGon();
        System.out.println(ans);
    }
}
