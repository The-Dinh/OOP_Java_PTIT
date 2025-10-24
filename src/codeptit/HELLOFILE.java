
package codeptit;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class HELLOFILE {
    public static void main(String[] args) throws FileNotFoundException{
            File file = new File("Hello.txt"); 
            Scanner sc = new Scanner(file, "UTF-8"); 

            while (sc.hasNextLine()) { 
                String line = sc.nextLine();
                System.out.println(line);
            }

            sc.close();
    } 
}
