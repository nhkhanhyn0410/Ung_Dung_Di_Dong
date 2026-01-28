package com.example.ungdungdidong.bai3;

public class Phone extends Product {

    public Phone() {
        super();
    }

    public Phone(int maSanPham, String tenSanPham, double giaGoc) {
        super(maSanPham, tenSanPham, giaGoc);
    }

    // Giá bán = Giá gốc + Giá gốc * 10% (VAT)
    @Override
    public double tinhGiaBan() {
        return getGiaGoc() + getGiaGoc() * 0.10;
    }

    @Override
    public String getLoaiSanPham() {
        return "Điện thoại";
    }

    @Override
    public String toString() {
        return "[Điện thoại] " + super.toString() +
                "\n(VAT 10%)";
    }
}
