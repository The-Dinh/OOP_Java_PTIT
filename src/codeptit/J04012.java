package codeptit;

import java.util.*;

class NhanVien4012 {
    private String ma, ten, cv;
    private int luong, so_nc;
    private int luongThang, thuong, phuCap, thuNhap;

    public NhanVien4012(String ten, int luong, int so_nc, String cv) {
        this.ten = ten;
        this.luong = luong;
        this.so_nc = so_nc;
        this.cv = cv;
        this.ma = "NV01";
        this.luongThang = luong * so_nc;

        if (so_nc >= 25) {
            this.thuong = this.luongThang * 20 / 100;
        } else if (so_nc >= 22) {
            this.thuong = this.luongThang * 10 / 100;
        }

        if (this.cv.equals("GD")) {
            this.phuCap = 250000;
        } else if (this.cv.equals("PGD")) {
            this.phuCap = 200000;
        } else if (this.cv.equals("TP")) {
            this.phuCap = 180000;
        } else {
            this.phuCap = 150000;
        }

        this.thuNhap = this.luongThang + this.thuong + this.phuCap;
    }

    @Override
    public String toString() {
        return String.format(ma + " " + ten + " " + luongThang + " " + thuong + " " + phuCap + " " + thuNhap);
    }
}

public class J04012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NhanVien4012 x = new NhanVien4012(
            sc.nextLine(),
            Integer.parseInt(sc.nextLine()),
            Integer.parseInt(sc.nextLine()),
            sc.nextLine()
        );
        System.out.println(x);
    }
}
