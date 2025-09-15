
package Project;

import java.util.Scanner;


public class Processor {
    public static void main(String[] args) {
        DanhSachNguoi ds = new DanhSachNguoi();
        Scanner sc = new Scanner(System.in);
        
        int n;
        do{
            System.out.println("1.Them sinh vie");
            System.out.println("2.Xuat danh sach");
            System.out.println("3.Xoa danh sach");
            System.out.println("4.Cap nhat thong tin");
            System.out.println("5.Tim kiem theo ma");
            System.out.println("6.In ra sinh vien hoc bong");
            System.out.println("7.Xoa sinh vien hoc luc yeu");
            System.out.println("Nhap khac cac lua chon -> Stop");
            n = sc.nextInt();
            if (n == 1){
                System.out.println("Nhap loai sinh vien: (1.Luat, 2. Ke Toan)");
                int chon = sc.nextInt();
                if (chon == 1){
                    Luat l = new Luat();
                    l.nhapThongTin();
                    ds.themSinhVien(l);
                }
                else if (chon == 2){
                    KeToan k = new KeToan();
                    k.nhapThongTin();
                    ds.themSinhVien(k);
                }
            }
            else if (n == 2){
                ds.xuatDanhSach();
            }
            else if (n == 3){
                ds.xoaDanhSach();
            }
            else if (n == 4){
                ds.capNhatThongTin();
            }
            else if (n == 5){
                System.out.println("Nhap ma sinh vien can tim: ");
                int ma = sc.nextInt();
                ds.timKiem(ma);
            }
            else if (n == 6){
                ds.inSinhVienHocBong();
            }
            else if (n == 7){
                ds.xoaSinhVienYeu();
            }
            else {
                System.out.println("Stop!!!");
                break;
            }
        }while(n != 0);
    }
}