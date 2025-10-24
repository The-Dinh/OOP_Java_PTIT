package codeptit;

import java.util.*;

class Student8 {
    private String ma, ten, lop, email;

    public Student8(String ma, String ten, String lop, String email) {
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

public class J05024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Student8> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            Student8 x = new Student8(
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine(),
                sc.nextLine()
            );
            a.add(x);
        }

        int t = Integer.parseInt(sc.nextLine());
        while (t-- > 0) {
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN NGANH " + s.toUpperCase() + ":");

            if (s.equals("Ke toan")) {
                for (Student8 x : a) {
                    if (x.getMa().contains("DCKT")) {
                        System.out.println(x);
                    }
                }
            } 
            else if (s.equals("Cong nghe thong tin")) {
                for (Student8 x : a) {
                    if (x.getMa().contains("DCCN") && x.getLop().charAt(0) != 'E') {
                        System.out.println(x);
                    }
                }
            } 
            else if (s.equals("An toan thong tin")) {
                for (Student8 x : a) {
                    if (x.getMa().contains("DCAT") && x.getLop().charAt(0) != 'E') {
                        System.out.println(x);
                    }
                }
            } 
            else if (s.equals("Vien thong")) {
                for (Student8 x : a) {
                    if (x.getMa().contains("DCVT")) {
                        System.out.println(x);
                    }
                }
            } 
            else { 
                for (Student8 x : a) {
                    if (x.getMa().contains("DCDT")) {
                        System.out.println(x);
                    }
                }
            }
        }
    }
}
