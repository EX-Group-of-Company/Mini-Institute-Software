package com.app.magneqsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.app.magneqsoftware.jwt.TokenManager;
import com.google.android.material.navigation.NavigationView;

import java.util.Objects;

public class AdminMainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    ActionBarDrawerToggle actionBarDrawerToggle;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_main_activity);

        drawerLayout = findViewById(R.id.drawerlayout);
        navigationView = findViewById(R.id.navigation_view);
        toolbar = findViewById(R.id.navtoolbar);
        setSupportActionBar(toolbar);

        actionBarDrawerToggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar, R.string.menu_open, R.string.menu_close);

        drawerLayout.addDrawerListener(actionBarDrawerToggle);
        actionBarDrawerToggle.syncState();

        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

//        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
//            @Override
//            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
//                switch (menuItem.getItemId()) {
//                    case R.id.nav_admin_home:
//                        Log.i("MENU_DRAWER_TAG", "Home item is clicked");
//                        drawerLayout.closeDrawer(GravityCompat.START);
//                        break;
//                }
//                return true;
//            }
//        });
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                int itemId = menuItem.getItemId();

                if (itemId == R.id.nav_admin_home) {
                    Log.i("MENU_DRAWER_TAG", "Home item is clicked");

                } else if (itemId == R.id.nav_admin_search) {
                    Log.i("MENU_DRAWER_TAG", "Search item is clicked");

                } else if (itemId == R.id.nav_admin_studentlist) {
                    Log.i("MENU_DRAWER_TAG", "Student List item is clicked");

                } else if (itemId == R.id.nav_admin_add_course) {
                    Log.i("MENU_DRAWER_TAG", "Add Course item is clicked");

                } else if (itemId == R.id.nav_admin_studentlist) {
                    Log.i("MENU_DRAWER_TAG", "Student List item is clicked");

                } else if (itemId == R.id.nav_admin_Share) {
                    Log.i("MENU_DRAWER_TAG", "Share item is clicked");

                } else if (itemId == R.id.nav_admin_contactUs) {
                    Log.i("MENU_DRAWER_TAG", "Contact Us item is clicked");

                } else if (itemId == R.id.nav_admin_setting) {
                    Log.i("MENU_DRAWER_TAG", "Setting item is clicked");

                } else if (itemId == R.id.nav_admin_logout) {
                Log.i("MENU_DRAWER_TAG", "Logout item is clicked");

                TokenManager tokenManager = new TokenManager(AdminMainActivity.this);
                tokenManager.clear();

                getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                        .edit()
                        .clear()
                        .apply();

                Intent intent = new Intent(AdminMainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }


            // Click ke baad drawer ko band kar dein
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });




    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
