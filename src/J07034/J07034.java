package J07034;

import java.util.*;
import java.io.*;

class MonHoc {
    private String maMon, tenMon;
    private int soTinChi;    

    public MonHoc(String maMon, String tenMon, int soTinChi) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
    }
    
    public String getTenMon() {
        return tenMon;
    }
    
    @Override 
    public String toString() {
        return maMon + " " + tenMon + " " + soTinChi;
    }
}
public class J07034 {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MonHoc> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            MonHoc x = new MonHoc(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()));    
            a.add(x);
        }
        Collections.sort(a, new Comparator<MonHoc>(){
            public int compare(MonHoc a, MonHoc b) {
                return a.getTenMon().compareTo(b.getTenMon());
            }
        });
        for(MonHoc x : a) {
            System.out.println(x);
        }
    }
}
