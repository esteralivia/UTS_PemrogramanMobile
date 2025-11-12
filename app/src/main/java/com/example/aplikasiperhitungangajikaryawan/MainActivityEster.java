package com.example.aplikasiperhitungangajikaryawan;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivityEster extends AppCompatActivity {

    Button btnGaji, btnPetunjuk, btnTentang, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_ester);

        btnGaji = findViewById(R.id.btnGaji);
        btnPetunjuk = findViewById(R.id.btnPetunjuk);
        btnTentang = findViewById(R.id.btnTentang);
        btnExit = findViewById(R.id.btnExit);

        btnGaji.setOnClickListener(v -> {
            startActivity(new Intent(MainActivityEster.this, GajiActivityEster.class));
        });

        btnPetunjuk.setOnClickListener(v -> {
            startActivity(new Intent(MainActivityEster.this, PetunjukActivityEster.class));
        });

        btnTentang.setOnClickListener(v -> {
            startActivity(new Intent(MainActivityEster.this, TentangActivityEster.class));
        });

        btnExit.setOnClickListener(v -> finishAffinity());
    }
}
