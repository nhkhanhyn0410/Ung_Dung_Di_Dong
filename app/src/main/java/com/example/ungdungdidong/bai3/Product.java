package com.example.ungdungdidong.bai3;

public abstract class Product {
    private int maSanPham;
    private String tenSanPham;
    private double giaGoc;

    public Product() {
    }

    public Product(int maSanPham, String tenSanPham, double giaGoc) {
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this.giaGoc = giaGoc;
    }

    public int getMaSanPham() {
        return maSanPham;
    }

    public void setMaSanPham(int maSanPham) {
        this.maSanPham = maSanPham;
    }

    public String getTenSanPham() {
        return tenSanPham;
    }

    public void setTenSanPham(String tenSanPham) {
        this.tenSanPham = tenSanPham;
    }

    public double getGiaGoc() {
        return giaGoc;
    }

    public void setGiaGoc(double giaGoc) {
        this.giaGoc = giaGoc;
    }

    // Phương thức ảo tính giá bán
    public abstract double tinhGiaBan();

    public abstract String getLoaiSanPham();

    @Override
    public String toString() {
        return "Mã: " + maSanPham + " | " + tenSanPham +
                "\nGiá gốc: " + String.format("%,.0f", giaGoc) + " VNĐ" +
                "\nGiá bán: " + String.format("%,.0f", tinhGiaBan()) + " VNĐ";
    }
}
