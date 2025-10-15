package casestudy;

public class Product {
    private String maSP;
    private String tenSP;
    private double giaSP;
    private int soluongSP;
    private String hangSX;

    // Constructor
    public Product(String maSP, String tenSP, double giaSP, int soluongSP, String hangSX) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaSP = giaSP;
        this.soluongSP = soluongSP;
        this.hangSX = hangSX;
    }

    // Getters
    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public double getGiaSP() {
        return giaSP;
    }

    public int getSoluongSP() {
        return soluongSP;
    }

    public String getHangSX() {
        return hangSX;
    }

    // Setters
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setGiaSP(double giaSP) {
        this.giaSP = giaSP;
    }

    public void setSoluongSP(int soluongSP) {
        this.soluongSP = soluongSP;
    }

    public void setHangSX(String hangSX) {
        this.hangSX = hangSX;
    }

    //
    @Override
    public String toString() {
        return String.format("%-10s %-25s %-15.0f %-12d %-15s",
                maSP, tenSP, giaSP, soluongSP, hangSX);
    }


    // Chuyển đổi sang dạng lưu file
    public String toFileString() {
        return maSP + ";" + tenSP + ";" + giaSP + ";" + soluongSP + ";" + hangSX;
    }

    // Tạo Product từ dòng file
    public static Product fromFileString(String line) {
        String[] parts = line.split(";");
        if (parts.length == 5) {
            return new Product(parts[0], parts[1], Double.parseDouble(parts[2]),
                    Integer.parseInt(parts[3]), parts[4]);
        }
        return null;
    }
}
