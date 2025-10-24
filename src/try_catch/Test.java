/**
MSV: B23DCCN158
Họ và tên: Phạm Gia Thế Định
Bài tập: Student Manager
**/

package try_catch;

public class Test {
    public static void main(String[] args) {
        Student st = null;
        try {
            st.display();
        } catch (NullPointerException e) {
            System.out.println("Lỗi: Đối tượng Student chưa được khởi tạo!");
        } finally {
            System.out.println("Khối finally luôn chạy.");
        }

        System.out.println("Kết thúc chương trình.");
    }
}
