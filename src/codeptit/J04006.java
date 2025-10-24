package codeptit;

import java.util.*;

class SinhVien2 {
    private String name, lop, ns;
    private float gpa;
    private String ma = "B20DCCN001";
    
    public SinhVien2(String name, String lop, String ns, float gpa) {
        this.name = name;
        this.lop = lop;
        this.ns = ns;
        this.gpa = gpa;
    }
    
    public void chuanHoaNs() {
       StringBuilder sb = new StringBuilder(ns);
       if(sb.charAt(1) == '/') {
           sb.insert(0, '0');
       }
       if(sb.charAt(4) == '/') {
           sb.insert(3,'0');
       }
       ns = sb.toString();
    }
    @Override
    public String toString() {
        chuanHoaNs();
        return ma + " " + name + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
    }
}
public class J04006{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String lop = sc.nextLine();
        String ns = sc.nextLine();
        float gpa = sc.nextFloat();
        SinhVien2 sv = new SinhVien2(name, lop , ns, gpa);
        System.out.println(sv);
    }
}
