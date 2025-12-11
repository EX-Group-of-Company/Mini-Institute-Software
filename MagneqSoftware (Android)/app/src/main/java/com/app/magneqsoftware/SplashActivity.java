package com.app.magneqsoftware;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.app.magneqsoftware.jwt.TokenManager;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TokenManager tokenManager = new TokenManager(this);
        String token = tokenManager.getToken();

        if (token != null && !token.isEmpty()) {

            // Load saved values
            String role = getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                    .getString("ROLE", "");

            String userId = getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                    .getString("USER_ID", null);

            // If somehow role saved but userId missing → force login
            if (userId == null) {
                startActivity(new Intent(this, StartActivity.class));
                finish();
                return;
            }

            // Redirect based on role
            Intent intent;
            if (role.equalsIgnoreCase("admin")) {
                intent = new Intent(this, AdminMainActivity.class);
            } else {
                intent = new Intent(this, StudentMainActivity.class);
            }
            intent.putExtra("user_id", userId);
            startActivity(intent);

        } else {
            startActivity(new Intent(this, StartActivity.class));
        }

        finish();
    }
}
