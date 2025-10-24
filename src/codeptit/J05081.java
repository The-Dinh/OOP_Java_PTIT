package codeptit;

import java.util.*;

class Product implements Comparable<Product> {
    private static int num = 1;
    private String ma, ten, dv;
    private int giaMua, giaBan, loiNhuan;

    public Product(String ten, String dv, int giaMua, int giaBan) {
        this.ma = "MH" + String.format("%03d", num++);
        this.ten = ten;
        this.dv = dv;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
        this.loiNhuan = giaBan - giaMua;
    }
    
    @Override
    public int compareTo(Product t) {
        if(this.loiNhuan != t.loiNhuan) {
            return t.loiNhuan - this.loiNhuan;
        }
        else return this.ma.compareTo(t.ma);
    }
    
    @Override 
    public String toString() {
        return ma + " " + ten + " " + dv + " " + giaMua + " " + giaBan + " " + loiNhuan;
    } 
    
}
public class J05081 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        List<Product> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Product t = new Product(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
            a.add(t);
        }
        Collections.sort(a);
        for(Product t : a) {
            System.out.println(t);
        }
    }
}
