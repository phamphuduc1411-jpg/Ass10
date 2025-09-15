/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Project;

import java.util.Scanner;


public class KeToan extends SinhVien{
    private float diemTinUD;

    @Override
    public String xetHocBong() {
        if (getDiemTinUD() >= 9.5 && getDiemTB() >= 9.0){
            return "Pass";
        }
        else return "Fail";
    }

    public KeToan() {
    }

    public float getDiemTinUD() {
        return diemTinUD;
    }

    public void setDiemTinUD(float diemTinUD) {
        this.diemTinUD = diemTinUD;
    }

    public KeToan(float diemTinUD, int maSinhVien, String name, String khoa, float diemTB) {
        super(maSinhVien, name, khoa, diemTB);
        this.diemTinUD = diemTinUD;
    }
    
    @Override
    public void nhapThongTin(){
        Scanner sc = new Scanner(System.in);    
        super.nhapThongTin();
        System.out.print("Nhap diemTinUD: ");
        setDiemTinUD(sc.nextFloat());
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
        System.out.print("Cap nhat diemTinUD: ");
        setDiemTinUD(sc.nextFloat());
    }
    
    @Override
    public String toString(){
        return super.toString() + " | " + "DiemTinUD: " + getDiemTinUD(); 
    }
}