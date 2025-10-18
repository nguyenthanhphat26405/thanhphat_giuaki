package com.example.thanhphat_giuaki;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);
        EditText edtSo1 = findViewById(R.id.edtSo1);
        EditText edtSo2 = findViewById(R.id.edtSo2);
        EditText edtTong = findViewById(R.id.edtTong);
        Button btnKiemTra = findViewById(R.id.btnKiemTra);
        btnKiemTra.setOnClickListener(v -> {
            int so1 = Integer.parseInt(edtSo1.getText().toString());
            int so2 = Integer.parseInt(edtSo2.getText().toString());
            int tongNhap = Integer.parseInt(edtTong.getText().toString());
            Intent i = new Intent(MainActivity.this, man2.class);
            i.putExtra("soA", so1);
            i.putExtra("soB", so2);
            i.putExtra("tongNhap", tongNhap);
            startActivity(i);
        });


    }
}