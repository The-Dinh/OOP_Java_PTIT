package codeptit;

import java.util.*;
public class J03027 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        String s = sc.nextLine();
        for(char x : s.toCharArray()) {
            if(st.empty()) {
                st.push(x);
            }    
            else if(st.peek() == x) {
                st.pop();
            }
            else {
                st.push(x);
            }
        }
        if(st.empty()) {
            System.out.print("Empty String");
        }
        else {
            for(char x : st) {
                System.out.print(x);
            }
        }
    }
}
