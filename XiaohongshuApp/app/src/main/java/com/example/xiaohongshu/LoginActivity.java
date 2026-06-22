package com.example.xiaohongshu;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etStudentId;
    private TextInputEditText etName;
    private TextInputEditText etPassword;
    private MaterialButton btnLogin;
    private TextView tvRegister;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sharedPreferences = getSharedPreferences("user_info", Context.MODE_PRIVATE);

        // 检查是否已登录
        if (sharedPreferences.getBoolean("is_logged_in", false)) {
            goToMain();
            return;
        }

        etStudentId = findViewById(R.id.etStudentId);
        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        btnLogin.setOnClickListener(v -> attemptLogin());

        tvRegister.setOnClickListener(v -> {
            // 注册逻辑：保存用户信息
            String studentId = etStudentId.getText().toString().trim();
            String name = etName.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (TextUtils.isEmpty(studentId)) {
                Toast.makeText(this, "请输入学号", Toast.LENGTH_SHORT).show();
                return;
            }
            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "请输入姓名", Toast.LENGTH_SHORT).show();
                return;
            }
            if (TextUtils.isEmpty(password) || password.length() < 3) {
                Toast.makeText(this, "密码至少3位", Toast.LENGTH_SHORT).show();
                return;
            }

            // 保存注册信息
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("student_id", studentId);
            editor.putString("name", name);
            editor.putString("password", password);
            editor.apply();

            Toast.makeText(this, "注册成功，请登录", Toast.LENGTH_SHORT).show();
        });
    }

    private void attemptLogin() {
        String studentId = etStudentId.getText().toString().trim();
        String name = etName.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(studentId)) {
            Toast.makeText(this, "请输入学号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(name)) {
            Toast.makeText(this, "请输入姓名", Toast.LENGTH_SHORT).show();
            return;
        }
        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "请输入密码", Toast.LENGTH_SHORT).show();
            return;
        }

        // 验证：必须有注册信息才能登录
        String savedStudentId = sharedPreferences.getString("student_id", "");
        if (savedStudentId.isEmpty()) {
            Toast.makeText(this, "请先注册账号", Toast.LENGTH_SHORT).show();
            return;
        }

        String savedName = sharedPreferences.getString("name", "");
        String savedPassword = sharedPreferences.getString("password", "");

        if (!studentId.equals(savedStudentId) || !name.equals(savedName) || !password.equals(savedPassword)) {
            Toast.makeText(this, "学号、姓名或密码错误", Toast.LENGTH_SHORT).show();
            return;
        }

        // 保存登录状态
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("student_id", studentId);
        editor.putString("name", name);
        editor.putString("password", password);
        editor.putBoolean("is_logged_in", true);
        editor.apply();

        Toast.makeText(this, "登录成功，欢迎 " + name, Toast.LENGTH_SHORT).show();
        goToMain();
    }

    private void goToMain() {
        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}
