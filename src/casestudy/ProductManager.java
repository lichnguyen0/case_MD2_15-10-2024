package casestudy;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductManager {
    private ArrayList<Product> danhSachSP;
    private Scanner sc;
    private final String FILE_NAME = "data/products.txt";

    public ProductManager() {
        danhSachSP = new ArrayList<>();
        sc = new Scanner(System.in);
        docFile();
    }

    // Phương thức validate và chuẩn hóa mã sản phẩm
    private String validateMaSP(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }

        // Chuyển thành chữ hoa và loại bỏ khoảng trắng
        String maSP = input.trim().toUpperCase();

        // Kiểm tra format: MS + 3 chữ số
        if (!maSP.matches("MS\\d{3}")) {
            return null;
        }

        return maSP;
    }

    // chuẩn hóa tên viết hoa chữ cái đầu mỗi từ
    private String chuyenDoiTenSangChuHoa(String input) {
        if (input == null || input.trim().isEmpty()) {
            return input;
        }

        // Tách các từ bằng khoảng trắng, loại bỏ khoảng trắng thừa
        String[] words = input.trim().toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                // Viết hoa chữ cái đầu, các chữ còn lại viết thường
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }

        // Loại bỏ khoảng trắng cuối cùng
        return result.toString().trim();
    }

    // Thêm sản phẩm
    public void themSanPham() {
        System.out.println("\n=== THÊM SẢN PHẨM MỚI ===");

        String maSP = null;
        boolean hopLe = false;

        while (!hopLe) {
            System.out.print("Nhập mã sản phẩm (MSxxx, ví dụ: MS001): "); // bắt đầu bằng MSxxx sau đó  là 3 số.
            String input = sc.nextLine().trim();

            maSP = validateMaSP(input);

            if (maSP == null) {
                System.out.println("Lỗi: Mã sản phẩm phải có định dạng MSxxx (MS + 3 chữ số)!");
                System.out.println("Ví dụ: MS001, MS123, ms999");
                continue;
            }

            // Kiểm tra trùng mã
            if (timSanPham(maSP) != null) {
                System.out.println("Lỗi: Mã sản phẩm " + maSP + " đã tồn tại!");
                continue;
            }

            hopLe = true;
        }

        System.out.print("Nhập tên sản phẩm: ");
        String tenSP = chuyenDoiTenSangChuHoa(sc.nextLine());

        double giaSP = 0;
        hopLe = false;
        while (!hopLe) {
            try {
                System.out.print("Nhập giá sản phẩm: ");
                giaSP = Double.parseDouble(sc.nextLine().trim());
                if (giaSP < 0) {
                    System.out.println("Giá phải là số dương!");
                } else {
                    hopLe = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ!");
            }
        }

        int soluongSP = 0;
        hopLe = false;
        while (!hopLe) {
            try {
                System.out.print("Nhập số lượng: ");
                soluongSP = Integer.parseInt(sc.nextLine().trim());
                if (soluongSP < 0) {
                    System.out.println("Số lượng phải là số dương!");
                } else {
                    hopLe = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ!");
            }
        }

        System.out.print("Nhập hãng sản xuất: ");
        String hangSX = chuyenDoiTenSangChuHoa(sc.nextLine());

        Product sp = new Product(maSP, tenSP, giaSP, soluongSP, hangSX);
        danhSachSP.add(sp);
        ghiFile();
        System.out.println("Thêm sản phẩm thành công với mã: " + maSP);
    }

    // Sửa sản phẩm
    public void suaSanPham() {
        System.out.println("\n=== SỬA SẢN PHẨM ===");
        System.out.print("Nhập mã sản phẩm cần sửa (MSxxx): ");
        String input = sc.nextLine().trim();

        String maSP = validateMaSP(input);

        if (maSP == null) {
            System.out.println("Lỗi: Mã sản phẩm không đúng định dạng MSxxx!");
            return;
        }

        Product sp = timSanPham(maSP);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm với mã: " + maSP);
            return;
        }

        System.out.println("\nThông tin hiện tại:");
        System.out.println(String.format("%-10s %-25s %-15s %-10s %-15s",
                "Mã SP", "Tên SP", "Giá", "Số lượng", "Hãng SX"));
        System.out.println(sp);

        System.out.print("\nNhập tên mới: ");
        String tenMoi = sc.nextLine().trim();
        if (!tenMoi.isEmpty()) sp.setTenSP(chuyenDoiTenSangChuHoa(tenMoi));

        System.out.print("Nhập giá mới: ");
        String giaMoi = sc.nextLine().trim();
        if (!giaMoi.isEmpty()) {
            try {
                double gia = Double.parseDouble(giaMoi);
                if (gia >= 0) {
                    sp.setGiaSP(gia);
                } else {
                    System.out.println("Giá không hợp lệ, giữ nguyên giá cũ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Giá không hợp lệ, giữ nguyên giá cũ!");
            }
        }

        System.out.print("Nhập số lượng mới: ");
        String slMoi = sc.nextLine().trim();
        if (!slMoi.isEmpty()) {
            try {
                int sl = Integer.parseInt(slMoi);
                if (sl >= 0) {
                    sp.setSoluongSP(sl);
                } else {
                    System.out.println("Số lượng không hợp lệ, giữ nguyên số lượng cũ!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Số lượng không hợp lệ, giữ nguyên số lượng cũ!");
            }
        }

        System.out.print("Nhập hãng SX mới: ");
        String hangMoi = sc.nextLine().trim();
        if (!hangMoi.isEmpty()) sp.setHangSX(chuyenDoiTenSangChuHoa(hangMoi));

        ghiFile();
        System.out.println("Cập nhật thành công!");
    }

    // 3. Xóa sản phẩm
    public void xoaSanPham() {
        System.out.println("\n=== XÓA SẢN PHẨM ===");
        System.out.print("Nhập mã sản phẩm cần xóa (MSxxx): ");
        String input = sc.nextLine().trim();

        String maSP = validateMaSP(input);

        if (maSP == null) {
            System.out.println("Lỗi: Mã sản phẩm không đúng định dạng MSxxx!");
            return;
        }

        Product sp = timSanPham(maSP);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm với mã: " + maSP);
            return;
        }

        System.out.println("\nSản phẩm sẽ bị xóa:");
        System.out.println(String.format("%-10s %-25s %-15s %-10s %-15s",
                "Mã SP", "Tên SP", "Giá", "Số lượng", "Hãng SX"));
        System.out.println(sp);

        System.out.print("\nBạn có chắc chắn muốn xóa? (Y/N): ");
        String xacNhan = sc.nextLine().trim().toUpperCase();

        if (xacNhan.equals("Y")) {
            danhSachSP.remove(sp);
            ghiFile();
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Đã hủy thao tác xóa.");
        }
    }

    // 4. tìm sản phẩm theo mã
    public void timKiemSanPham() {
        System.out.println("\n=== TÌM KIẾM SẢN PHẨM ===");
        System.out.print("Nhập mã sản phẩm (MSxxx): ");
        String input = sc.nextLine().trim();

        String maSP = validateMaSP(input);

        if (maSP == null) {
            System.out.println("Lỗi: Mã sản phẩm không đúng định dạng MSxxx!");
            return;
        }

        Product sp = timSanPham(maSP);
        if (sp == null) {
            System.out.println("Không tìm thấy sản phẩm với mã: " + maSP);
        } else {
            System.out.println("\nKết quả tìm kiếm:");
            System.out.println(String.format("%-10s %-25s %-15s %-10s %-15s",
                    "Mã SP", "Tên SP", "Giá", "Số lượng", "Hãng SX"));
            System.out.println(sp);
        }
    }

    //phuong thuc tim kiem
    private Product timSanPham(String maSP) {
        for (Product sp : danhSachSP) {
            if (sp.getMaSP().equalsIgnoreCase(maSP)) {
                return sp;
            }
        }
        return null;
    }

    //5. sap xep theo gia ( su dung Bubble Sort)
    public void sapXepTheoGia() {
        if (danhSachSP.isEmpty()) {
            System.out.println("\nDanh sách sản phẩm trống!");
            return;
        }

        System.out.println("\n=== SẮP XẾP THEO GIÁ ===");
        System.out.println("1. Tăng dần");
        System.out.println("2. Giảm dần");
        System.out.print("Chọn: ");

        try {
            int chon = Integer.parseInt(sc.nextLine().trim());

            // Bubble Sort
            for (int i = 0; i < danhSachSP.size() - 1; i++) {
                for (int j = 0; j < danhSachSP.size() - i - 1; j++) {
                    boolean dieuKien;
                    if (chon == 1) {
                        dieuKien = danhSachSP.get(j).getGiaSP() > danhSachSP.get(j + 1).getGiaSP();
                    } else if (chon == 2) {
                        dieuKien = danhSachSP.get(j).getGiaSP() < danhSachSP.get(j + 1).getGiaSP();
                    } else {
                        System.out.println("Lựa chọn không hợp lệ!");
                        return;
                    }

                    if (dieuKien) {
                        // Hoán đổi
                        Product temp = danhSachSP.get(j);
                        danhSachSP.set(j, danhSachSP.get(j + 1));
                        danhSachSP.set(j + 1, temp);
                    }
                }
            }

            if (chon == 1) {
                System.out.println("Đã sắp xếp tăng dần theo giá");
            } else {
                System.out.println("Đã sắp xếp giảm dần theo giá");
            }
            hienThiDanhSach();

        } catch (NumberFormatException e) {
            System.out.println("Vui lòng nhập số hợp lệ!");
        }
    }


    // 6. hien thi tat ca san pham
    public void hienThiDanhSach() {
        if (danhSachSP.isEmpty()) {
            System.out.println("\nDanh sách sản phẩm trống!");
            return;
        }

        System.out.println("\n=== DANH SÁCH SẢN PHẨM ===");
        System.out.println(String.format("%-10s %-25s %-15s %-12s %-15s",
                "Mã SP", "Tên SP", "Giá", "Số lượng", "Hãng SX"));

        for (Product sp : danhSachSP) {
            System.out.println(sp);
        }
        System.out.println("\nTổng số sản phẩm: " + danhSachSP.size());
    }

    // 7. ghi file
    public void ghiFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Product sp : danhSachSP) {
                pw.println(sp.toFileString());
            }
            System.out.println("Đã ghi dữ liệu ra file: " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    // 8. doc file
    public void docFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            danhSachSP.clear();
            String line;
            int count = 0;
            while ((line = br.readLine()) != null) {
                Product sp = Product.fromFileString(line);
                if (sp != null) {
                    danhSachSP.add(sp);
                    count++;
                }
            }
            if (count > 0) {
                System.out.println("Đã đọc " + count + " sản phẩm từ file");
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

    // đong Scanner
    public void dongScanner() {
        sc.close();
    }
}