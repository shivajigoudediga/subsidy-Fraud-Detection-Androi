package com.example.subsidyfrauddetection;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class FullScreenImageActivity extends AppCompatActivity {

    ImageView fullImage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_full_screen_image);

        fullImage = findViewById(R.id.full_image_view);

        Bitmap bitmap = ImageStorageHelper.getInstance().getBitmap();
        if (bitmap != null) {
            fullImage.setImageBitmap(bitmap);
        }
    }
}
