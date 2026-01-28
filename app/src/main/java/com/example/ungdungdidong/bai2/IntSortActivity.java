package com.example.ungdungdidong.bai2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ungdungdidong.R;

import java.util.Arrays;

public class IntSortActivity extends AppCompatActivity {

    private EditText edtDaySo;
    private RadioGroup radioGroupSort;
    private TextView tvKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_int_sort);

        edtDaySo = findViewById(R.id.edtDaySo);
        radioGroupSort = findViewById(R.id.radioGroupSort);
        tvKetQua = findViewById(R.id.tvKetQua);

        Button btnSapXep = findViewById(R.id.btnSapXep);
        Button btnDong = findViewById(R.id.btnDong);

        btnSapXep.setOnClickListener(v -> sapXep());
        btnDong.setOnClickListener(v -> finish());
    }

    private void sapXep() {
        String input = edtDaySo.getText().toString().trim();
        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập dãy số nguyên!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tách chuỗi theo dấu phẩy hoặc khoảng trắng
        String[] parts = input.split("[,\\s]+");
        int[] arr;
        try {
            arr = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                arr[i] = Integer.parseInt(parts[i].trim());
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Dữ liệu không hợp lệ! Vui lòng nhập các số nguyên cách nhau bởi dấu phẩy hoặc khoảng trắng.", Toast.LENGTH_LONG).show();
            return;
        }

        int checkedId = radioGroupSort.getCheckedRadioButtonId();
        String tenGiaiThuat;

        if (checkedId == R.id.rbSelectionSort) {
            selectionSort(arr);
            tenGiaiThuat = "Selection Sort";
        } else if (checkedId == R.id.rbInsertionSort) {
            insertionSort(arr);
            tenGiaiThuat = "Insertion Sort";
        } else if (checkedId == R.id.rbInterchangeSort) {
            interchangeSort(arr);
            tenGiaiThuat = "Interchange Sort";
        } else {
            Toast.makeText(this, "Vui lòng chọn giải thuật sắp xếp!", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Giải thuật: ").append(tenGiaiThuat).append("\n");
        sb.append("Kết quả: ").append(Arrays.toString(arr));

        tvKetQua.setText(sb.toString());
    }

    // Selection Sort
    private void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // Insertion Sort
    private void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Interchange Sort
    private void interchangeSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}
