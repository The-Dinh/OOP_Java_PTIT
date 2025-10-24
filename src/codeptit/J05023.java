package codeptit;

import java.util.*;

class Student7 {
    private String ma, ten, lop, email;

    public Student7(String ma, String ten, String lop, String email) {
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
    
    public String getKhoa() {
        return lop.substring(1, 3);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + email;
    }
}

public class J05023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student7> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Student7 x = new Student7(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        }
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN KHOA " + s + ":");
            for(Student7 x : a) {
                if(x.getKhoa().equals(s.substring(2))) {
                    System.out.println(x);
                }
            }
        }
    }
}
