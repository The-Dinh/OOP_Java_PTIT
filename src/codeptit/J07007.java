package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

class WordSet {
    private Set<String> se;
    
    public WordSet(String s) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(s));
        se = new TreeSet<>();
        while(sc.hasNext()) {
            String a = sc.next().toLowerCase();
            se.add(a);
        }
    }
    
    @Override
    public String toString() {
        String s = "";
        for(String i : se) {
            s += i + "\n";
        }
        return s;
    }
}
public class J07007 {
    public static void main(String[] args) throws FileNotFoundException {
        WordSet ws = new WordSet("VANBAN.in");
        System.out.println(ws);
    }
}
