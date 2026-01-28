package com.example.ungdungdidong.bai1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ungdungdidong.R;

public class PtBac2Activity extends AppCompatActivity {

    private EditText edtA, edtB, edtC;
    private TextView tvKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ptbac2);

        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtC = findViewById(R.id.edtC);
        tvKetQua = findViewById(R.id.tvKetQua);

        Button btnGiaiPT = findViewById(R.id.btnGiaiPT);
        Button btnDong = findViewById(R.id.btnDong);

        btnGiaiPT.setOnClickListener(v -> giaiPhuongTrinh());
        btnDong.setOnClickListener(v -> finish());
    }

    private void giaiPhuongTrinh() {
        String strA = edtA.getText().toString().trim();
        String strB = edtB.getText().toString().trim();
        String strC = edtC.getText().toString().trim();

        if (strA.isEmpty() || strB.isEmpty() || strC.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ các hệ số!", Toast.LENGTH_SHORT).show();
            return;
        }

        double a, b, c;
        try {
            a = Double.parseDouble(strA);
            b = Double.parseDouble(strB);
            c = Double.parseDouble(strC);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Hệ số không hợp lệ!", Toast.LENGTH_SHORT).show();
            return;
        }

        String ketQua;

        if (a == 0) {
            // Phương trình bậc nhất: bx + c = 0
            if (b == 0) {
                if (c == 0) {
                    ketQua = "Phương trình vô số nghiệm.";
                } else {
                    ketQua = "Phương trình vô nghiệm.";
                }
            } else {
                double x = -c / b;
                ketQua = "Phương trình bậc nhất.\nNghiệm: x = " + x;
            }
        } else {
            // Phương trình bậc 2: ax^2 + bx + c = 0
            double delta = b * b - 4 * a * c;

            if (delta > 0) {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                ketQua = "Phương trình có 2 nghiệm phân biệt:\nx1 = " + x1 + "\nx2 = " + x2;
            } else if (delta == 0) {
                double x = -b / (2 * a);
                ketQua = "Phương trình có nghiệm kép:\nx = " + x;
            } else {
                ketQua = "Phương trình vô nghiệm (Delta < 0).";
            }
        }

        tvKetQua.setText(ketQua);

        new AlertDialog.Builder(this)
                .setTitle("Kết quả")
                .setMessage(ketQua)
                .setPositiveButton("OK", null)
                .show();
    }
}
