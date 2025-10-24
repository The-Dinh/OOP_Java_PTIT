
package codeptit;


import java.util.*;

public class J02012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        for(int i=0; i<n; i++) {
            a.add(sc.nextInt());
            System.out.print("Buoc " + i + ": ");
            Collections.sort(a);
            for(int x : a) {
                System.out.print(x + " ");
            }
            System.out.println();
        }
    }
}
