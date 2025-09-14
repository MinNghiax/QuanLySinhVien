package model;

import java.time.LocalDate;
import java.time.Period;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private LocalDate ngaySinh;
    private String nganh;
    private double diemTB;
    private String lopSH;

    public SinhVien(String maSV, String hoTen, LocalDate ngaySinh, String nganh, double diemTB, String lopSH) {
        this.maSV = maSV;
        this.hoTen = chuanHoaTen(hoTen);
        int age = Period.between(ngaySinh, LocalDate.now()).getYears();
        if (age < 15 || age > 110) {
            throw new IllegalArgumentException("Ngày sinh không hợp lệ! Tuổi phải từ 15 đến 110.");
        }
        this.ngaySinh = ngaySinh;
        this.nganh = nganh;
        this.diemTB = diemTB;
        this.lopSH = lopSH;
    }

    private String chuanHoaTen(String ten) {
        ten = ten.trim().toLowerCase();
        String[] words = ten.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    //get set
    public String getMaSV() { return maSV; }
    public String getHoTen() { return hoTen; }
    public LocalDate getNgaySinh() { return ngaySinh; }
    public String getNganh() { return nganh; }
    public double getDiemTB() { return diemTB; }
    public String getLopSH() { return lopSH; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | %.2f | %s",
                maSV, hoTen, ngaySinh, nganh, diemTB, lopSH);
    }
}
