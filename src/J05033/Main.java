package J05033;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Time> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Time t = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());
            a.add(t);
        } 
        Collections.sort(a);
        for(Time i : a) {
            System.out.println(i);
        }
    }
}
