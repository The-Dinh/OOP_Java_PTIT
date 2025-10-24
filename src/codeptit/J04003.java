package codeptit;

import java.util.*;

class PhanSo {
    private long tu;
    private long mau;
    public PhanSo(){
        
    }

    public PhanSo(long tu, long mau) {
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
    @Override
    public String toString(){
        long n = gcd(tu, mau);
        tu /= n;
        mau /= n;
        return tu + "/" + mau;
    }
}
public class J04003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        PhanSo phanso = new PhanSo(a, b);
        System.out.println(phanso);
    }
}
