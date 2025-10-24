/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package abc;

import java.util.*;
        
public class set {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] a = new int[n];
        HashSet<Integer> b = new HashSet<>();

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            b.add(sc.nextInt());
        }

        for (int x : a) {
            if (b.contains(x)) System.out.print("28tech ");
            else System.out.print("29tech ");
        }
    }
}
