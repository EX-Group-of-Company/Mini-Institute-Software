package com.app.magneqsoftware;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class ViewApplication extends AppCompatActivity {

    private TextView tvInterviewId, tvLastDate, tvJobRole, tvAppliedDate, tvDescriptionDetails, tvStatus;
    private Button btnBack;
    private final OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_application);

        initializeViews();

        btnBack.setOnClickListener(v -> finish());

        fetchApplicationDetails();
    }

    private void initializeViews() {
        tvInterviewId = findViewById(R.id.interview_id);
        tvLastDate = findViewById(R.id.last_date);
        tvJobRole = findViewById(R.id.Job_role);
        tvAppliedDate = findViewById(R.id.applied_date);
        tvDescriptionDetails = findViewById(R.id.description_details);
        tvStatus = findViewById(R.id.status);
        btnBack = findViewById(R.id.btn_back);
    }

    private void fetchApplicationDetails() {
        String interviewId = getIntent().getStringExtra("interview_id");
        if (interviewId == null || interviewId.isEmpty()) {
            Toast.makeText(this, "No interview_id found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        String BASE_URL = "http://10.38.10.62/magneqsoftdb/view_application.php?interview_id=" + interviewId;
//        String BASE_URL = "http://magneqsoftdb.infinityfree.me/view_application.php?interview_id=" + interviewId;
        Request request = new Request.Builder().url(BASE_URL).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(ViewApplication.this,
                        "Failed to load data. Check your connection.", Toast.LENGTH_LONG).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull okhttp3.Response response) throws IOException {
                if (!response.isSuccessful()) {
                    runOnUiThread(() -> Toast.makeText(ViewApplication.this,
                            "Server Error: " + response.code(), Toast.LENGTH_SHORT).show());
                    return;
                }

                final String responseBody = response.body() != null ? response.body().string().trim() : "";

                if (responseBody.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(ViewApplication.this,
                            "No application data found", Toast.LENGTH_SHORT).show());
                    return;
                }

                try {
                    JSONObject jsonObject = new JSONObject(responseBody);

                    if (!jsonObject.optString("status").equals("success")) {
                        runOnUiThread(() -> Toast.makeText(ViewApplication.this,
                                jsonObject.optString("message", "No data found"), Toast.LENGTH_SHORT).show());
                        return;
                    }

                    String interviewIdResp = jsonObject.optString("interview_id", "");
                    String lastDate = jsonObject.optString("last_date_of_apply", "");
                    String jobRole = jsonObject.optString("job_role", "");
                    String appliedDate = jsonObject.optString("applied_date", "");
                    String description = jsonObject.optString("job_description", "");
                    String status = jsonObject.optString("status_text", "");

                    runOnUiThread(() -> populateUi(interviewIdResp, lastDate, jobRole, appliedDate, description, status));

                } catch (JSONException e) {
                    e.printStackTrace();
                    runOnUiThread(() -> Toast.makeText(ViewApplication.this,
                            "Error parsing server data", Toast.LENGTH_SHORT).show());
                    Log.e("ViewApplication", "JSON Error: " + e.getMessage());
                }
            }
        });
    }

    private void populateUi(String interviewId, String lastDate,
                            String jobRole, String appliedDate, String description, String status) {

        tvInterviewId.setText(interviewId);
        tvLastDate.setText(lastDate);
        tvJobRole.setText(jobRole);
        tvAppliedDate.setText(appliedDate);
        tvDescriptionDetails.setText(description.replace("\\n", "\n"));
        tvStatus.setText(status);
    }
}
