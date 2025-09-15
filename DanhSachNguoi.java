
package Project;

import java.util.ArrayList;
import java.util.Scanner;


public class DanhSachNguoi {
    ArrayList <SinhVien> ds = new ArrayList<>();
    
    public void themSinhVien(SinhVien sv){
        ds.add(sv);
        
    }
    
    public void capNhatThongTin(){
        Scanner sc = new Scanner (System.in);
        System.out.println("Nhap ma sinh vien can cap nhat: ");
        int ma = sc.nextInt();
        for (SinhVien sv : ds){
            int maZ = sv.getMaSinhVien();
            if(ma == maZ){
                sv.update();
            }
        }
    }
    
    public void xoaDanhSach(){
        ds.clear();
    }
    
    public void timKiem(int ma){
        for (SinhVien sv : ds){
            if (ma == sv.getMaSinhVien()){
                System.out.println(sv);
            }
            else {
                System.out.println("Khong tim thay");
            }
        }
    }
    
    public void xuatDanhSach(){
        System.out.println("------DANH SACH-----");
        if (ds.isEmpty()){
            System.out.println("Danh sach trong");
        }
        else{
            for (SinhVien sv : ds){
                System.out.println(sv);
            }
        }
    }
    
    
    public void inSinhVienHocBong() {
        System.out.println("------ DANH SACH SINH VIEN DUOC HOC BONG ------");
        boolean found = false;

        for (SinhVien sv : ds) {
        if ("Pass".equalsIgnoreCase(sv.xetHocBong())) {
            System.out.println(sv);
            found = true;
        }
    }

        if (!found) {
            System.out.println("Không có sinh viên nào đạt học bổng!");
    }
}

    
}