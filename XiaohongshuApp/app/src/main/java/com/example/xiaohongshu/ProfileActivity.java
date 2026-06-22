package com.example.xiaohongshu;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvName;
    private TextView tvStudentId;
    private TextView tvNoteCount;
    private TextView tvFansCount;
    private TextView tvFollowCount;
    private TextView tvLikeCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        SharedPreferences sp = getSharedPreferences("user_info", Context.MODE_PRIVATE);
        String name = sp.getString("name", "未知用户");
        String studentId = sp.getString("student_id", "");

        tvName = findViewById(R.id.tvName);
        tvStudentId = findViewById(R.id.tvStudentId);
        tvNoteCount = findViewById(R.id.tvNoteCount);
        tvFansCount = findViewById(R.id.tvFansCount);
        tvFollowCount = findViewById(R.id.tvFollowCount);
        tvLikeCount = findViewById(R.id.tvLikeCount);

        tvName.setText(name);
        tvStudentId.setText("学号: " + studentId);
        tvNoteCount.setText("12");
        tvFansCount.setText("128");
        tvFollowCount.setText("56");
        tvLikeCount.setText("1024");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // 退出登录
        findViewById(R.id.tvLogout).setOnClickListener(v -> {
            SharedPreferences.Editor editor = sp.edit();
            editor.putBoolean("is_logged_in", false);
            editor.apply();
            Toast.makeText(this, "已退出登录", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
