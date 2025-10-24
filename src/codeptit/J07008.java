package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class J07008 {
    static int n;
    static int[] a = new int[105];
    static int[] x = new int[105];
    static ArrayList<String> v = new ArrayList<>();

    static void in(int i) {
        StringBuilder sb = new StringBuilder();
        for (int j = 1; j <= i; j++) {
            sb.append(x[j]+ " ");
        }
        v.add(sb.toString().trim());
    }

    static void Try(int i, int bd) {
        for (int j = bd; j <= n; j++) {
            if (a[j] > x[i - 1]) {
                x[i] = a[j];
                if (i >= 2) in(i);
                Try(i + 1, j + 1);
            }
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DAYSO.in"));
        n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            a[i] = sc.nextInt();
        }
        Try(1, 1);
        Collections.sort(v);
        for (String s : v) {
            System.out.println(s);
        }
    }
}
