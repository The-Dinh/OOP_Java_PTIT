
package abc;

import java.util.*;
public class exception {
    public static void main(String[] args) {
        System.out.println("Two");
        int value = 10 / 2;
        System.out.println("One");
        try {
            value = 10 / 0; // lỗi chia cho 0
        } catch (ArithmeticException e) {
            System.out.println(e);
        }
        System.out.println("Let's go!");
    }
}
