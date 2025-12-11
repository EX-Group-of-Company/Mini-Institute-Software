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

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class FrasherForm extends AppCompatActivity {

    EditText slipNo, fullName, fatherName, age, phoneNo, email, qualification,
            PG_YOP, PG_percent, degree_YOP, degree_percent, inter_YOP, inter_percent,
            SSC_YOP, SSC_percent, CollegeName, referred_by;

    Button submit;

    private String user_id = "";
    private final String BASE_URL = "http://10.38.10.62:8085/api/frasher_form";

    AlertDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frasher_form);

        // Get user ID (if passed)
        user_id = getIntent().getStringExtra("user_id");

        initUI();

        submit.setOnClickListener(v -> {
            if (!validate()) {
                Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }
            submitForm();
        });
    }

    private void initUI() {

        slipNo = findViewById(R.id.etSlipNo);
        fullName = findViewById(R.id.etName);
        fatherName = findViewById(R.id.etFatherName);
        age = findViewById(R.id.etAge);
        phoneNo = findViewById(R.id.etPhone);
        email = findViewById(R.id.etEmail);
        qualification = findViewById(R.id.etQualification);
        PG_YOP = findViewById(R.id.etPgYop);
        PG_percent = findViewById(R.id.etPgPercent);
        degree_YOP = findViewById(R.id.etDegreeYop);
        degree_percent = findViewById(R.id.etGradPercent);
        inter_YOP = findViewById(R.id.etInterYop);
        inter_percent = findViewById(R.id.etInterPercent);
        SSC_YOP = findViewById(R.id.etSscYop);
        SSC_percent = findViewById(R.id.etSscPercent);
        CollegeName = findViewById(R.id.etCollege);
        referred_by = findViewById(R.id.etReferredBy);

        submit = findViewById(R.id.btnSubmit);

        progressDialog = new AlertDialog.Builder(this)
                .setCancelable(false)
                .setView(R.layout.progress_loader)   // custom loader layout (optional)
                .create();
    }

    // ✔ Clean reusable validation
    private boolean validate() {
        return !(
                isEmpty(slipNo) ||
                        isEmpty(fullName) ||
                        isEmpty(fatherName) ||
                        isEmpty(age) ||
                        isEmpty(phoneNo) ||
                        isEmpty(email) ||
                        isEmpty(qualification) ||
                        isEmpty(PG_YOP) ||
                        isEmpty(PG_percent) ||
                        isEmpty(degree_YOP) ||
                        isEmpty(degree_percent) ||
                        isEmpty(inter_YOP) ||
                        isEmpty(inter_percent) ||
                        isEmpty(SSC_YOP) ||
                        isEmpty(SSC_percent) ||
                        isEmpty(CollegeName) ||
                        isEmpty(referred_by)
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

    private void submitForm() {

        String slip_no = slipNo.getText().toString().trim();
        String full_name = fullName.getText().toString().trim();
        String father_name = fatherName.getText().toString().trim();
        String agee = age.getText().toString().trim();
        String phone_no = phoneNo.getText().toString().trim();
        String emaill = email.getText().toString().trim();
        String qualificationn = qualification.getText().toString().trim();
        String pg_yop = PG_YOP.getText().toString().trim();
        String pg_percent = PG_percent.getText().toString().trim();
        String degree_yop = degree_YOP.getText().toString().trim();
        String degree_percentt = degree_percent.getText().toString().trim();
        String inter_yop = inter_YOP.getText().toString().trim();
        String inter_perceent = inter_percent.getText().toString().trim();
        String ssc_yop = SSC_YOP.getText().toString().trim();
        String ssc_percent = SSC_percent.getText().toString().trim();
        String college_name = CollegeName.getText().toString().trim();
        String refer_by = referred_by.getText().toString().trim();

        progressDialog.show();

        OkHttpClient client = new OkHttpClient();

        RequestBody requestBody = new FormBody.Builder()
                .add("user_id", user_id == null ? "" : user_id)
                .add("slip_no", slip_no)
                .add("full_name", full_name)
                .add("father_name", father_name)
                .add("age", agee)
                .add("phone_no", phone_no)
                .add("email", emaill)
                .add("qualification", qualificationn)
                .add("pg_yop", pg_yop)
                .add("pg_percent", pg_percent)
                .add("degree_yop", degree_yop)
                .add("degree_percent", degree_percentt)
                .add("inter_yop", inter_yop)
                .add("inter_percent", inter_perceent)
                .add("ssc_yop", ssc_yop)
                .add("ssc_percent", ssc_percent)
                .add("college_name", college_name)
                .add("referred_by", refer_by)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("OKHTTP_ERROR", "API Failed: " + e.getMessage());
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(FrasherForm.this, "Unable to connect to server", Toast.LENGTH_SHORT).show();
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
                        Toast.makeText(FrasherForm.this, message, Toast.LENGTH_SHORT).show();

                        if (status.equalsIgnoreCase("success")) {
                            startActivity(new Intent(FrasherForm.this, SkillSection.class).putExtra("user_id", user_id));
                            finish();
                        }
                    });

                } catch (JSONException e) {
                    Log.e("JSON_ERROR", "Parsing error: " + e.getMessage());
                    runOnUiThread(() ->
                            Toast.makeText(FrasherForm.this, "Invalid server response", Toast.LENGTH_SHORT).show()
                    );
                }
            }
        });
    }
}
