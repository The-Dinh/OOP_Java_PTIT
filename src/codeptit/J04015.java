package codeptit;

import java.util.*;

class GiaoVien {
    private String ma, ten;
    private int luongCb, heSo, phuCap;
    
    public GiaoVien(String ma, String ten, int luongCb) {
        this.ma = ma;
        this.ten = ten;
        this.luongCb = luongCb;
    }
    public int getSalary() {
        heSo = Integer.parseInt(ma.substring(2));
        if(ma.substring(0, 2).equals("HT")) {
            phuCap = 2000000;
        } 
        else if(ma.substring(0, 2).equals("HP")) {
            phuCap = 900000;
        }
        else phuCap = 500000;
        return luongCb * heSo + phuCap;
    }
    
    @Override 
    public String toString() {
        int salary = getSalary();
        return ma + " " + ten + " " + heSo + " " + phuCap + " " + salary;
    }
}
public class J04015 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GiaoVien gv = new GiaoVien(sc.nextLine(), sc.nextLine(), sc.nextInt());
        System.out.println(gv);
    }
}
