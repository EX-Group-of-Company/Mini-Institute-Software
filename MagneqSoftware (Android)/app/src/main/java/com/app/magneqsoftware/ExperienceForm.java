package com.app.magneqsoftware;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Objects;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ExperienceForm extends AppCompatActivity {

    EditText slipNo,etName, etQualification, etTotalExp, etRelevantExp, etCurrentCtc,
            etExpectedCtc, etPhone, etEmail, etCompanyName, etTechnology, etNoticePeriod;

    Button btnSubmit;

    private String user_id = "";

    AlertDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_experence_form);

        user_id = getIntent().getStringExtra("user_id");

        initUI();

        btnSubmit.setOnClickListener(v -> {
            if (!validate()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }
            submitForm();
        });
    }

    private void initUI() {
        slipNo = findViewById(R.id.etSlipNo);
        etName = findViewById(R.id.etName);
        etQualification = findViewById(R.id.etQualification);
        etTotalExp = findViewById(R.id.etTotalExp);
        etRelevantExp = findViewById(R.id.etRelevantExp);
        etCurrentCtc = findViewById(R.id.etCurrentCtc);
        etExpectedCtc = findViewById(R.id.etExpectedCtc);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etCompanyName = findViewById(R.id.etCompany);
        etTechnology = findViewById(R.id.etTechnology);
        etNoticePeriod = findViewById(R.id.etNotice);

        btnSubmit = findViewById(R.id.btnSubmit);

        progressDialog = new AlertDialog.Builder(this)
                .setCancelable(false)
                .setView(R.layout.progress_loader)
                .create();
    }

    // ---------------------------------------------
    // VALIDATION
    // ---------------------------------------------
    private boolean validate() {
        return !(
                isEmpty(etName) ||
                        isEmpty(slipNo) ||
                        isEmpty(etQualification) ||
                        isEmpty(etTotalExp) ||
                        isEmpty(etRelevantExp) ||
                        isEmpty(etCurrentCtc) ||
                        isEmpty(etExpectedCtc) ||
                        isEmpty(etPhone) ||
                        isEmpty(etEmail) ||
                        isEmpty(etCompanyName) ||
                        isEmpty(etTechnology) ||
                        isEmpty(etNoticePeriod)
        );
    }

    private boolean isEmpty(EditText et) {
        String value = et.getText().toString().trim();
        if (value.isEmpty()) {
            et.setError("Required");
            et.requestFocus();
            return true;
        }
        return false;
    }

    // ---------------------------------------------
    // API SUBMIT
    // ---------------------------------------------
    private void submitForm() {

        String slip_No = slipNo.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String qualification = etQualification.getText().toString().trim();
        String totalExp = etTotalExp.getText().toString().trim();
        String relevantExp = etRelevantExp.getText().toString().trim();
        String currentCtc = etCurrentCtc.getText().toString().trim();
        String expectedCtc = etExpectedCtc.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String companyName = etCompanyName.getText().toString().trim();
        String technology = etTechnology.getText().toString().trim();
        String noticePeriod = etNoticePeriod.getText().toString().trim();

        progressDialog.show();

        OkHttpClient client = new OkHttpClient();

        RequestBody requestBody = new FormBody.Builder()
//                .add("user_id", user_id == null ? "" : user_id)
                .add("slip_no", slip_No)
                .add("name", name)
                .add("qualification", qualification)
                .add("total_exp", totalExp)
                .add("relevant_exp", relevantExp)
                .add("current_ctc", currentCtc)
                .add("expected_ctc", expectedCtc)
                .add("phone_no", phone)
                .add("email", email)
                .add("company_name", companyName)
                .add("technology", technology)
                .add("notice_period", noticePeriod)
                .build();

        String BASE_URL = "http://10.38.10.62:8085/api/experience_form";

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {

            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("OKHTTP_ERROR", Objects.requireNonNull(e.getMessage()));
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(ExperienceForm.this, "Unable to connect to server", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String responseData = response.body().string();
                Log.d("SERVER_RESPONSE", responseData);

                runOnUiThread(() -> progressDialog.dismiss());

                try {
                    JSONObject json = new JSONObject(responseData);

                    String status = json.optString("status");
                    String message = json.optString("message");

                    runOnUiThread(() -> {
                        Toast.makeText(ExperienceForm.this, message, Toast.LENGTH_SHORT).show();

                        if (status.equalsIgnoreCase("success")) {
                            startActivity(new Intent(ExperienceForm.this, SkillSection.class).putExtra("user_id", user_id));
                            finish();
                        }
                    });

                } catch (JSONException e) {
                    Log.e("JSON_ERROR", Objects.requireNonNull(e.getMessage()));
                    runOnUiThread(() ->
                            Toast.makeText(ExperienceForm.this, "Invalid server response", Toast.LENGTH_SHORT).show());
                }
            }
        });
    }
}
