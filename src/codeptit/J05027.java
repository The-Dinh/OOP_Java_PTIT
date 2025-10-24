package codeptit;

import java.util.*;

class GiangVien3 {
    private String ma, ten, boMon;
    private static int dem = 1;

    public GiangVien3(String ten, String boMon) {
        this.ten = ten;
        this.boMon = boMon;
        this.ma = "GV" + String.format("%02d", dem++);
    }

    public void chuanHoaBoMon() {
        String[] a = boMon.split(" ");
        String res = "";
        for (String x : a) {
            res += Character.toUpperCase(x.charAt(0));
        }
        boMon = res;
    }

    public String getMa() {
        return ma;
    }

    public String getBoMon() {
        return boMon;
    }
    public String getTen() {
        return ten;
    }
    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }
}

public class J05027 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<GiangVien3> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            GiangVien3 x = new GiangVien3(sc.nextLine(), sc.nextLine());
            x.chuanHoaBoMon();
            a.add(x);
        }

        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH GIANG VIEN THEO TU KHOA " + s + ":");
            for(GiangVien3 x : a) {
                if(x.getTen().toLowerCase().contains(s.toLowerCase())) {
                    System.out.println(x);
                }
            }
        }
    }
}
