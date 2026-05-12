package com.ptit;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Item item = getIntent().getParcelableExtra("item");

        ImageView imgItem = findViewById(R.id.imgItem);
        TextView tvItemName = findViewById(R.id.tvItemName);
        TextView tvDescription = findViewById(R.id.tvDescription);

        if (item != null) {
            imgItem.setImageResource(item.getImageResId());
            tvItemName.setText(item.getName());
            tvDescription.setText(item.getDescription());
        }
    }
}
