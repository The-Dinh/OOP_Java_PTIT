package codeptit;

import java.util.*;
import java.io.*;

public class J07040 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("NHIPHAN.in"));
        Scanner sc = new Scanner(new File("VANBAN.in"));
        ArrayList<String> a = (ArrayList<String>) ois.readObject();
        ArrayList<String> b = new ArrayList<>();
        Set<String> set1 = new TreeSet<>();
        Set<String> set2 = new TreeSet<>();
        for(String x : a) {
            set1.addAll(Arrays.asList(x.trim().toLowerCase().split("\\s+")));
        }
        while(sc.hasNextLine()) {
            String s = sc.nextLine();
            b.addAll(Arrays.asList(s.trim().toLowerCase().split("\\s+")));
        }
        for(String x : b) {
            if(set1.contains(x) && !set2.contains(x)) {
                System.out.println(x);
                set2.add(x);
            }
        }
    }
}
