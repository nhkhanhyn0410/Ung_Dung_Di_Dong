package com.example.ungdungdidong.bai3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ungdungdidong.R;

import java.util.ArrayList;
import java.util.List;

public class ProductManagementActivity extends AppCompatActivity {

    private EditText edtMaSP, edtTenSP, edtGiaGoc, edtBaoHanh;
    private RadioGroup radioGroupLoaiSP;
    private LinearLayout layoutBaoHanh;
    private ListView lvSanPham;

    private List<Product> productList;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_management);

        edtMaSP = findViewById(R.id.edtMaSP);
        edtTenSP = findViewById(R.id.edtTenSP);
        edtGiaGoc = findViewById(R.id.edtGiaGoc);
        edtBaoHanh = findViewById(R.id.edtBaoHanh);
        radioGroupLoaiSP = findViewById(R.id.radioGroupLoaiSP);
        layoutBaoHanh = findViewById(R.id.layoutBaoHanh);
        lvSanPham = findViewById(R.id.lvSanPham);

        Button btnThemSP = findViewById(R.id.btnThemSP);
        Button btnXoaHet = findViewById(R.id.btnXoaHet);

        productList = new ArrayList<>();
        adapter = new ProductAdapter(this, productList);
        lvSanPham.setAdapter(adapter);

        // Hiển thị/ẩn trường bảo hành theo loại sản phẩm
        radioGroupLoaiSP.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbLaptop) {
                layoutBaoHanh.setVisibility(View.VISIBLE);
            } else {
                layoutBaoHanh.setVisibility(View.GONE);
            }
        });

        btnThemSP.setOnClickListener(v -> themSanPham());

        btnXoaHet.setOnClickListener(v -> {
            productList.clear();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Đã xóa tất cả sản phẩm!", Toast.LENGTH_SHORT).show();
        });
    }

    private void themSanPham() {
        String strMaSP = edtMaSP.getText().toString().trim();
        String tenSP = edtTenSP.getText().toString().trim();
        String strGiaGoc = edtGiaGoc.getText().toString().trim();

        if (strMaSP.isEmpty() || tenSP.isEmpty() || strGiaGoc.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin sản phẩm!", Toast.LENGTH_SHORT).show();
            return;
        }

        int maSP;
        double giaGoc;
        try {
            maSP = Integer.parseInt(strMaSP);
            giaGoc = Double.parseDouble(strGiaGoc);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Mã sản phẩm hoặc giá gốc không hợp lệ!", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = radioGroupLoaiSP.getCheckedRadioButtonId();

        if (checkedId == R.id.rbPhone) {
            Phone phone = new Phone(maSP, tenSP, giaGoc);
            productList.add(phone);
            Toast.makeText(this, "Đã thêm điện thoại: " + tenSP, Toast.LENGTH_SHORT).show();
        } else if (checkedId == R.id.rbLaptop) {
            String strBaoHanh = edtBaoHanh.getText().toString().trim();
            if (strBaoHanh.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập số tháng bảo hành!", Toast.LENGTH_SHORT).show();
                return;
            }
            int soThangBaoHanh;
            try {
                soThangBaoHanh = Integer.parseInt(strBaoHanh);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Số tháng bảo hành không hợp lệ!", Toast.LENGTH_SHORT).show();
                return;
            }
            Laptop laptop = new Laptop(maSP, tenSP, giaGoc, soThangBaoHanh);
            productList.add(laptop);
            Toast.makeText(this, "Đã thêm laptop: " + tenSP, Toast.LENGTH_SHORT).show();
        }

        adapter.notifyDataSetChanged();

        // Xóa các trường nhập liệu sau khi thêm
        edtMaSP.setText("");
        edtTenSP.setText("");
        edtGiaGoc.setText("");
        edtBaoHanh.setText("");
    }
}
