package codeptit;

import java.util.*;

class ThiSinh4013 {
    private String ma, ten, trangThai, kv;
    private double d1, d2, d3, d_ut = 0, tong;

    public ThiSinh4013(String ma, String ten, double d1, double d2, double d3) {
        this.ma = ma;
        this.ten = ten;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        tong = d1 * 2 + d2 + d3;

        kv = ma.substring(0, 3);
        if (kv.equals("KV1")) {
            d_ut = 0.5;
        } else if (kv.equals("KV2")) {
            d_ut = 1.0;
        } else if (kv.equals("KV3")) {
            d_ut = 2.5;
        }

        if (tong + d_ut >= 24) {
            trangThai = "TRUNG TUYEN";
        } else {
            trangThai = "TRUOT";
        }
    }

    @Override
    public String toString() {
        String res = String.format("%s %s ", ma, ten);
        if(d_ut == (int)d_ut) {
            res += String.format("%.0f ", d_ut);
        }
        else res += String.format("%.1f ", d_ut);
        
        if(tong == (int)tong) {
            res += String.format("%.0f ", tong);
        }
        else res += String.format("%.1f ", tong);
        res += trangThai;
        return res;
    }
}

public class J04013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ThiSinh4013 x = new ThiSinh4013(
            sc.nextLine(),
            sc.nextLine(),
            sc.nextDouble(),
            sc.nextDouble(),
            sc.nextDouble()
        );
        System.out.println(x);
    }
}
