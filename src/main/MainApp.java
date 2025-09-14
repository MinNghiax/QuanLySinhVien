package main;

import dao.SinhVienDAO;
import model.SinhVien;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {
        SinhVienDAO dao = new SinhVienDAO();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("===== Quản lý SINH VIÊN khoa CNTT =====");
                System.out.println("1. Thêm Sinh viên");
                System.out.println("2. Xóa Sinh viên");
                System.out.println("3. Sửa Sinh viên");
                System.out.println("4. Xem tất cả Sinh viên");
                System.out.println("5. Xem danh sách SV theo lớp");
                System.out.println("6. Xem danh sách SV theo ngành");
                System.out.println("7. Sắp xếp theo điểm TB");
                System.out.println("8. Xem danh sách SV có cùng tháng sinh");
                System.out.println("0. Thoát");
                System.out.print("Chọn: ");
                int c = Integer.parseInt(sc.nextLine());

                switch (c) {
                    case 1:
                        System.out.print("Mã SV: ");
                        String maSv = sc.nextLine();
                        System.out.print("Họ tên: ");
                        String hoten = sc.nextLine();
                        System.out.print("Năm sinh (yyyy-mm-dd): ");
                        LocalDate ngaySinh = LocalDate.parse(sc.nextLine());
                        System.out.print("Ngành (CNTT/KTPM): ");
                        String nganh = sc.nextLine();
                        System.out.print("Điểm TB: ");
                        double dtb = Double.parseDouble(sc.nextLine());
                        System.out.print("Lớp SH: ");
                        String lop = sc.nextLine();

                        SinhVien sv = new SinhVien(maSv, hoten, ngaySinh, nganh, dtb, lop);
                        dao.insert(sv);
                        System.out.print("Đã thêm sinh viên " + hoten + " vào danh sách!!!\n");
                        break;

                    case 2:
                        System.out.print("Nhập mã SV cần xóa: ");
                        dao.delete(sc.nextLine());
                        System.out.print("Đã xóa sinh viên khỏi danh sách!!!\n");
                        break;

                    case 3:
                        System.out.print("Nhập mã SV cần sửa: ");
                        String maSvEdit = sc.nextLine();
                        System.out.print("Họ tên mới: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Ngày sinh mới (yyyy-mm-dd): ");
                        LocalDate nsMoi = LocalDate.parse(sc.nextLine());
                        System.out.print("Ngành mới: ");
                        String nganhMoi = sc.nextLine();
                        System.out.print("Điểm TB mới: ");
                        double dtbMoi = Double.parseDouble(sc.nextLine());
                        System.out.print("Lớp SH mới: ");
                        String lopMoi = sc.nextLine();

                        SinhVien svUpdate = new SinhVien(maSvEdit, tenMoi, nsMoi, nganhMoi, dtbMoi, lopMoi);
                        dao.update(svUpdate);
                        break;

                    case 4:
                        List<SinhVien> all = dao.getAll();
                        all.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.print("Nhập lớp: ");
                        String lopXem = sc.nextLine();
                        dao.getByLop(lopXem).forEach(System.out::println);
                        break;

                    case 6:
                        System.out.print("Nhập ngành (CNTT/KTPM): ");
                        String nganhXem = sc.nextLine();
                        dao.getByNganh(nganhXem).forEach(System.out::println);
                        break;

                    case 7:
                        System.out.print("Sắp xếp theo điểm TB (1: tăng dần, 2: giảm dần): ");
                        int opt = Integer.parseInt(sc.nextLine());
                        boolean asc = (opt == 1);
                        dao.sortByDiemTB(asc).forEach(System.out::println);
                        break;

                    case 8:
                        System.out.print("Nhập tháng sinh (1-12): ");
                        int month = Integer.parseInt(sc.nextLine());
                        dao.getByMonth(month).forEach(System.out::println);
                        break;

                    case 0:
                        System.out.println("Hẹn gặp lại hehehe!");
                        return;
                }
            }
        }
    }
}
