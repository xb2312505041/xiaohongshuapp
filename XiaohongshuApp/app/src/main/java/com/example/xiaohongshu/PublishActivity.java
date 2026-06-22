package com.example.xiaohongshu;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class PublishActivity extends AppCompatActivity {

    private ImageView ivAddImage;
    private EditText etTitle;
    private EditText etContent;
    private MaterialButton btnPublish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_publish);

        ivAddImage = findViewById(R.id.ivAddImage);
        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        btnPublish = findViewById(R.id.btnPublish);

        ivAddImage.setOnClickListener(v ->
                Toast.makeText(this, "选择图片（模拟）", Toast.LENGTH_SHORT).show());

        // 返回按钮
        findViewById(R.id.ivBack).setOnClickListener(v -> finish());

        btnPublish.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String content = etContent.getText().toString().trim();

            if (TextUtils.isEmpty(title)) {
                Toast.makeText(this, "请输入标题", Toast.LENGTH_SHORT).show();
                return;
            }
            if (TextUtils.isEmpty(content)) {
                Toast.makeText(this, "请输入内容", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "发布成功！", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
