package codeptit;

import java.util.*;


class ThiSinh{
    private String ma, ten, ns;
    private float diem1, diem2, diem3, diemTong;
    private static int dem = 1;

    public ThiSinh(String ten, String ns, float diem1, float diem2, float diem3) {
        this.ten = ten;
        this.ns = ns;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
        this.diemTong = diem1 + diem2 + diem3;
        this.ma = String.valueOf(dem++);
    }

    public float getDiemTong() {
        return diemTong;
    }

    public String getMa() {
        return ma;
    }
        
    @Override
    public String toString() {
        return ma + " " + ten + " " + ns + " " + diemTong;
    }
}
public class J05009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<ThiSinh> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            ThiSinh x = new ThiSinh(sc.nextLine(), sc.nextLine(), Float.parseFloat(sc.nextLine()), Float.parseFloat(sc.nextLine()), Float.parseFloat(sc.nextLine()));
            a.add(x);
        }
        Collections.sort(a, new Comparator<ThiSinh>(){
            public int compare(ThiSinh x, ThiSinh y) {
                if(x.getDiemTong() != y.getDiemTong()) {
                    return Double.compare(y.getDiemTong(), x.getDiemTong());
                }
                else return x.getMa().compareTo(y.getMa());
            }
        });
        float maxx = 0;
        for(ThiSinh x : a) {
            if(x.getDiemTong() > maxx) {
                maxx = x.getDiemTong();
            }
        }
        for(ThiSinh x : a) {
            if(x.getDiemTong() == maxx) {
                System.out.println(x);
            }
        }
    }
}
