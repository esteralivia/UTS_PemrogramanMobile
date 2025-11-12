package com.example.aplikasiperhitungangajikaryawan;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class GajiActivityEster extends AppCompatActivity {

    EditText etNIK, etNama, etGajiPokok, etTunjJabatan, etHariKerja,
            etTunjMakan, etTunjTransport, etGajiKotor, etGajiBersih;
    Button btnHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_ester);

        etNIK = findViewById(R.id.etNIK);
        etNama = findViewById(R.id.etNama);
        etGajiPokok = findViewById(R.id.etGajiPokok);
        etTunjJabatan = findViewById(R.id.etTunjJabatan);
        etHariKerja = findViewById(R.id.etHariKerja);
        etTunjMakan = findViewById(R.id.etTunjMakan);
        etTunjTransport = findViewById(R.id.etTunjTransport);
        etGajiKotor = findViewById(R.id.etGajiKotor);
        etGajiBersih = findViewById(R.id.etGajiBersih);
        btnHitung = findViewById(R.id.btnHitung);

        btnHitung.setOnClickListener(v -> hitungGaji());
    }

    private void hitungGaji() {
        try {
            double gajiPokok = Double.parseDouble(etGajiPokok.getText().toString());
            double tunjJabatan = Double.parseDouble(etTunjJabatan.getText().toString());
            int hariKerja = Integer.parseInt(etHariKerja.getText().toString());

            double tunjMakan = hariKerja * 10000;
            double tunjTransport = hariKerja * 5000;
            double gajiKotor = gajiPokok + tunjJabatan + tunjMakan + tunjTransport;
            double pajak = gajiKotor * 0.1;
            double gajiBersih = gajiKotor - pajak;

            etTunjMakan.setText(String.valueOf(tunjMakan));
            etTunjTransport.setText(String.valueOf(tunjTransport));
            etGajiKotor.setText(String.valueOf(gajiKotor));
            etGajiBersih.setText(String.valueOf(gajiBersih));

        } catch (Exception e) {
            etGajiBersih.setText("Error input!");
        }
    }
}
