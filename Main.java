import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

// --- CÁC LỚP ĐỐI TƯỢNG (Giữ nguyên cấu trúc) ---
abstract class NhanVien {
    protected String maNV;
    protected String hoTen;
    protected double luongCoBan;

    public NhanVien(String maNV, String hoTen, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    public abstract double tinhLuong();

    public void hienThi() {
        System.out.printf("Mã: %-5s | Họ tên: %-15s | Lương CB: %,.0f | Tổng lương: %,.0f%n", 
                          maNV, hoTen, luongCoBan, tinhLuong());
    }
}

class NhanVienVanPhong extends NhanVien {
    private int soNgayLamViec;
    public NhanVienVanPhong(String maNV, String hoTen, double luongCoBan, int soNgayLamViec) {
        super(maNV, hoTen, luongCoBan);
        this.soNgayLamViec = soNgayLamViec;
    }
    @Override
    public double tinhLuong() {
        return luongCoBan + (soNgayLamViec * 200000);
    }
}

class NhanVienSanXuat extends NhanVien {
    private int soSanPham;
    public NhanVienSanXuat(String maNV, String hoTen, double luongCoBan, int soSanPham) {
        super(maNV, hoTen, luongCoBan);
        this.soSanPham = soSanPham;
    }
    @Override
    public double tinhLuong() {
        return luongCoBan + (soSanPham * 250000);
    }
}

// --- LỚP QUẢN LÝ CHÍNH ---
public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<NhanVien> dsNhanVien = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n===== QUẢN LÝ NHÂN VIÊN =====");
            System.out.println("1. Thêm nhân viên văn phòng");
            System.out.println("2. Thêm nhân viên sản xuất");
            System.out.println("3. In danh sách (Lương giảm dần)");
            System.out.println("4. Tìm nhân viên lương cao nhất");
            System.out.println("0. Thoát");
            System.out.print("Mời bạn chọn: ");
            chon = sc.nextInt();
            sc.nextLine(); // Xử lý trôi lệnh

            switch (chon) {
                case 1:
                    dsNhanVien.add(nhapNhanVien(1));
                    break;
                case 2:
                    dsNhanVien.add(nhapNhanVien(2));
                    break;
                case 3:
                    sapXepVaIn(dsNhanVien);
                    break;
                case 4:
                    timMaxLuong(dsNhanVien);
                    break;
                case 0:
                    System.out.println("Đang thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }

    // Chức năng: Nhập thông tin nhân viên
    public static NhanVien nhapNhanVien(int loai) {
        System.out.print("Nhập mã NV: ");
        String ma = sc.nextLine();
        System.out.print("Nhập họ tên: ");
        String ten = sc.nextLine();
        System.out.print("Lương cơ bản: ");
        double luongCB = sc.nextDouble();

        if (loai == 1) {
            System.out.print("Số ngày làm việc: ");
            int ngay = sc.nextInt();
            return new NhanVienVanPhong(ma, ten, luongCB, ngay);
        } else {
            System.out.print("Số sản phẩm: ");
            int sp = sc.nextInt();
            return new NhanVienSanXuat(ma, ten, luongCB, sp);
        }
    }

    // Chức năng: Sắp xếp và In
    public static void sapXepVaIn(ArrayList<NhanVien> ds) {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        Collections.sort(ds, (nv1, nv2) -> Double.compare(nv2.tinhLuong(), nv1.tinhLuong()));
        System.out.println("\n--- DANH SÁCH NHÂN VIÊN GIẢM DẦN THEO LƯƠNG ---");
        for (NhanVien nv : ds) {
            nv.hienThi();
        }
    }

    // Chức năng: Tìm lương cao nhất
    public static void timMaxLuong(ArrayList<NhanVien> ds) {
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        NhanVien max = ds.get(0);
        for (NhanVien nv : ds) {
            if (nv.tinhLuong() > max.tinhLuong()) {
                max = nv;
            }
        }
        System.out.println("\n--- NHÂN VIÊN CÓ LƯƠNG CAO NHẤT ---");
        max.hienThi();
    }
}