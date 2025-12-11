package com.app.magneqsoftware;

import android.annotation.SuppressLint;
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

public class InterviewsSkillList extends AppCompatActivity {

    private RecyclerView interviewRecyclerView;
    private InterviewAdapter interviewAdapter;
    private final List<Interview> interviewList = new ArrayList<>();
    private final OkHttpClient client = new OkHttpClient();
    private static final String BASE_URL = "http://10.38.10.62:8085/api/interviewlist_byskills";
    private int skillId;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.interview_listby_group);

        Intent intent = getIntent();
        if (intent != null) {
            skillId = intent.getIntExtra("skillId", -1);
        }

        if (skillId == -1) {
            Toast.makeText(this, "Invalid Skill ID!", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        setupRecyclerView();
        loadInterviewsData(skillId);
    }

    private void setupRecyclerView() {
        interviewRecyclerView = findViewById(R.id.interviewRecycler);
        interviewRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        interviewAdapter = new InterviewAdapter(this, interviewList);
        interviewRecyclerView.setAdapter(interviewAdapter);
    }

    private void loadInterviewsData(int currentSkillId) {
        RequestBody formBody = new FormBody.Builder()
                .add("id", String.valueOf(currentSkillId))
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(InterviewsSkillList.this, "Network Error: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.body() == null) {
                    runOnUiThread(() ->
                            Toast.makeText(InterviewsSkillList.this, "No Response!", Toast.LENGTH_SHORT).show()
                    );
                    return;
                }

                final String jsonResponse = response.body().string().trim();
                Log.d("ServerResponse", jsonResponse);

                runOnUiThread(() -> {
                    try {
                        JSONObject mainObj = new JSONObject(jsonResponse);
                        String status = mainObj.optString("status");

                        interviewList.clear();

                        if ("success".equalsIgnoreCase(status)) {
                            JSONArray array = mainObj.getJSONArray("response");

                            for (int i = 0; i < array.length(); i++) {
                                JSONObject obj = array.getJSONObject(i);

                                interviewList.add(new Interview(
                                        obj.optString("interview_id"),
                                        obj.optString("job_role"),
                                        obj.optString("skills"),
                                        obj.optString("post_date"),
                                        obj.optString("last_date_of_aply"),
                                        obj.optString("last_time_to_apply"), // keep for forward
                                        obj.optString("job_description")
                                ));
                            }

                            interviewAdapter.notifyDataSetChanged();
                        } else {
                            Toast.makeText(InterviewsSkillList.this,
                                    mainObj.optString("message", "Not Found"),
                                    Toast.LENGTH_SHORT).show();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(InterviewsSkillList.this, "Data Parse Error!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    private static class Interview {
        String interviewId, role, skills, postDate, lastDate, lastTime, jobDescription;

        Interview(String interviewId, String role, String skills, String postDate,
                  String lastDate, String lastTime, String jobDescription) {
            this.interviewId = safe(interviewId);
            this.role = safe(role);
            this.skills = safe(skills);
            this.postDate = safe(postDate);
            this.lastDate = safe(lastDate);
            this.lastTime = safe(lastTime);
            this.jobDescription = safe(jobDescription);
        }

        private static String safe(String v) { return v != null ? v : ""; }
    }

    private static class InterviewAdapter extends RecyclerView.Adapter<InterviewAdapter.ViewHolder> {

        private final List<Interview> list;
        private final Context context;

        InterviewAdapter(Context context, List<Interview> list) {
            this.context = context;
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new ViewHolder(LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.interviewlistdesign, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
            Interview i = list.get(pos);

            h.role.setText(i.role);
            h.skills.setText(i.skills);
            h.postDate.setText(i.postDate);
            h.lastDate.setText(i.lastDate);
            h.description.setText(i.jobDescription);

            h.applyBtn.setOnClickListener(v -> {
                Intent intent = new Intent(context, TakeUserDetails.class);
                intent.putExtra("INTERVIEW_ID", i.interviewId);
                intent.putExtra("JOB_ROLE", i.role);
                intent.putExtra("SKILLS", i.skills);
                intent.putExtra("LAST_DATE", i.lastDate);
                intent.putExtra("LAST_TIME", i.lastTime); // Forwarding only!
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return list.size(); }

        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView role, skills, postDate, lastDate, description;
            Button applyBtn;

            ViewHolder(@NonNull View v) {
                super(v);
                role = v.findViewById(R.id.Job_role);
                skills = v.findViewById(R.id.requrement_skills);
                postDate = v.findViewById(R.id.applied_date);
                lastDate = v.findViewById(R.id.last_date_of_apply);
                description = v.findViewById(R.id.job_description);
                applyBtn = v.findViewById(R.id.apply_job);
            }
        }
    }
}
