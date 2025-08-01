package com.example.subsidyfrauddetection;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView resultText;
    private Button btnHome, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultText = findViewById(R.id.result_text);
        btnHome = findViewById(R.id.btn_home);
        btnExit = findViewById(R.id.btn_exit);

        // Get passed data (optional - based on what you send from previous activity)
        Intent intent = getIntent();
        String result = intent.getStringExtra("RESULT");
        if (result != null) {
            resultText.setText(result);
        }

        btnHome.setOnClickListener(v -> {
            Intent homeIntent = new Intent(ResultActivity.this, MainActivity.class);
            homeIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(homeIntent);
            finish();
        });

        btnExit.setOnClickListener(v -> finishAffinity());
    }
}
