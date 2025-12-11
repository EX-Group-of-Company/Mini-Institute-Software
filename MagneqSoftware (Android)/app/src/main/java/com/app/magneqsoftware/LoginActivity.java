package com.app.magneqsoftware;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.app.magneqsoftware.jwt.ApiClient;
import com.app.magneqsoftware.jwt.TokenManager;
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

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button login;
    TextView reset_password;
//    private final String BASE_URL = "http://10.96.170.62/magneqsoftdb/login_user.php";
    private final String BASE_URL = "http://10.38.10.62:8085/api/login";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        MaterialButton backBtn = findViewById(R.id.back_btn);
        email = findViewById(R.id.useremail);
        password = findViewById(R.id.userpassword);
        login = findViewById(R.id.btnlogin);
        reset_password = findViewById(R.id.reset_password);

        backBtn.setOnClickListener(v -> onBackPressed());

        reset_password.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, ResetActivity.class))
        );

        login.setOnClickListener(v -> loginUser());
    }

    private void loginUser() {

        String email_text = email.getText().toString().trim();
        String password_text = password.getText().toString().trim();

        if (email_text.isEmpty() || password_text.isEmpty()) {
            Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
            return;
        }

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Logging in…");
        progressDialog.setCancelable(false);
        progressDialog.show();


        //step 1
        OkHttpClient client = ApiClient.getClient(LoginActivity.this);
        //step 2
        RequestBody requestBody = new FormBody.Builder()
                .add("email", email_text)
                .add("password", password_text)
                .build();
        //step 3
        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();
//        step 4
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> {
                    progressDialog.dismiss();
                    Toast.makeText(LoginActivity.this,
                            "Network Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                String responseData = response.body().string();
                Log.d("LOGIN_RESPONSE", responseData);

                runOnUiThread(progressDialog::dismiss);

                try {
                    JSONObject jsonObject = new JSONObject(responseData);
                    String status = jsonObject.optString("status");
                    String role = jsonObject.optString("role");
                    String message = jsonObject.optString("message");
                    String user_id = jsonObject.optString("user_id");
                    String token = jsonObject.optString("token");

                    runOnUiThread(() -> {
                        if (status.equalsIgnoreCase("success")) {

                            // ✅ Store JWT Properly
                            TokenManager tokenManager = new TokenManager(LoginActivity.this);
                            tokenManager.saveToken(token);

                            // ✅ Save other user data
                            getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                                    .edit()
                                    .putString("USER_ID", user_id)
                                    .putString("ROLE", role)
                                    .apply();

                            Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();

                            if (role.equalsIgnoreCase("admin")) {
                                startActivity(new Intent(LoginActivity.this, AdminMainActivity.class).putExtra("user_id",user_id));
                            } else {
                                startActivity(new Intent(LoginActivity.this, StudentMainActivity.class).putExtra("user_id",user_id));


                            }
                            finish();

                        } else {
                            Toast.makeText(LoginActivity.this, message, Toast.LENGTH_SHORT).show();
                        }
                    });

                } catch (JSONException e) {
                    runOnUiThread(() ->
                            Toast.makeText(LoginActivity.this, "Invalid server response",
                                    Toast.LENGTH_SHORT).show()
                    );
                }
            }
        });
    }
}
