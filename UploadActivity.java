package com.example.subsidyfrauddetection;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.subsidyfrauddetection.network.ApiClient;
import com.example.subsidyfrauddetection.network.MyApiService;
import com.example.subsidyfrauddetection.utils.FileUtilses;

import org.json.JSONObject;

import java.io.File;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UploadActivity extends AppCompatActivity {

    private static final int AADHAAR_REQUEST_CODE = 101;
    private static final int SELFIE_REQUEST_CODE = 102;

    private Uri aadhaarUri, selfieUri;
    private ImageView aadhaarPreview, selfiePreview;
    private Button btnSelectAadhaar, btnSelectSelfie, btnUpload;

    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload);

        aadhaarPreview = findViewById(R.id.img_aadhaar);
        selfiePreview = findViewById(R.id.img_selfie);
        btnSelectAadhaar = findViewById(R.id.btn_select_aadhaar);
        btnSelectSelfie = findViewById(R.id.btn_select_selfie);
        btnUpload = findViewById(R.id.btn_upload);

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Uploading...");
        progressDialog.setCancelable(false);

        btnSelectAadhaar.setOnClickListener(v -> pickImageFromGallery(AADHAAR_REQUEST_CODE));
        btnSelectSelfie.setOnClickListener(v -> pickImageFromGallery(SELFIE_REQUEST_CODE));
        btnUpload.setOnClickListener(v -> {
            if (aadhaarUri != null && selfieUri != null) {
                uploadImages();
            } else {
                Toast.makeText(this, "Select both images", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void pickImageFromGallery(int requestCode) {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Select Image"), requestCode);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri selectedUri = data.getData();

            if (requestCode == AADHAAR_REQUEST_CODE) {
                aadhaarUri = selectedUri;
                aadhaarPreview.setImageURI(aadhaarUri);
            } else if (requestCode == SELFIE_REQUEST_CODE) {
                selfieUri = selectedUri;
                selfiePreview.setImageURI(selfieUri);
            }
        }
    }

    private void uploadImages() {
        try {
            File aadhaarFile = FileUtilses.getFileFromUri(this, aadhaarUri);
            File selfieFile = FileUtilses.getFileFromUri(this, selfieUri);

            RequestBody aadhaarReqBody = RequestBody.create(MediaType.parse("image/*"), aadhaarFile);
            RequestBody selfieReqBody = RequestBody.create(MediaType.parse("image/*"), selfieFile);

            MultipartBody.Part aadhaarPart = MultipartBody.Part.createFormData("aadharImage", aadhaarFile.getName(), aadhaarReqBody);
            MultipartBody.Part selfiePart = MultipartBody.Part.createFormData("selfieImage", selfieFile.getName(), selfieReqBody);

            RequestBody latitude = RequestBody.create(MediaType.parse("text/plain"),
                    String.valueOf(LocationActivity.latitude));
            RequestBody longitude = RequestBody.create(MediaType.parse("text/plain"),
                    String.valueOf(LocationActivity.longitude));

            MyApiService apiService = ApiClient.getClient().create(MyApiService.class);

            progressDialog.show();

            Call<ResponseBody> call = apiService.uploadImage(aadhaarPart, selfiePart, latitude, longitude);
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    progressDialog.dismiss();
                    if (response.isSuccessful() && response.body() != null) {
                        try {
                            String json = response.body().string();
                            JSONObject obj = new JSONObject(json);
                            String prediction = obj.getString("prediction");
                            Toast.makeText(UploadActivity.this, "Result: " + prediction, Toast.LENGTH_LONG).show();
                        } catch (Exception e) {
                            Toast.makeText(UploadActivity.this, "Parse error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    } else {
                        Toast.makeText(UploadActivity.this, "Upload failed: " + response.code(), Toast.LENGTH_LONG).show();
                    }
                }


                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    progressDialog.dismiss();
                    Toast.makeText(UploadActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                }
            });

        } catch (Exception e) {
            Toast.makeText(this, "File error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
