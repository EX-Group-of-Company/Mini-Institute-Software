package com.app.magneqsoftware;

import android.app.ProgressDialog;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.provider.OpenableColumns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class TakeUserDetails extends AppCompatActivity {

    private static final int PICK_FILE_REQUEST = 1;
    private EditText candidate_name, phone_number, candidate_email;
    private Button upload_resume, submit_details;
    private TextView uploaded_fileName, countdownTextView;

    private Uri fileUri;
    private File fileToUpload;
    private String fileName;

    private final String BASE_URL = "http://10.216.10.62/magneqsoftdb/applied_job_by_candidate.php";

    private String interviewId, jobRole, skills, lastDate, lastTime;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.take_user_details);

        candidate_name = findViewById(R.id.candidate_name);
        phone_number = findViewById(R.id.phone_number);
        candidate_email = findViewById(R.id.candidate_email);
        upload_resume = findViewById(R.id.upload_resume);
        uploaded_fileName = findViewById(R.id.uploaded_file_name);
        submit_details = findViewById(R.id.send_application);
        countdownTextView = findViewById(R.id.timeWithHMS);

        // Get intent data
        Intent intent = getIntent();
        interviewId = intent.getStringExtra("INTERVIEW_ID");
        jobRole = intent.getStringExtra("JOB_ROLE");
        skills = intent.getStringExtra("SKILLS");
        lastDate = intent.getStringExtra("LAST_DATE"); // e.g., "2025-10-28"
        lastTime = intent.getStringExtra("LAST_TIME"); // e.g., "17:30:00"

        // Start countdown
        startCountdownTimer(lastDate, lastTime);

        upload_resume.setOnClickListener(v -> openFileChooser());
        submit_details.setOnClickListener(v -> uploadApplication());
    }

    // ===================== File Upload Methods =====================
    private void openFileChooser() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        intent.putExtra(Intent.EXTRA_MIME_TYPES, new String[]{
                "application/pdf",
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"});
        startActivityForResult(Intent.createChooser(intent, "Select Resume"), PICK_FILE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_FILE_REQUEST && resultCode == RESULT_OK && data != null) {
            fileUri = data.getData();
            fileName = getFileName(fileUri);
            uploaded_fileName.setText(fileName);

            try {
                InputStream inputStream = getContentResolver().openInputStream(fileUri);
                fileToUpload = new File(getCacheDir(), fileName);
                FileOutputStream outputStream = new FileOutputStream(fileToUpload);
                byte[] buffer = new byte[1024];
                int len;
                while ((len = Objects.requireNonNull(inputStream).read(buffer)) > 0) {
                    outputStream.write(buffer, 0, len);
                }
                outputStream.close();
                inputStream.close();
            } catch (Exception e) {
                Toast.makeText(this, "File read error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndexOrThrow(OpenableColumns.DISPLAY_NAME));
                }
            }
        }
        if (result == null) {
            result = uri.getPath();
            int cut = result.lastIndexOf('/');
            if (cut != -1) result = result.substring(cut + 1);
        }
        return result;
    }

    // ===================== Countdown Timer =====================
    private void startCountdownTimer(String expiryDate, String expiryTime) {
        try {
            String expiryDateTimeStr = expiryDate + " " + expiryTime;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            Date expiry = sdf.parse(expiryDateTimeStr);

            if (expiry != null) {
                long remainingMillis = expiry.getTime() - System.currentTimeMillis();

                if (remainingMillis <= 0) {
                    countdownTextView.setText("00:00:00");
                    submit_details.setEnabled(false);
                    return;
                }

                new CountDownTimer(remainingMillis, 1000) {
                    @Override
                    public void onTick(long millisUntilFinished) {
                        countdownTextView.setText(formatMillis(millisUntilFinished));
                    }

                    @Override
                    public void onFinish() {
                        countdownTextView.setText("00:00:00");
                        submit_details.setEnabled(false);
                        Toast.makeText(TakeUserDetails.this, "Application period expired!", Toast.LENGTH_SHORT).show();
                    }
                }.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String formatMillis(long millis) {
        long hours = TimeUnit.MILLISECONDS.toHours(millis);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(millis) % 60;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(millis) % 60;
        return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds);
    }

    // ===================== Submit Application =====================
    private void uploadApplication() {
        if (fileToUpload == null) {
            Toast.makeText(this, "Please upload resume first", Toast.LENGTH_SHORT).show();
            return;
        }

        String name = candidate_name.getText().toString().trim();
        String phone = phone_number.getText().toString().trim();
        String email = candidate_email.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Submitting...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        OkHttpClient client = new OkHttpClient();
        MediaType MEDIA_TYPE = MediaType.parse("application/octet-stream");
        RequestBody fileBody = RequestBody.create(fileToUpload, MEDIA_TYPE);

        RequestBody requestBody = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart("interview_id", interviewId)
                .addFormDataPart("job_role", jobRole)
                .addFormDataPart("skills", skills)
                .addFormDataPart("last_day_of_apply", lastDate + " " + lastTime)
                .addFormDataPart("candidate_name", name)
                .addFormDataPart("phone_number", phone)
                .addFormDataPart("candidate_email", email)
                .addFormDataPart("uploaded_resume", fileToUpload.getName(), fileBody)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(TakeUserDetails.this, "Network error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String responseBody = response.body().string();
                runOnUiThread(progressDialog::dismiss);

                try {
                    JSONObject json = new JSONObject(responseBody);
                    String status = json.getString("status");
                    String message = json.getString("message");

                    runOnUiThread(() -> {
                        Toast.makeText(TakeUserDetails.this, message, Toast.LENGTH_LONG).show();

                        if (status.equalsIgnoreCase("success")) {
                            Intent intent = new Intent(TakeUserDetails.this, SlipNoCheck.class);
                            startActivity(intent);
                            finish();
                        }
                    });
                } catch (JSONException e) {
                    runOnUiThread(() -> Toast.makeText(TakeUserDetails.this, "Invalid server response", Toast.LENGTH_LONG).show());
                }
            }
        });
    }
}
