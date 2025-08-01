package com.example.subsidyfrauddetection;

import android.graphics.Bitmap;

public class ImageStorageHelper {
    private static final ImageStorageHelper instance = new ImageStorageHelper();
    private Bitmap bitmap;

    private ImageStorageHelper() {}

    public static ImageStorageHelper getInstance() {
        return instance;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }
}
