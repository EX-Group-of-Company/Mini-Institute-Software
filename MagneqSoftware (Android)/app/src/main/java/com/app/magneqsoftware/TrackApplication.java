package com.app.magneqsoftware;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class TrackApplication extends AppCompatActivity {

    private RecyclerView trackRecyclerView;
    private TrackAdapter trackAdapter;
    private final List<AppliedJob> appliedJobList = new ArrayList<>();
    private final OkHttpClient client = new OkHttpClient();
    private static final String BASE_URL = "http://10.38.10.62/magneqsoftdb/track_application.php";
//private static final String BASE_URL = "http://magneqsoftdb.infinityfree.me/track_application.php";
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.track_your_application);

        setupRecyclerView();
        loadAppliedJobs();
    }

    private void setupRecyclerView() {
        trackRecyclerView = findViewById(R.id.trackapplicationRecycler);
        trackRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        trackAdapter = new TrackAdapter(this, appliedJobList);
        trackRecyclerView.setAdapter(trackAdapter);
    }

    private void loadAppliedJobs() {
        RequestBody requestBody = new FormBody.Builder().build(); // Empty POST

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(requestBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> Toast.makeText(TrackApplication.this,
                        "Network Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.body() == null) {
                    runOnUiThread(() -> Toast.makeText(TrackApplication.this,
                            "No data received from server", Toast.LENGTH_SHORT).show());
                    return;
                }

                final String responseStr = response.body().string().trim();
//                Log.d("SERVER_RESPONSE", "Response: " + responseStr);

                runOnUiThread(() -> {
                    try {
                        appliedJobList.clear();

                        if (responseStr.isEmpty()) {
                            // No data received
                            Toast.makeText(TrackApplication.this, "No applications found", Toast.LENGTH_SHORT).show();
                            trackAdapter.notifyDataSetChanged();
                            return;
                        }

                        JSONArray jsonArray;

                        // Try parsing as JSONArray
                        try {
                            jsonArray = new JSONArray(responseStr);
                        } catch (JSONException e) {
                            // If not an array, maybe a single JSON object
                            JSONObject obj = new JSONObject(responseStr);
                            jsonArray = new JSONArray();
                            jsonArray.put(obj);
                        }

                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject obj = jsonArray.getJSONObject(i);
                            appliedJobList.add(new AppliedJob(
                                    obj.optString("interview_id", ""),
                                    obj.optString("job_role", ""),
                                    obj.optString("skills", ""),
                                    obj.optString("applied_date", ""),
                                    obj.optString("last_day_of_apply", "")
                            ));
                        }

                        trackAdapter.notifyDataSetChanged();

                    } catch (JSONException e) {
                        Toast.makeText(TrackApplication.this,
                                "Error parsing server data. Make sure PHP returns valid JSON.",
                                Toast.LENGTH_LONG).show();
                        e.printStackTrace();
                    }
                });

            }
        });
    }

    // ======================================
    // Model Class
    // ======================================
    private static class AppliedJob {
        String interview_id, jobRole, skills, appliedDate, lastDate;

        AppliedJob(String interview_id, String jobRole, String skills, String appliedDate, String lastDate) {
            this.interview_id = interview_id;
            this.jobRole = jobRole;
            this.skills = skills;
            this.appliedDate = appliedDate;
            this.lastDate = lastDate;
        }
    }

    // ======================================
    // Adapter Class
    // ======================================
    private static class TrackAdapter extends RecyclerView.Adapter<TrackAdapter.TrackViewHolder> {
        private final Context context;
        private final List<AppliedJob> jobList;

        TrackAdapter(Context context, List<AppliedJob> jobList) {
            this.context = context;
            this.jobList = jobList;
        }

        @NonNull
        @Override
        public TrackViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.track_application_design, parent, false);
            return new TrackViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull TrackViewHolder holder, int position) {
            AppliedJob job = jobList.get(position);
            holder.jobRole.setText(job.jobRole);
            holder.requiredSkills.setText(job.skills);
            holder.appliedDate.setText(job.appliedDate);
            holder.lastDate.setText(job.lastDate);

            holder.viewButton.setOnClickListener(v -> {
                Intent intent = new Intent(context, ViewApplication.class);
                intent.putExtra("interview_id", job.interview_id);
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return jobList.size();
        }

        static class TrackViewHolder extends RecyclerView.ViewHolder {
            TextView jobRole, requiredSkills, appliedDate, lastDate;
            Button viewButton;

            TrackViewHolder(@NonNull View itemView) {
                super(itemView);
                jobRole = itemView.findViewById(R.id.Job_role);
                requiredSkills = itemView.findViewById(R.id.requrement_skills);
                appliedDate = itemView.findViewById(R.id.post_date);
                lastDate = itemView.findViewById(R.id.last_date_of_apply);
                viewButton = itemView.findViewById(R.id.view_application);
            }
        }
    }
}
