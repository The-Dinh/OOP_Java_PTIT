package codeptit;

import java.util.*;
import java.io.*;

public class J07030 {
    public static boolean nt(int n) {
        if(n < 2) return false;
        for(int i=2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"));
        Set<Integer> list1 = new TreeSet<>((ArrayList)ois.readObject());
        ois = new ObjectInputStream(new FileInputStream("DATA2.in"));
        Set<Integer> list2 = new TreeSet<>((ArrayList)ois.readObject());
        for(Integer x : list1) {
            if(x < 1000000 - x && nt(x) && list2.contains(1000000 - x) && nt(1000000 - x)) {
                System.out.println(x + " " + (1000000 - x));
            }
        }
    }
}
