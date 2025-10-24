/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: vào ra file
**/

package vao_ra_file;

import java.io.*;
import java.util.*;

public class Test {
    private static final String FILE_NAME = "employees.txt";
    private static List<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        readFile(); 
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: 
                    System.out.print("Nhập code: ");
                    String code = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập lương: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();
                    employees.add(new Employee(code, name, salary));
                    System.out.println("Thêm nhân viên thành công!");
                    break;

                case 2: 
                    System.out.print("Nhập code nhân viên cần xóa: ");
                    String codeRemove = sc.nextLine();
                    employees.removeIf(emp -> emp.getCode().equalsIgnoreCase(codeRemove));
                    System.out.println("Đã xóa (nếu có).");
                    break;

                case 3: 
                    System.out.print("Nhập code nhân viên cần tăng lương: ");
                    String codePromote = sc.nextLine();
                    System.out.print("Nhập số tiền tăng: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    for (Employee emp : employees) {
                        if (emp.getCode().equalsIgnoreCase(codePromote)) {
                            emp.setSalary(emp.getSalary() + amount);
                            System.out.println("Đã tăng lương cho " + emp.getName());
                        }
                    }
                    break;

                case 4: 
                    if (employees.isEmpty()) {
                        System.out.println("Danh sách trống.");
                    } else {
                        System.out.println("Danh sách nhân viên:");
                        for (Employee emp : employees) {
                            System.out.println(emp);
                        }
                    }
                    break;

                case 5: 
                    writeFile();
                    break;

                case 6: 
                    System.out.println("Thoát chương trình...");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 6);

        sc.close();
    }

    private static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Thêm nhân viên");
        System.out.println("2. Xóa nhân viên");
        System.out.println("3. Tăng lương nhân viên");
        System.out.println("4. Liệt kê nhân viên");
        System.out.println("5. Lưu vào file");
        System.out.println("6. Thoát");
        System.out.print("Chọn: ");
    }

    private static void readFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String code = parts[0].trim();
                    String name = parts[1].trim();
                    double salary = Double.parseDouble(parts[2].trim());
                    employees.add(new Employee(code, name, salary));
                }
            }
            System.out.println("Đọc dữ liệu từ file thành công!");
        } catch (IOException e) {
            System.out.println("Không tìm thấy file, bắt đầu danh sách trống.");
        }
    }

    private static void writeFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                bw.write(emp.toString());
                bw.newLine();
            }
            System.out.println("Đã lưu dữ liệu vào file!");
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }
}

