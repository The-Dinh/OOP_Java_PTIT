package codeptit;

import java.util.*;


class NhanVien {
    private String ma, ten, gt, ns, dc, mst, nk;
    private static int dem = 1;
    
    public NhanVien(String ten, String gt, String ns, String dc, String mst, String nk) {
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
        String res = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
        ns = res;
    }
    
    public void chuanHoaNk() {
        String[] a = nk.split("/");
        String res = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
        nk = res;
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + gt + " " + ns + " " + dc + " " + mst + " " + nk;
    }    
}
public class J05006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<NhanVien> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            NhanVien x = new NhanVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            x.chuanHoaNs();
            x.chuanHoaNk();
            a.add(x);
        }
        for(NhanVien x : a) {
            System.out.println(x);
        }
    }
}
