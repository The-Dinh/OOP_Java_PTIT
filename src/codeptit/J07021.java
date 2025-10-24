package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class J07021 {
    public static String chuanHoaTen(String s) {
        String[] a = s.trim().toLowerCase().split("\\s+");
        String res = "";
        for(String x : a) {
            res += Character.toUpperCase(x.charAt(0));
            for(int i=1; i<x.length(); i++) {
                res += Character.toLowerCase(x.charAt(i));
            }
            res += " ";
        }
        return res;
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        while(true) {
            String s = sc.nextLine();
            if(s.equals("END")) {
                break;
            }
            s = chuanHoaTen(s);
            System.out.println(s);
        }
    }
}