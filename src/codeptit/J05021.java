package codeptit;

import java.util.*;

class Student5 {
    private String ma, ten, lop, email;

    public Student5(String ma, String ten, String lop, String email) {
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

public class J05021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student5> a = new ArrayList<>();
        while(sc.hasNextLine()) {
            String ma = sc.nextLine();
            Student5 x = new Student5( ma, sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        }
        Collections.sort(a, new Comparator<Student5>() {
            public int compare(Student5 x, Student5 y) {          
                return x.getMa().compareTo(y.getMa());
            }
        });
        for(Student5 x : a) {
            System.out.println(x);
        }
    }
}
