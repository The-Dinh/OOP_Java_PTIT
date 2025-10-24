package codeptit;

import java.io.*;
import java.util.*;

public class TaoFile {
    public static void main(String[] args) throws IOException {
        ArrayList<Integer> a = new ArrayList<>(Arrays.asList(227, 22643, 25583));
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("DATA1.in"));
        oos.writeObject(a);
        ArrayList<Integer> b = new ArrayList<>(Arrays.asList(999773, 977357, 974417));
        oos = new ObjectOutputStream(new FileOutputStream("DATA2.in"));
        oos.writeObject(b);
    }
}
