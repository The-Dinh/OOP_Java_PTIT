package J07050;

import java.util.*;
import java.io.*;

class MatHang {
    private String id, name, group;
    private double giaMua, giaBan, profit;
    private static int cnt = 1;

    public MatHang(String name, String group, double giaMua, double giaBan) {
        this.id = "MH" + String.format("%02d", cnt++);
        this.name = name;
        this.group = group;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
        this.profit = giaBan - giaMua;
    }
    
    public double getProfit() {
        return profit;
    }
    
    @Override
    public String toString() {
        return id + " " + name + " " + group + " " + String.format("%.2f", profit);
    }
}
public class J07050 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATHANG.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MatHang> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            MatHang x = new MatHang(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()));
            a.add(x);
        }
        Collections.sort(a, new Comparator<MatHang>(){
            public int compare(MatHang a, MatHang b) {
                return Double.compare(b.getProfit(), a.getProfit());
            }
        });
        for(MatHang x : a) {
            System.out.println(x);
        }
    }
}
