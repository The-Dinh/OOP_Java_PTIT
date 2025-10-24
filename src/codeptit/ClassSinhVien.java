
package codeptit;

class SinhVien{
    public String ms, ten, ngaysinh;
        
    public SinhVien(String ms, String ten, String ngaysinh) {
        this.ms = ms;
        this.ten = ten;
        this.ngaysinh = ngaysinh;
    }
    public void show() {
        System.out.println(ms + " " + ten + " " + ngaysinh);
    }    
}
public class ClassSinhVien {
    static SinhVien a;
    public static void main(String[] args) {
        a = new SinhVien("B23DCCN001", "Nguyen Van A", "02122005");
        a.show();
    }
}
