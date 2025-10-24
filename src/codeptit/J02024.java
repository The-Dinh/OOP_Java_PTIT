package codeptit;

import java.util.*;
public class J02024 {
    static int n;
    static int[] a;
    static int[] x;
    static ArrayList<ArrayList<Integer>> v;

    static void in(int i) {
        ArrayList<Integer> tmp = new ArrayList<>();
        for (int j = 1; j <= i; j++) {
            tmp.add(x[j]);
        }
        v.add(tmp);
    }

    static void Try(int i, int bd, int sum) {
        for (int j = bd; j <= n; j++) {
            x[i] = a[j];
            if ((sum + a[j]) % 2 == 1) {
                in(i);
            }
            Try(i + 1, j + 1, sum + a[j]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            n = sc.nextInt();
            a = new int[n + 1];
            x = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextInt();
            }

            // sort giảm dần
            Arrays.sort(a, 1, n + 1);
            for (int i = 1; i <= n / 2; i++) {
                int tmp = a[i];
                a[i] = a[n - i + 1];
                a[n - i + 1] = tmp;
            }

            v = new ArrayList<>();
            Try(1, 1, 0);

            // sort từ điển theo mảng đã giảm dần
            v.sort((o1, o2) -> {
                int m = Math.min(o1.size(), o2.size());
                for (int i = 0; i < m; i++) {
                    if (!o1.get(i).equals(o2.get(i))) {
                        return o2.get(i) - o1.get(i); // so sánh giảm dần
                    }
                }
                return o1.size() - o2.size();
            });

            for (ArrayList<Integer> subset : v) {
                for (int val : subset) {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
        }
    }
}
