package codeptit;

import java.util.*;

class GiangVien {
    private String ma, ten, boMon;
    private static int dem = 1;

    public GiangVien(String ten, String boMon) {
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
        for(String x : a) {
            res += Character.toUpperCase(x.charAt(0));
        }
        boMon = res;
    }
    
    public String getMa() {
        return ma;
    }
 
    @Override
    public String toString() {
        return ma + " " + ten + " " + boMon;
    }   
}
public class J05025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<GiangVien> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            GiangVien x = new GiangVien(sc.nextLine(), sc.nextLine());
            x.chuanHoaBoMon();
            a.add(x);
        }
        Collections.sort(a, new Comparator<GiangVien>(){
            public int compare(GiangVien x, GiangVien y) {
                if(!x.getTen().equals(y.getTen())) {
                    return x.getTen().compareTo(y.getTen());
                }
                else return x.getMa().compareTo(y.getMa());
            }
        });
        for(GiangVien x : a) {
            System.out.println(x);
        }
    }
}
