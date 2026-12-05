package com.redzone.model;

public class TinNhanHoTro {
    private final int id;
    private final String tenKhach;
    private final String tenMay;
    private final String loaiYeuCau;
    private final String noiDung;
    private final String thoiGian;
    private String trangThai;
    private String phanHoi;

    public TinNhanHoTro(int id, String tenKhach, String tenMay, String loaiYeuCau, String noiDung, String thoiGian, String trangThai) {
        this.id = id;
        this.tenKhach = tenKhach;
        this.tenMay = tenMay;
        this.loaiYeuCau = loaiYeuCau;
        this.noiDung = noiDung;
        this.thoiGian = thoiGian;
        this.trangThai = trangThai;
        this.phanHoi = "";
    }

    public int getId() { return id; }
    public String getTenKhach() { return tenKhach; }
    public String getTenMay() { return tenMay; }
    public String getLoaiYeuCau() { return loaiYeuCau; }
    public String getNoiDung() { return noiDung; }
    public String getThoiGian() { return thoiGian; }
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }
    public String getPhanHoi() { return phanHoi; }
    public void setPhanHoi(String phanHoi) { this.phanHoi = phanHoi; }
}