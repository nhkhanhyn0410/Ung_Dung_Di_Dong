package com.example.ungdungdidong;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ungdungdidong.bai1.PtBac2Activity;
import com.example.ungdungdidong.bai2.IntSortActivity;
import com.example.ungdungdidong.bai3.ProductManagementActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnBai1 = findViewById(R.id.btnBai1);
        Button btnBai2 = findViewById(R.id.btnBai2);
        Button btnBai3 = findViewById(R.id.btnBai3);

        btnBai1.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PtBac2Activity.class);
            startActivity(intent);
        });

        btnBai2.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, IntSortActivity.class);
            startActivity(intent);
        });

        btnBai3.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProductManagementActivity.class);
            startActivity(intent);
        });
    }
}
