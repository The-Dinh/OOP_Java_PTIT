package codeptit;

import java.util.*;
import java.io.*;

public class J07004 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        Map<Integer, Integer> mp = new TreeMap<>();
        while(sc.hasNextInt()) {
            int x = sc.nextInt();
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
