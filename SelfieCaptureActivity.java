// File: SelfieCaptureActivity.java
package com.example.subsidyfrauddetection;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SelfieCaptureActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;
    private ImageView selfiePreview;
    private Bitmap selfieBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selfie_capture);

        Button btnTakeSelfie = findViewById(R.id.btn_take_selfie);
        Button btnNext = findViewById(R.id.btn_next);
        selfiePreview = findViewById(R.id.selfie_preview);

        btnTakeSelfie.setOnClickListener(v -> dispatchTakePictureIntent());

        btnNext.setOnClickListener(v -> {
            if (selfieBitmap != null) {
                // Pass image to next activity or upload
                Intent intent = new Intent(SelfieCaptureActivity.this, LocationActivity.class);
                intent.putExtra("selfieBitmap", selfieBitmap);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please capture selfie first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(takePictureIntent, REQUEST_IMAGE_CAPTURE);
        } else {
            Toast.makeText(this, "Camera not available", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_IMAGE_CAPTURE && resultCode == Activity.RESULT_OK) {
            Bundle extras = data.getExtras();
            selfieBitmap = (Bitmap) extras.get("data");
            selfiePreview.setImageBitmap(selfieBitmap);
        }
    }
}
