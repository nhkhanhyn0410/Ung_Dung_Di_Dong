package com.example.ungdungdidong.bai3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.ungdungdidong.R;

import java.util.List;

public class ProductAdapter extends BaseAdapter {

    private final Context context;
    private final List<Product> productList;

    public ProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @Override
    public int getCount() {
        return productList.size();
    }

    @Override
    public Object getItem(int position) {
        return productList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        }

        Product product = productList.get(position);

        TextView tvLoaiSanPham = convertView.findViewById(R.id.tvLoaiSanPham);
        TextView tvMaSP = convertView.findViewById(R.id.tvMaSP);
        TextView tvTenSP = convertView.findViewById(R.id.tvTenSP);
        TextView tvGiaGoc = convertView.findViewById(R.id.tvGiaGoc);
        TextView tvGiaBan = convertView.findViewById(R.id.tvGiaBan);
        TextView tvThongTinThem = convertView.findViewById(R.id.tvThongTinThem);

        tvLoaiSanPham.setText(product.getLoaiSanPham());
        tvMaSP.setText("Mã SP: " + product.getMaSanPham());
        tvTenSP.setText(product.getTenSanPham());
        tvGiaGoc.setText("Giá gốc: " + String.format("%,.0f", product.getGiaGoc()) + " VNĐ");
        tvGiaBan.setText("Giá bán: " + String.format("%,.0f", product.tinhGiaBan()) + " VNĐ");

        if (product instanceof Phone) {
            tvThongTinThem.setText("VAT: 10%");
        } else if (product instanceof Laptop) {
            Laptop laptop = (Laptop) product;
            tvThongTinThem.setText("Bảo hành: " + laptop.getSoThangBaoHanh() + " tháng");
        }

        return convertView;
    }
}
