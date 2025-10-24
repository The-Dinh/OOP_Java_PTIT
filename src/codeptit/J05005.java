package codeptit;

import java.util.*;

class Student3 {
    private String ma, ten, lop, ns;
    private float gpa;
    private static int dem = 1;
    
    public Student3(String ten, String lop, String ns, float gpa) {
        this.ma = "B20DCCN" + String.format("%03d", dem++);
        this.ten = ten;
        this.lop = lop;
        this.ns = ns;
        this.gpa = gpa;
    }
    
    public void chuanHoaTen() {
        String[] a = ten.trim().toLowerCase().split("\\s+");
        String res = "";
        for (String x : a) {
            res += Character.toUpperCase(x.charAt(0));
            for (int i = 1; i < x.length(); i++) {
                res += x.charAt(i);
            }
            res += " ";
        }
        ten = res.trim();
    }
    
    public void chuanHoaNs() {
        String[] a = ns.split("/");
        String res = String.format("%02d/%02d/%04d",
                Integer.parseInt(a[0]),
                Integer.parseInt(a[1]),
                Integer.parseInt(a[2]));
        ns = res;
    }
    
    public float getGpa() {
        return gpa;
    }
    
    @Override 
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
    }
}

public class J05005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student3> a = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            Student3 x = new Student3(
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine(),
                Float.parseFloat(sc.nextLine())
            );
            x.chuanHoaNs();
            x.chuanHoaTen();
            a.add(x);
        }
        Collections.sort(a, new Comparator<Student3>() {
            public int compare(Student3 x, Student3 y) {
                return Double.compare(y.getGpa(), x.getGpa());
            }
        });
        for (Student3 x : a) {
            System.out.println(x);
        }
    }
}
