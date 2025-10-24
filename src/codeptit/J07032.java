package codeptit;

import java.util.*;
import java.io.*;

public class J07032 {
    public static boolean check(int n)
    {
        String s = Integer.toString(n);
        if (s.length() == 1 || s.length() % 2 == 0)
            return false;
        for (int i = 0; i <= s.length() / 2; ++i)
        {
            if (s.charAt(i) % 2 == 0)
                return false;
            if (s.charAt(i) != s.charAt(s.length() - i - 1))
                return false;
        }
        return true;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>)ois1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>)ois2.readObject();
        Set<Integer> set1 = new TreeSet<>(a);
        Set<Integer> set2 = new TreeSet<>(b);
        
        ArrayList<Integer> tmp = new ArrayList<>();
        for(int x : set1) {
            if(set2.contains(x) && check(x)) {
                tmp.add(x);
            }
            if(tmp.size() == 10) {
                break;
            }
        }
        for(int x : tmp){
            System.out.println(x + " " + (Collections.frequency(a, x) + Collections.frequency(b, x)));
        }
    }
}
