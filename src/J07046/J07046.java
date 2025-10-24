package J07046;

import java.util.*;
import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;

class Customer {
    private String ma, ten, maPhong;
    private Date ngayDen, ngayDi;
    private Long soNgayLuuTru;
    public static int dem = 1;

    public Customer(String ten, String maPhong, Date ngayDen, Date ngayDi) {
        this.ten = ten;
        this.maPhong = maPhong;
        this.ngayDen = ngayDen;
        this.ngayDi = ngayDi;
        this.ma = "KH" + String.format("%02d", dem++);
        this.soNgayLuuTru = (ngayDi.getTime() - ngayDen.getTime()) / (24l * 60 * 60 * 1000);
    }

    public Long getSoNgayLuuTru() {
        return soNgayLuuTru;
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + maPhong + " " + soNgayLuuTru;
    }
}

public class J07046 {
    public static void main(String[] args) throws FileNotFoundException, ParseException{
        Scanner sc = new Scanner(new File("KHACH.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Customer> a = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        for(int i=0; i<n; i++) {
            Customer x = new Customer(sc.nextLine(), sc.nextLine(), sdf.parse(sc.nextLine()), sdf.parse(sc.nextLine()));
            a.add(x);
        }
        Collections.sort(a, new Comparator<Customer>(){
            public int compare(Customer a, Customer b) {
                return b.getSoNgayLuuTru().compareTo(a.getSoNgayLuuTru());
            }
        });
        for(Customer x : a) {
            System.out.println(x);
        }
    }
}
