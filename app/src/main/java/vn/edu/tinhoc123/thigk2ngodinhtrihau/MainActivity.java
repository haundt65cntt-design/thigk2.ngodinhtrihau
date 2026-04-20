package vn.edu.tinhoc123.thigk2ngodinhtrihau;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btn1 = findViewById(R.id.btnFunc1);
        Button btn2 = findViewById(R.id.btnFunc2);
        Button btn3 = findViewById(R.id.btnFunc3);
        Button btn4 = findViewById(R.id.btnFunc4);

        btn1.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, thigk2.ngodinhtrihau.Function1Activity.class)));
        btn2.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, thigk2.ngodinhtrihau.Function2Activity.class)));
        btn3.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, thigk2.ngodinhtrihau.Function3Activity.class)));
        btn4.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, Function4Activity.class)));
    }
}