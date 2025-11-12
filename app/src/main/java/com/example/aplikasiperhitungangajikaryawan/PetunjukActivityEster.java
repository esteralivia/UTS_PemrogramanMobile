package com.example.aplikasiperhitungangajikaryawan;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;

public class PetunjukActivityEster extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petunjuk_ester);

        Button btnKembali = findViewById(R.id.btnKembaliPetunjuk);
        btnKembali.setOnClickListener(v -> finish());
    }
}
