package codeptit;

import java.util.*;

class Student6 {
    private String ma, ten, lop, email;

    public Student6(String ma, String ten, String lop, String email) {
        this.ma = ma;
        this.ten = ten;
        this.lop = lop;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public String getLop() {
        return lop;
    }
    
    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + email;
    }
}

public class J05022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student6> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Student6 x = new Student6(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        }
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN LOP " + s + ":");
            for(Student6 x : a) {
                if(x.getLop().equals(s)) {
                    System.out.println(x);
                }
            }
        }
    }
}
