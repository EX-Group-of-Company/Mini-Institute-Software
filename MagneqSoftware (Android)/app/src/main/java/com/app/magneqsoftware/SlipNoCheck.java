package com.app.magneqsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class SlipNoCheck extends AppCompatActivity {

//    private static final String BASE_URL = "http://10.216.10.62/magneqsoftdb/db_slipnocheck.php";

    private final String BASE_URL = "http://10.96.170.62:8085/api/check-slip";

    private final OkHttpClient client = new OkHttpClient();

    EditText slipNoEditText;
    TextView textviewStatus;
    Button slipSubmitBtn;
    Button trackYourApplication;
    String user_id ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        slipNoEditText = findViewById(R.id.slipNoText_box);
        textviewStatus = findViewById(R.id.textviewStatus);
        slipSubmitBtn = findViewById(R.id.slip_submit_btn);
        trackYourApplication = findViewById(R.id.trackYourApplication);
        user_id = getIntent().getStringExtra("user_id");


        slipSubmitBtn.setOnClickListener(v -> {
            String slipNo = slipNoEditText.getText().toString().trim();
            if (user_id == null || user_id.isEmpty()) {
                Toast.makeText(this, "Critical Error: User ID not found. Please re-login.", Toast.LENGTH_LONG).show();
                // You might want to send the user back to the login screen here
                // finish();
                return; // Stop the function here to prevent the crash
            }
            if (!slipNo.isEmpty()) {
                checkSlip(slipNo, user_id);
            } else {
                Toast.makeText(this, "Enter Slip Number", Toast.LENGTH_SHORT).show();
            }
        });

        trackYourApplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //forware the id

                Intent intent = new Intent(SlipNoCheck.this,TrackApplication.class);
                intent.putExtra("user_id",user_id);
                startActivity(intent);
                finish();
            }
        });

    }

    private void checkSlip(String slipNo, String id) {
        RequestBody formBody = new FormBody.Builder()
                .add("user_id", id)
                .add("slipno", slipNo)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> {
                    slipNoEditText.setText("");
                    textviewStatus.setText("Error: " + e.getMessage());
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String resp = response.body().string();
                runOnUiThread(() -> {
                    if (response.isSuccessful() && resp.contains("SlipNo Matched")) {

                                Intent intent = new Intent(SlipNoCheck.this,SkillSection.class);
                                startActivity(intent);
                                finish();

                        Toast.makeText(getApplicationContext(), "Submitted", Toast.LENGTH_SHORT).show();
                        textviewStatus.setText("Slip Number Matched");


                    } else {
                        Toast.makeText(SlipNoCheck.this, user_id, Toast.LENGTH_SHORT).show();
                        textviewStatus.setText("Slip Number Not Matched");
                    }
                    slipNoEditText.setText("");
                });
            }
        });
    }

}
