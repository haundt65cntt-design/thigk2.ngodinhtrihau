package vn.edu.tinhoc123.thigk2ngodinhtrihau;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Function1Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_function1);

        EditText edtDai = findViewById(R.id.edtChieuDai);
        EditText edtRong = findViewById(R.id.edtChieuRong);
        TextView tvKetQua = findViewById(R.id.tvKetQua);
        Button btnTinh = findViewById(R.id.btnTinh);

        btnTinh.setOnClickListener(v -> {
            String strDai = edtDai.getText().toString();
            String strRong = edtRong.getText().toString();

            if (strDai.isEmpty() || strRong.isEmpty()) {
                Toast.makeText(Function1Activity.this, "Vui lòng nhập đủ chiều dài và chiều rộng!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double dai = Double.parseDouble(strDai);
                double rong = Double.parseDouble(strRong);
                double chuVi = (dai + rong) * 2;
                double dienTich = dai * rong;

                String ketQua = "Chu vi: " + chuVi + "\nDiện tích: " + dienTich;
                tvKetQua.setText(ketQua);
            } catch (Exception e) {
                Toast.makeText(Function1Activity.this, "Dữ liệu nhập vào không hợp lệ!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}