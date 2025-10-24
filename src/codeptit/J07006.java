package codeptit;

import java.util.*;
import java.io.*;

public class J07006 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"));
        Map<Integer, Integer> mp = new TreeMap<>();
        List<Integer> a = (ArrayList<Integer>)ois.readObject();
        for(int x : a) {
            if(mp.get(x) == null) {
                mp.put(x, 1);
            }
            else {
                mp.put(x, mp.get(x) + 1);
            }
        }
        for(Map.Entry<Integer, Integer> x : mp.entrySet()) {
            System.out.println(x.getKey() + " " + x.getValue());
        }
    }
}
