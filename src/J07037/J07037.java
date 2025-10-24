package J07037;

import java.util.*;
import java.io.*;

class DoanhNghiep {
    private String ma, ten, soSinhVien;
    
    public DoanhNghiep(String ma, String ten, String soSinhVien) {
        this.ma = ma;
        this.ten = ten;
        this.soSinhVien = soSinhVien;
    }
    
    public String getMa() {
        return ma;
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + soSinhVien;
    }
}

public class J07037 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DN.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<DoanhNghiep> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            DoanhNghiep x = new DoanhNghiep(sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        }
        Collections.sort(a, new Comparator<DoanhNghiep>() {
            public int compare(DoanhNghiep a, DoanhNghiep b) {
                return a.getMa().compareTo(b.getMa());
            }
        });
        for(DoanhNghiep x : a) {
            System.out.println(x);
        }
    }
}
