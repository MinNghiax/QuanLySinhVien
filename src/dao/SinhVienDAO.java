package dao;

import model.SinhVien;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {

    private SinhVien mapResultSet(ResultSet rs) throws SQLException {
        return new SinhVien(
                rs.getString("maSV"),
                rs.getString("hoTen"),
                rs.getDate("ngaySinh").toLocalDate(),
                rs.getString("nganh"),
                rs.getDouble("diemTB"),
                rs.getString("lopSH")
        );
    }

    // ================== CRUD ==================

    public void insert(SinhVien sv) throws Exception {
        String sql = "INSERT INTO SinhVien(maSV,hoTen,ngaySinh,nganh,diemTB,lopSH) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoTen());
            ps.setDate(3, Date.valueOf(sv.getNgaySinh()));
            ps.setString(4, sv.getNganh());
            ps.setDouble(5, sv.getDiemTB());
            ps.setString(6, sv.getLopSH());

            ps.executeUpdate();
        }
    }

    public void update(SinhVien sv) throws Exception {
        String sql = "UPDATE SinhVien SET hoTen=?, ngaySinh=?, nganh=?, diemTB=?, lopSH=? WHERE maSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sv.getHoTen());
            ps.setDate(2, Date.valueOf(sv.getNgaySinh()));
            ps.setString(3, sv.getNganh());
            ps.setDouble(4, sv.getDiemTB());
            ps.setString(5, sv.getLopSH());
            ps.setString(6, sv.getMaSV());

            ps.executeUpdate();
        }
    }

    public void delete(String maSV) throws Exception {
        String sql = "DELETE FROM SinhVien WHERE maSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ps.executeUpdate();
        }
    }

    // ================== QUERY ==================

    public List<SinhVien> getAll() throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    public List<SinhVien> getByLop(String lop) throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE lopSH=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, lop);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    public List<SinhVien> getByNganh(String nganh) throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE nganh=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nganh);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    public List<SinhVien> getByMonth(int month) throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien WHERE MONTH(ngaySinh) = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, month);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

    public List<SinhVien> getOrderByDiemTB() throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien ORDER BY diemTB DESC";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }
    
    // Sắp xếp theo điểm trung bình
    public List<SinhVien> sortByDiemTB(boolean asc) throws Exception {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien ORDER BY diemTB " + (asc ? "ASC" : "DESC");
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSet(rs));
            }
        }
        return list;
    }

}
