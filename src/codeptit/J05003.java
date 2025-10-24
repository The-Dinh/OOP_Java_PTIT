package codeptit;

import java.util.*;

class Student {
    private String ma, ten, lop, ns;
    private float gpa;
    private static int dem = 1;
    
    public Student(String ten, String lop, String ns, float gpa) {
        this.ma = "B20DCCN" + String.format("%03d", dem++);
        this.ten = ten;
        this.lop = lop;
        this.ns = ns;
        this.gpa = gpa;
    }
    
    public void chuanHoaNs() {
        String[] a = ns.split("/");
        String res = String.format("%02d/%02d/%04d", Integer.parseInt(a[0]), Integer.parseInt(a[1]), Integer.parseInt(a[2]));
        ns = res;
    }
    
    @Override 
    public String toString() {
        return ma + " " + ten + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
    }
}
public class J05003 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Student x = new Student(sc.nextLine(), sc.nextLine(), sc.nextLine(), Float.parseFloat(sc.nextLine()));
            x.chuanHoaNs();
            a.add(x);  
        }
        for(Student x : a) {
            System.out.println(x);
        }
    }
}
