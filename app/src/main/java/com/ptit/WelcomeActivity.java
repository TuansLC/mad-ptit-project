package com.ptit;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    private TextView tvWelcome, tvMSSV;
    private ImageView imgAvatar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvMSSV = findViewById(R.id.tvMSSV);
        imgAvatar = findViewById(R.id.imgAvatar);

        String userName = getIntent().getStringExtra("userName");
        if (userName != null && !userName.isEmpty()) {
            tvMSSV.setText("MSSV: " + userName);
        }
    }
}
