package codeptit;

import java.util.*;
import java.io.*;

public class J07022 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> a = new ArrayList<>();
        while(sc.hasNext()) {
            String s = sc.next();
            try {
                Integer.parseInt(s);
            }
            catch(Exception e) {
                a.add(s);
            }
        }
        Collections.sort(a);
        for(String x : a) {
            System.out.print(x + " ");
        }
    }
}
