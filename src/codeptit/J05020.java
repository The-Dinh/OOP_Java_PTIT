package codeptit;

import java.util.*;

class Student4 {
    private String ma, ten, lop, email;

    public Student4(String ma, String ten, String lop, String email) {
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

public class J05020 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student4> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Student4 x = new Student4(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine());
            a.add(x);
        }
        Collections.sort(a, new Comparator<Student4>() {
            public int compare(Student4 x, Student4 y) {
                if(!x.getLop().equals(y.getLop())) {
                    return x.getLop().compareTo(y.getLop());
                } else {
                    return x.getMa().compareTo(y.getMa());
                }
            }
        });
        for(Student4 x : a) {
            System.out.println(x);
        }
    }
}
