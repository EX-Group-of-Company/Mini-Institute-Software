package com.app.magneqsoftware;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.widget.Button;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {

    Button registerBtn, loginBtn;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.start_activity);

        registerBtn = findViewById(R.id.registerBtn);
        loginBtn = findViewById(R.id.loginBtn);

        // Disable tint override
        registerBtn.setBackgroundTintList(null);
        loginBtn.setBackgroundTintList(null);

        // Convert dp → px
        float dp = getResources().getDisplayMetrics().density;
        float cornerRadius = 12 * dp; // 12dp radius

        // FINAL COLORS
        GradientDrawable registerDrawable = createButtonDrawable(
                Color.parseColor("#920404"),  // Dark Red
                cornerRadius
        );
        registerBtn.setBackground(registerDrawable);
        registerBtn.setTextColor(Color.WHITE);

        GradientDrawable loginDrawable = createButtonDrawable(
                Color.parseColor("#040D92"), // Dark Blue
                cornerRadius
        );
        loginBtn.setBackground(loginDrawable);
        loginBtn.setTextColor(Color.WHITE);

        //  Button Click Actions
        registerBtn.setOnClickListener(v ->
                startActivity(new Intent(StartActivity.this, RegisterActivity.class)));

        loginBtn.setOnClickListener(v ->
                startActivity(new Intent(StartActivity.this, LoginActivity.class)));
    }

    //  Drawable Creator
    private GradientDrawable createButtonDrawable(int backgroundColor, float radius) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(backgroundColor);
        drawable.setCornerRadius(radius);
        drawable.setShape(GradientDrawable.RECTANGLE);
        return drawable;
    }
}
