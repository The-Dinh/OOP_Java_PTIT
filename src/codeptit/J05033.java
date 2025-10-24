package codeptit;

import java.util.*;

class Time implements Comparable<Time> {
    private int h, m, s;
    
    public Time(int h, int m, int s) {
        this.h = h;
        this.m = m;
        this.s = s;
    }
    
    @Override
    public int compareTo(Time t) {
        if(this.h != t.h) {
            return this.h - t.h;
        }
        else if(this.m != t.m) {
            return this.m - t.m;
        }
        else return this.s - t.s;
    }
    
    @Override 
    public String toString() {
        return h + " " + m + " " + s;
    }
}

public class J05033 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Time> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            Time t = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());
            a.add(t);
        }
        Collections.sort(a);
        for(Time t : a) {
            System.out.println(t);
        }
    }
}
