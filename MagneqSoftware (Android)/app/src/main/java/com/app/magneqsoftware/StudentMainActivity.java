package com.app.magneqsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.app.magneqsoftware.jwt.TokenManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;

import java.util.Objects;

public class StudentMainActivity extends AppCompatActivity {

    String user_id;
    BottomNavigationView bottomNavigationView;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    ActionBarDrawerToggle actionBarDrawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.student_activity_main);

        user_id = getIntent().getStringExtra("user_id");
        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        // 🔹 Handle bottom navigation item clicks
        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null; // Initialize with null for cleaner logic

            if (item.getItemId() == R.id.nav_course) {
                selectedFragment = new CourseFragment();
            } else if (item.getItemId() == R.id.nav_statting) {
                selectedFragment = new StaffingFragement();
            } else if (item.getItemId() == R.id.nav_intership) {
                selectedFragment = new InternshipFragment();
            } else if (item.getItemId() == R.id.nav_exam) {
                selectedFragment = new ExamFragment();
            } else if (item.getItemId() == R.id.nav_interview) {
                // IMPORTANT: Jab InterviewFragment banayein to user_id pass karein
                // selectedFragment = InterviewFragment.newInstance(user_id);
                // Abhi ke liye simple rakhte hain:
                selectedFragment = new InterviewFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }

            return true;
        });

        // FIX: Yahan default fragment set karein.
        // Yeh line listener ko trigger karegi aur CourseFragment ko load karegi.
        // Isse icon bhi apen aap highlight ho jayega.
        if (savedInstanceState == null) {
            bottomNavigationView.setSelectedItemId(R.id.nav_course);
        }

        drawerLayout = findViewById(R.id.drawerlayout_student);
        navigationView = findViewById(R.id.navigation_view_student);
        toolbar = findViewById(R.id.navtoolbar_student);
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

                } else if (itemId == R.id.nav_student_enrolledCourse) {
                    Log.i("MENU_DRAWER_TAG", "Student Enrolled Course is clicked");

                } else if (itemId == R.id.nav_news) {
                    Log.i("MENU_DRAWER_TAG", "News Tab is clicked");

                } else if (itemId == R.id.nav_admin_Share) {
                    Log.i("MENU_DRAWER_TAG", "Share item is clicked");

                } else if (itemId == R.id.nav_admin_contactUs) {
                    Log.i("MENU_DRAWER_TAG", "Contact Us item is clicked");

                } else if (itemId == R.id.nav_admin_setting) {
                    Log.i("MENU_DRAWER_TAG", "Setting item is clicked");

                } else if (itemId == R.id.nav_student_logout) {
                    Log.i("MENU_DRAWER_TAG", "Logout item is clicked");

                    TokenManager tokenManager = new TokenManager(StudentMainActivity.this);
                    tokenManager.clear();

                    getSharedPreferences("APP_PREFS", MODE_PRIVATE)
                            .edit()
                            .clear()
                            .apply();

                    Intent intent = new Intent(StudentMainActivity.this, LoginActivity.class);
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


    private void loadFragment(Fragment fragment) {
        // Important: user_id ko fragment me pass karna ek acchi practice hai
        // Taki fragment uss user ka data fetch kar sake.
        // Bundle args = new Bundle();
        // args.putString("user_id", user_id);
        // fragment.setArguments(args);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.flFragment, fragment)
                .commit();
    }
}