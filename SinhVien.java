
package Project;

import java.util.Scanner;


public abstract class SinhVien {
    private int maSinhVien;
    private String name;
    private String khoa;
    private float diemTB;

    public SinhVien(int maSinhVien, String name, String khoa, float diemTB) {
        this.maSinhVien = maSinhVien;
        this.name = name;
        this.khoa = khoa;
        this.diemTB = diemTB;
    }
    
    public SinhVien() {
        this.maSinhVien = 0;
        this.name = "";
        this.khoa = "";
        this.diemTB = 0;
    }

    public int getMaSinhVien() {
        return maSinhVien;
    }

    public void setMaSinhVien(int maSinhVien) {
        this.maSinhVien = maSinhVien;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKhoa() {
        return khoa;
    }

    public void setKhoa(String khoa) {
        this.khoa = khoa;
    }

    public float getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(float diemTB) {
        this.diemTB = diemTB;
    }
    
    public void nhapThongTin(){
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap ma sinh vien: ");
        setMaSinhVien(sc.nextInt());
        System.out.print("Nhap name: ");
        setName(sc.nextLine());
        System.out.print("Nhap khoa: ");
        setKhoa(sc.nextLine());
        System.out.print("Nhap diem Trung Binh: ");
        setDiemTB(sc.nextFloat());
    }
    
    public abstract String xetHocBong();
    
    public String toString(){
        return "Ma SV: " + getMaSinhVien() + " | " + "Name: " + getName() + " | " + "Khoa: " + getKhoa() + " | " + "Diem TB: " + getDiemTB(); 
    }
    
    public abstract void update();
}