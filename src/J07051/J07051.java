package J07051;

import java.util.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

class KhachHang {
    private String id, name, roomId;
    private Date nhanPhong, traPhong;
    private long tienDv, donGia, thanhTien, soNgay;
    private static int cnt = 1;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public KhachHang(String name, String roomId, String nhanPhong, String traPhong, long tienDv) throws ParseException {
        this.id = "KH" + String.format("%02d", cnt++);
        this.name = name;
        chuanHoaTen();
        this.roomId = roomId;
        this.nhanPhong = sdf.parse(nhanPhong);
        this.traPhong = sdf.parse(traPhong);
        this.tienDv = tienDv;
        tinhNgay();
        tinhTien();
    }
    
    public void tinhNgay() {
        long cnt = traPhong.getTime() - nhanPhong.getTime();
        soNgay = cnt /(24 * 60 * 60 * 1000) + 1;
    }
    
    public void tinhTien() {
        switch(roomId.charAt(0)) {
            case '1':
                donGia = 25;
                break;
            case '2':
                donGia = 34;
                break;
            case '3':
                donGia = 50;
                break;
            case '4':
                donGia = 80;
                break;
        }
        thanhTien = soNgay * donGia + tienDv;
    }
    
    public void chuanHoaTen() {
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

    public long getThanhTien() {
        return thanhTien;
    }
    
    @Override 
    public String toString(){
        return id + " " + name + " " + roomId + " " + soNgay + " " + thanhTien;
    }
}
public class J07051 {
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<KhachHang> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            KhachHang x = new KhachHang(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), Long.parseLong(sc.nextLine()));
            a.add(x);
        }
        Collections.sort(a, new Comparator<KhachHang>(){
            public int compare(KhachHang a, KhachHang b) {
                return Long.compare(b.getThanhTien(), a.getThanhTien());
            }
        });
        for(KhachHang x : a) {
            System.out.println(x);
        }
    }
}
