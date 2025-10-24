/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: Student Manager
**/

package try_catch;

public class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

