package codeptit;

import java.util.*;
import java.io.*;

public class J07031 {
    public static boolean nt(int n) {
        if(n < 2) return false;
        for(int i=2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream sc1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream sc2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) sc1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) sc2.readObject();
        Set<Integer> set1 = new TreeSet<>(a);
        Set<Integer> set2 = new TreeSet<>(b);
        for (int i : set1)
            if (i < 1000000 - i && !set2.contains(i) && !set2.contains(1000000 - i) && nt(i) && set1.contains(1000000 - i) && nt(1000000 - i))
                System.out.println(i + " " + (1000000 - i));
    }   
}
