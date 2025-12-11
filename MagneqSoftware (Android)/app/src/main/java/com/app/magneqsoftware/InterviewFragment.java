package com.app.magneqsoftware;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class InterviewFragment extends Fragment {

    private final String BASE_URL = "http://10.38.10.62:8085/api/check-slip";
    private final OkHttpClient client = new OkHttpClient();

    private TextView textviewStatus;
    private EditText slipNobox;
    private Spinner typeSelect;
    private Button trackYourApplication;

    private volatile String user_id;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflate layout
        View view = inflater.inflate(R.layout.fragment_interview, container, false);

        // Get User ID From Activity
        if (getActivity() != null) {
            user_id = getActivity().getIntent().getStringExtra("user_id");
        }

        // Init Views
        slipNobox = view.findViewById(R.id.slipNoText_box);
        typeSelect = view.findViewById(R.id.TypeSelect);
        textviewStatus = view.findViewById(R.id.textviewStatus);
        trackYourApplication = view.findViewById(R.id.trackYourApplication);

        Button slipSubmitbtn = view.findViewById(R.id.slip_submit_btn);

        slipSubmitbtn.setOnClickListener(v -> {
            String slip = slipNobox.getText().toString().trim();
            String type = typeSelect.getSelectedItem().toString();

            if (slip.isEmpty()) {
                Toast.makeText(getActivity(), "Enter slip number", Toast.LENGTH_SHORT).show();
                return;
            }

            checkSlip(slip, user_id, type);
        });

        trackYourApplication.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), TrackApplication.class);
            intent.putExtra("user_id", user_id);
            startActivity(intent);
        });

        return view;
    }

    private void checkSlip(String slipNo, String id, String type) {

        if(slipNo == null || slipNo.isBlank()){
            Toast.makeText(getContext(),"Slip number cannot be empty!",Toast.LENGTH_SHORT).show();
            return;
        }
        if(id == null || id.isBlank()){
            Toast.makeText(getContext(),"Invalid UserID!",Toast.LENGTH_SHORT).show();
            return;
        }

        RequestBody formBody = new FormBody.Builder()
                .add("user_id", id)
                .add("slipno", slipNo)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL)
                .post(formBody)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {

                requireActivity().runOnUiThread(() -> {
                    textviewStatus.setText("Error: " + e.getMessage());
                });
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {

                String resp = response.body().string();

                requireActivity().runOnUiThread(() -> {

                    if (response.isSuccessful() && resp.contains("SlipNo Matched")) {

                        textviewStatus.setText("Slip Number Matched");

                        if (type.equals("Fresher")) {

                            Intent intent = new Intent(getActivity(), FrasherForm.class);
                            intent.putExtra("user_id", id);
                            startActivity(intent);

                        } else {

                            Intent intent = new Intent(getActivity(), ExperienceForm.class);
                            intent.putExtra("user_id", id);
                            startActivity(intent);
                        }

                        Toast.makeText(getActivity(), "Submitted", Toast.LENGTH_SHORT).show();

                    } else {

                        Toast.makeText(getActivity(), "Slip Number Not Matched", Toast.LENGTH_SHORT).show();
                        textviewStatus.setText("Slip Number Not Matched");

                    }

                    slipNobox.setText("");
                });
            }
        });
    }
}
