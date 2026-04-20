package thigk2.ngodinhtrihau;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import vn.edu.tinhoc123.thigk2ngodinhtrihau.R;

public class Function2Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_function2);

        ListView listView = findViewById(R.id.listViewCities);
        // Hard-code 10 thành phố, bao gồm tên của bạn
        String[] cities = {
                "Hà Nội", "Hồ Chí Minh", "Đà Nẵng", "Hải Phòng", "Cần Thơ",
                "Nha Trang", "Đà Lạt", "Huế", "Vũng Tàu",
                "Ngô Đình Trí Hậu" // Thành phố đặc biệt theo yêu cầu đề
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cities);
        listView.setAdapter(adapter);
    }
}