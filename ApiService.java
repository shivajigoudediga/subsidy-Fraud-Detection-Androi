package com.example.subsidyfrauddetection;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ApiService {
    @Multipart
    @POST("/api/upload")
    Call<ResponseBody> uploadImage(
            @Part MultipartBody.Part aadharImage,
            @Part MultipartBody.Part selfieImage,
            @Part("latitude") RequestBody latitude,
            @Part("longitude") RequestBody longitude
    );
}
