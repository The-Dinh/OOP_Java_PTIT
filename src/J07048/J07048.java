package J07048;

import java.util.*;
import java.io.*;

class SanPham {
    private String id, name;
    private int price, warrantyPeriod;
    
    public SanPham(String id, String name, int price, int warrantyPeriod) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.warrantyPeriod = warrantyPeriod;
    }
    
    public int getPrice(){
        return price;
    }
    public String getId() {
        return id;
    }
    
    @Override
    public String toString() {
        return id + " " + name + " " + price + " " + warrantyPeriod;
    }
}
public class J07048 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SanPham> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            SanPham x = new SanPham(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine()));
            a.add(x);
        }
        Collections.sort(a, new Comparator<SanPham>(){
            public int compare(SanPham a, SanPham b) {
                if(a.getPrice() != b.getPrice()) {
                    return b.getPrice() - a.getPrice();
                }
                else return a.getId().compareTo(b.getId());
            }
        });
        for(SanPham x : a) {
            System.out.println(x);
        }
    }
}
