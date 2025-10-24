package codeptit;

import java.util.*;

class NhanVien2 {
    private String ma, ten, gt, ns, dc, mst, nk;
    private static int dem = 1;
    
    public NhanVien2(String ten, String gt, String ns, String dc, String mst, String nk) {
        this.ten = ten;
        this.gt = gt;
        this.ns = ns;
        this.dc = dc;
        this.mst = mst;
        this.nk = nk;
        this.ma = String.format("%05d", dem++);
    }
    
    public void chuanHoaNs() {
        String[] a = ns.split("/");
        ns = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
    }
    
    public void chuanHoaNk() {
        String[] a = nk.split("/");
        nk = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
    }
    
    public String getNs() {
        String[] a = ns.split("/");
        return a[2] + " " + a[1] + " " + a[0]; // YYYY MM DD để dễ so sánh
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + gt + " " + ns + " " + dc + " " + mst + " " + nk;
    }    
}

public class J05007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<NhanVien2> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            NhanVien2 x = new NhanVien2(
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine()
            );
            x.chuanHoaNs();
            x.chuanHoaNk();
            a.add(x);
        }
        
        Collections.sort(a, new Comparator<NhanVien2>() {
            public int compare(NhanVien2 x, NhanVien2 y) {
                return x.getNs().compareTo(y.getNs());
            }
        });
        
        for (NhanVien2 x : a) {
            System.out.println(x);
        }
    }
}
