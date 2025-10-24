package codeptit;

import java.util.*;

public class J03004 {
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
            for (String x : res) {
                System.out.print(chuanHoa(x) + " ");
            }
            System.out.println();
        }
    }
}
