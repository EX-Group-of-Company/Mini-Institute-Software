package com.app.magneqsoftware;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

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

public class RegisterActivity extends AppCompatActivity {

    EditText userName, phoneNumber, userEmail, userPassword, userCity;
    Spinner userState;
    Button registerBtn;
    CheckBox termsAndConditions;
    //private final String BASE_URL = "http://10.96.170.62/magneqsoftdb/register_user.php";
    private final String BASE_URL = "http://10.38.10.62:8085/api/register";

    String userID;
    String role = "user";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register_activity);

        userName = findViewById(R.id.user_name);
        phoneNumber = findViewById(R.id.phone_number);
        userEmail = findViewById(R.id.user_email);
        userPassword = findViewById(R.id.user_password);
        userCity = findViewById(R.id.user_city);
        userState = findViewById(R.id.state_spinner);
        registerBtn = findViewById(R.id.btn_register);
        termsAndConditions = findViewById(R.id.check_terms);

        MaterialButton backBtn = findViewById(R.id.back_btn);
        backBtn.setOnClickListener(v -> onBackPressed());

        userState.setSelection(0);

        // Spinner Item Change Logging
        userState.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                Log.d("STATE_SELECT", "Selected State: " + parent.getItemAtPosition(position));
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                Log.w("STATE_SELECT", "No state selected!");
            }
        });

        registerBtn.setEnabled(false);
        registerBtn.setAlpha(0.5f);

        termsAndConditions.setOnCheckedChangeListener((buttonView, isChecked) -> {
            registerBtn.setEnabled(isChecked);
            registerBtn.setAlpha(isChecked ? 1f : 0.5f);
        });

        registerBtn.setOnClickListener(v -> registerUser());
    }

    private String genRendUID() {
        String phone = phoneNumber.getText().toString().trim();
        String digits = phone.replaceAll("\\D+", "");

        if (digits.length() < 4) digits = String.format("%04d", Integer.parseInt(digits));

        String last4 = digits.substring(digits.length() - 4);
        long timePart = System.currentTimeMillis() % 100000;

        userID = "USIDMG" + last4 + timePart;
        return userID;
    }

    private void registerUser() {

        String PhoneNumber = phoneNumber.getText().toString().trim();
        if (PhoneNumber.length() != 10) {
            Toast.makeText(this, "Enter valid 10-digit phone number", Toast.LENGTH_SHORT).show();
            return;
        }

        String UserName = userName.getText().toString().trim();
        String UserEmail = userEmail.getText().toString().trim();
        String UserPassword = userPassword.getText().toString().trim();
        String UserCity = userCity.getText().toString().trim();
        String UserState = userState.getSelectedItem().toString();
        String Role = role;

        if (UserName.isEmpty() || UserEmail.isEmpty() || UserPassword.isEmpty() ||
                UserCity.isEmpty() || UserState.isEmpty() ||
                !termsAndConditions.isChecked()) {

            Toast.makeText(this, "Please fill all the fields", Toast.LENGTH_SHORT).show();
            return;
        }

        genRendUID();
        Log.d("UID_DEBUG", "Generated UID: " + userID);
        Log.d("STATE_DEBUG", "Final State for API: " + UserState);

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Registering user...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        OkHttpClient client = new OkHttpClient();

        RequestBody requestBody = new FormBody.Builder()
                .add("user_id", userID)
                .add("role", Role)
                .add("username", UserName)
                .add("phone_number", PhoneNumber)
                .add("email", UserEmail)
                .add("password", UserPassword)
                .add("city", UserCity)
                .add("state", UserState)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e("OKHTTP_ERROR", "API Failed: " + e.getMessage(), e);
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(RegisterActivity.this, "Unable to connect server", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String responseData = response.body().string();
                Log.d("SERVER_RESPONSE", "Response: " + responseData);

                runOnUiThread(progressDialog::dismiss);

                try {
                    JSONObject jsonObject = new JSONObject(responseData);
                    String status = jsonObject.getString("status");
                    String message = jsonObject.getString("message");

                    runOnUiThread(() -> {
                        Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_SHORT).show();
                        if (status.equalsIgnoreCase("success")) {
                            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
                            finish();
                        }
                    });

                } catch (JSONException e) {
                    Log.e("JSON_ERROR", "Parsing Error: " + e.getMessage());
                    runOnUiThread(() ->
                            Toast.makeText(RegisterActivity.this, "Invalid server response", Toast.LENGTH_SHORT).show()
                    );
                }
            }
        });
    }
}
