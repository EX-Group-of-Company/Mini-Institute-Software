package com.app.magneqsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class SkillSection extends AppCompatActivity {

    private RecyclerView skillRecyclerView;
    private SkillAdapter skillAdapter;
    private final ArrayList<String> skillName = new ArrayList<>();
    private final ArrayList<Integer> skillId = new ArrayList<>();

    private final OkHttpClient client = new OkHttpClient();
    private  String user_id;

    private static final String BASE_URL = "http://10.38.10.62:8085/api/skills";
//    private static final String BASE_URL = "http://magneqsoftdb.infinityfree.me/skillCatgInterview.php";


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.choose_skill_sec);
        skillRecyclerView = findViewById(R.id.skill_list_recycler_view);
        user_id = getIntent().getStringExtra("user_id");

        setupRecyclerView();
        loadSkills();
    }

    private void setupRecyclerView() {
        skillRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        skillAdapter = new SkillAdapter(skillName, skillId, (selectedSkillId) -> {
            Intent intent = new Intent(SkillSection.this, InterviewsSkillList.class);
            intent.putExtra("user_id", user_id);
            intent.putExtra("skillId", selectedSkillId);
            startActivity(intent);
        });
        skillRecyclerView.setAdapter(skillAdapter);
    }

    private void loadSkills() {
        Request request = new Request.Builder()
                .url(BASE_URL).build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                runOnUiThread(() -> Toast.makeText(SkillSection.this, "Network Error", Toast.LENGTH_SHORT).show());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.body() == null) return;
                String resp = response.body().string();
                runOnUiThread(() -> {
                    try {
                        skillName.clear();
                        skillId.clear();
                        JSONArray array = new JSONArray(resp);
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            skillName.add(obj.getString("skillName"));
                            skillId.add(obj.getInt("id"));
                        }
                        skillAdapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(SkillSection.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    // Adapter for RecyclerView
    static class SkillAdapter extends RecyclerView.Adapter<SkillAdapter.SkillViewHolder> {

        private final List<String> skillNames;
        private final List<Integer> skillIds;
        private final OnSkillClickListener listener;

        public interface OnSkillClickListener {
            void onSkillClick(int skillId);
        }

        SkillAdapter(List<String> skillNames, List<Integer> skillIds, OnSkillClickListener listener) {
            this.skillNames = skillNames;
            this.skillIds = skillIds;
            this.listener = listener;
        }

        @NonNull
        @Override
        public SkillViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.skill_list_item, parent, false);
            return new SkillViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull SkillViewHolder holder, int position) {
            String name = skillNames.get(position);
            holder.skillName.setText(name);
            holder.itemView.setOnClickListener(v -> {
                int id = skillIds.get(position);
                listener.onSkillClick(id);
            });
        }

        @Override
        public int getItemCount() {
            return skillNames.size();
        }

        static class SkillViewHolder extends RecyclerView.ViewHolder {
            TextView skillName;

            SkillViewHolder(@NonNull View itemView) {
                super(itemView);
                skillName = itemView.findViewById(R.id.skill_name);
            }
        }
    }
}