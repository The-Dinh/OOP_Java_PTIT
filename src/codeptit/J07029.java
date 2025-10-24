package codeptit;

import java.util.*;
import java.io.*;

public class J07029 {
    public static boolean nt(int n) {
        if(n < 2) return false;
        for(int i=2; i <= Math.sqrt(n); i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> a = (ArrayList<Integer>)ois.readObject();
        ArrayList<Integer> tmp = new ArrayList<>();
        int[] f = new int[1000005];
        for(int x : a) {
           if(nt(x)) {
               if(f[x] == 0) {
                   tmp.add(x);
               }
               f[x]++;
           }
        }
        Collections.sort(tmp, Collections.reverseOrder());
        for(int i=0; i<10; i++) {
            System.out.println(tmp.get(i) + " " + f[tmp.get(i)]);
        }
    }
}
