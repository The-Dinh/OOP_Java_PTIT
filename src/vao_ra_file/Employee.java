/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: vào ra file
**/

package vao_ra_file;

public class Employee {
    private String code;
    private String name;
    private double salary;

    public Employee(String code, String name, double salary) {
        this.code = code;
        this.name = name;
        this.salary = salary;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return code + "," + name + "," + salary;
    }
}

