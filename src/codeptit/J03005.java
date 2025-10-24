package codeptit;

import java.util.*;

public class J03005 {
        public static String chuanHoa(String s) {
            s = s.toLowerCase();
            s = Character.toUpperCase(s.charAt(0)) + s.substring(1);
            return s;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            sc.nextLine();
            while(t-- > 0) {
                String s = sc.nextLine();
                s = s.trim();
                s = s.replaceAll("\\s+", " ");
                String[] res = s.split(" ");
                int n = res.length;
                for (int i = 1; i<n; i++) {
                    System.out.print(chuanHoa(res[i]));
                    if(i != n-1) System.out.print(" ");
                }
                res[0] = res[0].toUpperCase();
                System.out.print(", " + res[0]);
                System.out.println();
            }
        }
}
