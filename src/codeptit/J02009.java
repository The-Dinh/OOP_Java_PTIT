
package codeptit;

import java.util.*;

class Pair {
    public int t;
    public int d;
    
    void input(Scanner sc) {
        t = sc.nextInt();
        d = sc.nextInt();
    }
}

public class J02009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Pair> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Pair x = new Pair();
            x.input(sc);
            a.add(x);
        }
        Collections.sort(a, new Comparator<Pair>() {
           @Override
           public int compare(Pair a, Pair b) {
               if(a.t < b.t) return -1;
               else return 1;
           }
        });
        int s = 0;
        for(int i=0; i<n; i++) {
            if(s < a.get(i).t) {
                s = a.get(i).t;
            }
            s += a.get(i).d;
        }
        System.out.println(s);
    }
}
