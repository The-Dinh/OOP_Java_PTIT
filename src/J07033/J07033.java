package J07033;

import java.util.*;
import java.io.*;

class SinhVien {
    private String msv, hoTen, lop, email;

    public SinhVien(String msv, String hoTen, String lop, String email) {
        this.msv = msv;
        this.hoTen = hoTen;
        this.lop = lop;
        this.email = email;
        chuanHoaTen();
    }
    
    public void chuanHoaTen() {
        String[] a = hoTen.trim().toLowerCase().split("\\s+");
        String res = "";
        for(String x : a) {
            res += Character.toUpperCase(x.charAt(0));
            for(int i=1; i<x.length(); i++) {
                res += Character.toLowerCase(x.charAt(i));
            }
            res += " ";
        }
        hoTen = res.trim();
    }
    
    public String getMsv() {
        return msv;
    }
    
    @Override
    public String toString() {
        return msv + " " + hoTen + " " + lop + " " + email;
    }        
}
public class J07033 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            SinhVien x = new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        } 
        Collections.sort(a, new Comparator<SinhVien>(){
           @Override
           public int compare(SinhVien a, SinhVien b) {
                return a.getMsv().compareTo(b.getMsv());
           }
        });
        for(SinhVien x : a) {
            System.out.println(x);
        }
    }
}