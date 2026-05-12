package com.ptit;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ListActivity extends AppCompatActivity {

    private Spinner spinnerCategory;
    private ListView listView;
    private ItemListAdapter listAdapter;

    private final List<Item> doDungItems = new ArrayList<>();
    private final List<Item> linhKienItems = new ArrayList<>();
    private final List<Item> currentItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        initData();

        spinnerCategory = findViewById(R.id.spinnerCategory);
        listView = findViewById(R.id.listView);

        // Setup Spinner với custom adapter có chấm màu
        String[] categories = {"Đồ dùng", "Linh kiện"};
        SpinnerCategoryAdapter spinnerAdapter = new SpinnerCategoryAdapter(this, categories);
        spinnerCategory.setAdapter(spinnerAdapter);

        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateList(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Setup ListView với custom adapter
        listAdapter = new ItemListAdapter(this, currentItems);
        listView.setAdapter(listAdapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Item item = currentItems.get(position);
            Intent intent = new Intent(ListActivity.this, DetailActivity.class);
            intent.putExtra("item", item);
            startActivity(intent);
        });

        // Load dữ liệu ban đầu
        updateList(0);
    }

    private void updateList(int categoryIndex) {
        currentItems.clear();
        if (categoryIndex == 0) {
            currentItems.addAll(doDungItems);
        } else {
            currentItems.addAll(linhKienItems);
        }
        listAdapter.notifyDataSetChanged();
    }

    private void initData() {
        doDungItems.add(new Item("Sách",
                "Sách giáo khoa và tài liệu học tập phục vụ cho việc nghiên cứu và ôn luyện kiến thức chuyên ngành.",
                R.drawable.dodunghoctap));
        doDungItems.add(new Item("Thước kẻ",
                "Thước kẻ nhựa 30cm chịu lực cao, dùng để vẽ đường thẳng và đo đạc chính xác trong học tập.",
                R.drawable.dodunghoctap));
        doDungItems.add(new Item("Bút chì",
                "Bút chì HB chất lượng cao, dùng để viết bài và vẽ phác thảo, dễ tẩy xóa không để lại vết.",
                R.drawable.dodunghoctap));
        doDungItems.add(new Item("Tẩy",
                "Tẩy trắng mềm mịn, xóa sạch vết bút chì mà không gây lem hay rách giấy.",
                R.drawable.dodunghoctap));

        linhKienItems.add(new Item("Tai nghe",
                "Tai nghe không dây Bluetooth 5.0, âm thanh stereo chất lượng cao, tích hợp chống ồn chủ động ANC.",
                R.drawable.tainghechuotbanphim));
        linhKienItems.add(new Item("Ốp lưng",
                "Ốp lưng điện thoại silicon cao cấp, bảo vệ toàn diện chống va đập và trầy xước hiệu quả.",
                R.drawable.tainghechuotbanphim));
        linhKienItems.add(new Item("Chuột",
                "Chuột máy tính không dây 2.4GHz, di chuyển mượt mà, DPI điều chỉnh được từ 800 đến 2400.",
                R.drawable.tainghechuotbanphim));
        linhKienItems.add(new Item("USB",
                "USB 3.0 dung lượng 32GB, tốc độ đọc/ghi cao, thiết kế nhỏ gọn bền bỉ, tương thích đa thiết bị.",
                R.drawable.tainghechuotbanphim));
        linhKienItems.add(new Item("Bàn phím không dây",
                "Bàn phím không dây Bluetooth đa kết nối (3 thiết bị), phím gõ êm, pin dùng được đến 6 tháng.",
                R.drawable.tainghechuotbanphim));
    }

    // ──────────────────────────────────────────────
    // Custom Spinner Adapter (hiển thị chấm màu)
    // ──────────────────────────────────────────────
    private static class SpinnerCategoryAdapter extends ArrayAdapter<String> {
        private final String[] items;
        private final LayoutInflater inflater;

        SpinnerCategoryAdapter(Context context, String[] items) {
            super(context, R.layout.item_spinner, items);
            this.items = items;
            this.inflater = LayoutInflater.from(context);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            return createItemView(position, parent);
        }

        @Override
        public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            return createItemView(position, parent);
        }

        private View createItemView(int position, ViewGroup parent) {
            View view = inflater.inflate(R.layout.item_spinner, parent, false);
            View dot = view.findViewById(R.id.viewDot);
            TextView tv = view.findViewById(R.id.tvCategory);
            tv.setText(items[position]);
            dot.setBackgroundResource(position == 0
                    ? R.drawable.shape_dot_blue
                    : R.drawable.shape_dot_green);
            return view;
        }
    }

    // ──────────────────────────────────────────────
    // Custom ListView Adapter
    // ──────────────────────────────────────────────
    private static class ItemListAdapter extends ArrayAdapter<Item> {
        private final List<Item> items;
        private final LayoutInflater inflater;

        ItemListAdapter(Context context, List<Item> items) {
            super(context, R.layout.item_list_row, items);
            this.items = items;
            this.inflater = LayoutInflater.from(context);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            View view = convertView;
            if (view == null) {
                view = inflater.inflate(R.layout.item_list_row, parent, false);
            }
            Item item = items.get(position);
            TextView tvName = view.findViewById(R.id.tvItemName);
            tvName.setText(item.getName());
            return view;
        }

        @Override
        public int getCount() {
            return items.size();
        }
    }
}
