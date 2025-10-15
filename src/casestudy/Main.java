package casestudy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner sc = new Scanner(System.in);
        int chon;

        do {
            // Hiển thị menu
            System.out.println("\n===== MENU QUẢN LÝ ĐIỆN THOẠI =====");
            System.out.println("1. Thêm điện thoại");
            System.out.println("2. Sửa điện thoại theo mã");
            System.out.println("3. Xoá điện thoại theo mã");
            System.out.println("4. Tìm điện thoại theo mã");
            System.out.println("5. Sắp xếp điện thoại theo giá");
            System.out.println("6. Hiển thị tất cả sản phẩm");
            System.out.println("7. Ghi danh sách ra file text");
            System.out.println("8. Đọc danh sách từ file text");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            chon = Integer.parseInt(sc.nextLine().trim());

            switch (chon) {
                case 1:
                    manager.themSanPham();
                    break;
                case 2:
                    manager.suaSanPham();
                    break;
                case 3:
                    manager.xoaSanPham();
                    break;
                case 4:
                    manager.timKiemSanPham();
                    break;
                case 5:
                    manager.sapXepTheoGia();
                    break;
                case 6:
                    manager.hienThiDanhSach();
                    break;
                case 7:
                    manager.ghiFile();
                    break;
                case 8:
                    manager.docFile();
                    break;
                case 0:
                    System.out.println("\nCảm ơn bạn đã sử dụng chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        } while (chon != 0);

        manager.dongScanner();
        sc.close();
    }
}
