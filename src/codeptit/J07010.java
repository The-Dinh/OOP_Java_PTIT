package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

class SinhVien3 {
    private String ten, lop, ns, ma;
    private float gpa;
    private static int cnt = 1;

    public SinhVien3(String ten, String lop, String ns, float gpa) {
        this.ten = ten;
        this.lop = lop;
        this.ns = ns;
        this.gpa = gpa;
        this.ma = "B20DCCN" + String.format("%03d", cnt++);
        chuanHoaNs();
    }
    
    public void chuanHoaNs() {
        String[] a = ns.split("/");
        String res = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
        ns = res;
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
    }
}
public class J07010 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SV.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien3> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            SinhVien3 sv = new SinhVien3(sc.nextLine(), sc.nextLine(), sc.nextLine(), Float.parseFloat(sc.nextLine()));
            a.add(sv);
        }
        for(SinhVien3 i : a) {
            System.out.println(i);
        }
    }
}
