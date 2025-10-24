/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: antiqueShop
**/

package antiqueShop;

import java.util.*;


public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Shop shop = new Shop();

        while (true) {
            System.out.println("\n===== ANTIQUE SHOP MENU =====");
            System.out.println("1. Add Vase");
            System.out.println("2. Add Statue");
            System.out.println("3. Add Painting");
            System.out.println("4. Display all items");
            System.out.println("5. Search item");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Material: ");
                    String material = sc.nextLine();
                    shop.addItem(new Vase(id, name, price, material));
                    break;
                }
                case 2: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Weight: ");
                    double weight = sc.nextDouble();
                    sc.nextLine();
                    shop.addItem(new Statue(id, name, price, weight));
                    break;
                }
                case 3: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter Style: ");
                    String style = sc.nextLine();
                    shop.addItem(new Painting(id, name, price, style));
                    break;
                }
                case 4:
                    shop.displayItems();
                    break;
                case 5: {
                    System.out.print("Enter ID or Name to search: ");
                    String keyword = sc.nextLine();
                    Item found = shop.searchItem(keyword);
                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Item not found!");
                    }
                    break;
                }
                case 0:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
