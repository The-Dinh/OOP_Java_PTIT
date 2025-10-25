package J07053;

import java.util.*;
import java.io.*;
import static java.lang.Math.round;

class XetTuyen {
    private static int cnt = 1;
    private String name, dob, id, xepLoai;
    private int tuoi;
    private double d1, d2, d;

    public XetTuyen(String name, String dob, double d1, double d2) {
        this.id = "PH" + String.format("%02d", cnt++);
        this.name = name;
        chuanHoaTen();
        this.dob = dob;
        chuanHoaNs();
        tuoi = 2021 - Integer.parseInt(dob.substring(dob.length() - 4));
        this.d1 = d1;
        this.d2 = d2;
        this.d = (d1 + d2)/2;
        if (d1 >= 8 && d2 >= 8) {
            d += 1;
        } else if (d1 >= 7.5 && d2 >= 7.5) {
            d += 0.5;
        }
        d = round(d);
        if (d > 10) d = 10;            
        if (d < 5) {
            xepLoai = "Truot";
        } else if (d < 7) {
            xepLoai = "Trung binh";
        } else if (d == 7) {
            xepLoai = "Kha";
        } else if (d == 8) {
            xepLoai = "Gioi";
        } else {
            xepLoai = "Xuat sac";
        }
        
    }
    
    public void chuanHoaTen() {
        String[] a = name.trim().toLowerCase().split("\\s+");
        String res = "";
        for(String x : a) {
            res += Character.toUpperCase(x.charAt(0));
            for(int i=1; i<x.length(); i++) {
                res += Character.toLowerCase(x.charAt(i));
            }
            res += " ";
        }
        name = res.trim();
    }
    public void chuanHoaNs(){
        String[] a = dob.split("/");
        String res = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]),Integer.parseInt(a[2]));
        dob = res;
    }
    
    public String getD() {
        if(d == (int) d) {
            return Integer.toString((int)d);
        }
        else return Double.toString(d);
    }
    
    @Override
    public String toString() {
        return id + " " + name + " " + tuoi + " " + getD() + " " + xepLoai;
    }
}
public class J07053 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<XetTuyen> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            XetTuyen x = new XetTuyen(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            a.add(x);
        }
        for(XetTuyen x : a) {
            System.out.println(x);
        }
    }
}
