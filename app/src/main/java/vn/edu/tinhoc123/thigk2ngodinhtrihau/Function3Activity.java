package thigk2.ngodinhtrihau;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class Function3Activity extends AppCompatActivity {

    // Lớp Model
    class TouristSpot {
        int imageRes;
        String name, address;
        public TouristSpot(int imageRes, String name, String address) {
            this.imageRes = imageRes; this.name = name; this.address = address;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_function3);

        ListView listView = findViewById(R.id.listViewTourist);
        List<TouristSpot> list = new ArrayList<>();

        // Hard-code 5 địa điểm
        list.add(new TouristSpot(R.mipmap.ic_launcher, "VinWonders Nha Trang", "Đảo Hòn Tre, Vĩnh Nguyên"));
        list.add(new TouristSpot(R.mipmap.ic_launcher, "Tháp Bà Ponagar", "Đường 2/4, Vĩnh Phước"));
        list.add(new TouristSpot(R.mipmap.ic_launcher, "Viện Hải dương học", "Số 1 Cầu Đá, Vĩnh Hòa"));
        list.add(new TouristSpot(R.mipmap.ic_launcher, "Nhà thờ Đá", "31 Thái Nguyên, Phước Tân"));
        list.add(new TouristSpot(R.mipmap.ic_launcher, "Chợ Đầm", "Bến Chợ, Vạn Thạnh"));

        CustomAdapter adapter = new CustomAdapter(list);
        listView.setAdapter(adapter);
    }

    // Custom Adapter
    class CustomAdapter extends ArrayAdapter<TouristSpot> {
        public CustomAdapter(List<TouristSpot> list) {
            super(Function3Activity.this, 0, list);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_tourist, parent, false);
            }
            TouristSpot spot = getItem(position);
            ImageView img = convertView.findViewById(R.id.imgAvatar);
            TextView tvName = convertView.findViewById(R.id.tvName);
            TextView tvAddress = convertView.findViewById(R.id.tvAddress);

            img.setImageResource(spot.imageRes);
            tvName.setText(spot.name);
            tvAddress.setText(spot.address);
            return convertView;
        }
    }
}