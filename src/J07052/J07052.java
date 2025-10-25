package J07052;

import java.util.*;
import java.io.*;

class ThiSinh {
    private String id, name, khuVuc, status;
    private double d1, d2, d3, tongDiem, d_ut;

    public ThiSinh(String id, String name, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        chuanHoaTen();
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
        this.khuVuc = id.substring(0, 3);
        tinhDiemUt();
        this.tongDiem = d1 * 2 + d2 + d3 + d_ut;
    }
    
    public void tinhDiemUt() {
        if(khuVuc.equals("KV1")) {
            d_ut = 0.5;
        }
        else if(khuVuc.equals("KV2")) {
            d_ut = 1.0;
        }
        else d_ut = 2.5;
    }
    public void chuanHoaTen(){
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

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTongDiem() {
        return tongDiem;
    }

    public String getId() {
        return id;
    }
    
    public String getD() {
        if(tongDiem == (int)tongDiem) {
            return Integer.toString((int)tongDiem);
        }
        return Double.toString(tongDiem);
    }
    
    public String getD_ut() {
        if(d_ut == (int)d_ut) {
            return Integer.toString((int)d_ut);
        }
        return Double.toString(d_ut);
    }
    @Override
    public String toString() {
        return id + " " + name + " " + getD_ut() + " " + getD() + " " + status;
    }
}
public class J07052 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<ThiSinh> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            ThiSinh x = new ThiSinh(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            a.add(x);
        }
        int chiTieu = Integer.parseInt(sc.nextLine());
        Collections.sort(a, new Comparator<ThiSinh>(){
            public int compare(ThiSinh a, ThiSinh b) {
                if(a.getTongDiem() != b.getTongDiem()) {
                    return Double.compare(b.getTongDiem(), a.getTongDiem());
                }
                else return a.getId().compareTo(b.getId());
            }
        });
        if(chiTieu > a.size()) {
            chiTieu = a.size();
        }
        double diemChuan = a.get(chiTieu - 1).getTongDiem();
        System.out.printf("%.1f\n", diemChuan);
        for(ThiSinh x : a) {
            if(x.getTongDiem() >= diemChuan) {
                x.setStatus("TRUNG TUYEN");
            }
            else x.setStatus("TRUOT");
            System.out.println(x);
        }
    }
}