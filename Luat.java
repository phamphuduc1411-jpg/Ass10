
package Project;

import java.util.Scanner;


public class Luat extends SinhVien{

    public Luat() {
    }
    private float diemToeic;

    @Override
    public String xetHocBong() {
        if (getDiemToeic() >= 700 && getDiemTB() >= 9.0){
            return "Pass";
        }
        else return "Fail";
    }

    public float getDiemToeic() {
        return diemToeic;
    }

    public void setDiemToeic(float diemTinUD) {
        this.diemToeic = diemTinUD;
    }

    public Luat(float diemTinUD, int maSinhVien, String name, String khoa, float diemTB) {
        super(maSinhVien, name, khoa, diemTB);
        this.diemToeic = diemTinUD;
    }
    
    @Override
    public void nhapThongTin(){
        Scanner sc = new Scanner(System.in);    
        super.nhapThongTin();
        System.out.print("Nhap diemToeic: ");
        setDiemToeic(sc.nextFloat());
    }

    @Override
    public void update() {
        Scanner sc = new Scanner (System.in);
        System.out.print("Cap Nhat Name: ");
        setName(sc.nextLine());
        System.out.print("Cap nhat Khoa");
        setKhoa(sc.nextLine());
        System.out.print("Cap nhat DiemTB: ");
        setDiemTB(sc.nextFloat());
        System.out.print("Cap nhat diemToeic: ");
        setDiemToeic(sc.nextFloat());
    }
    
    @Override
    public String toString(){
        return super.toString() + " | " + "DiemTinUD: " + getDiemToeic(); 
    }
}