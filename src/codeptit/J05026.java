package codeptit;

import java.util.*;

class GiangVien2 {
    private String ma, ten, boMon;
    private static int dem = 1;

    public GiangVien2(String ten, String boMon) {
        this.ten = ten;
        this.boMon = boMon;
        this.ma = "GV" + String.format("%02d", dem++);
    }

    public String getTen() {
        String[] a = ten.split(" ");
        return a[a.length - 1];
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

    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }
}

public class J05026 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<GiangVien2> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            GiangVien2 x = new GiangVien2(sc.nextLine(), sc.nextLine());
            x.chuanHoaBoMon();
            a.add(x);
        }

        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            String[] arr = s.split(" ");
            String res = "";
            for (String x : arr) {
                res += Character.toUpperCase(x.charAt(0));
            }
            s = res;
            System.out.println("DANH SACH GIANG VIEN BO MON " + s + ":");
            for (GiangVien2 x : a) {
                if (x.getBoMon().equals(s)) {
                    System.out.println(x);
                }
            }
        }
    }
}
