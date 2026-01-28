package com.example.ungdungdidong.bai3;

public class Laptop extends Product {
    private int soThangBaoHanh;

    public Laptop() {
        super();
    }

    public Laptop(int maSanPham, String tenSanPham, double giaGoc, int soThangBaoHanh) {
        super(maSanPham, tenSanPham, giaGoc);
        this.soThangBaoHanh = soThangBaoHanh;
    }

    public int getSoThangBaoHanh() {
        return soThangBaoHanh;
    }

    public void setSoThangBaoHanh(int soThangBaoHanh) {
        this.soThangBaoHanh = soThangBaoHanh;
    }

    // Giá bán = Giá gốc + số tháng bảo hành * 100000
    @Override
    public double tinhGiaBan() {
        return getGiaGoc() + soThangBaoHanh * 100000.0;
    }

    @Override
    public String getLoaiSanPham() {
        return "Laptop";
    }

    @Override
    public String toString() {
        return "[Laptop] " + super.toString() +
                "\nBảo hành: " + soThangBaoHanh + " tháng";
    }
}
