package com.example.subsidyfrauddetection;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnCaptureAadhaar, btnCaptureSelfie, btnCheckLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCaptureAadhaar = findViewById(R.id.btn_capture_aadhaar);
        btnCaptureSelfie = findViewById(R.id.btn_capture_selfie);
        btnCheckLocation = findViewById(R.id.btn_check_location);

        btnCaptureAadhaar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AadhaarOCRActivity.class);
            startActivity(intent);
        });

        btnCaptureSelfie.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SelfieCaptureActivity.class);
            startActivity(intent);
        });

        btnCheckLocation.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LocationActivity.class);
            startActivity(intent);
        });
    }
}