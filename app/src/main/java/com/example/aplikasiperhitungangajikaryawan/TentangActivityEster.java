package com.example.aplikasiperhitungangajikaryawan;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class TentangActivityEster extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_ester);

        Button btnKembali = findViewById(R.id.btnKembaliTentang);
        btnKembali.setOnClickListener(v -> finish());
    }
}
