package com.example.xiaohongshu;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NoteDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_detail);

        String title = getIntent().getStringExtra("title");
        String author = getIntent().getStringExtra("author");
        int likeCount = getIntent().getIntExtra("like_count", 0);
        int imageColor = getIntent().getIntExtra("image_color", 0);

        ImageView ivImage = findViewById(R.id.ivDetailImage);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvLike = findViewById(R.id.tvDetailLike);
        ImageView ivLike = findViewById(R.id.ivDetailLike);

        tvTitle.setText(title);
        tvAuthor.setText("@" + author);
        tvLike.setText(String.valueOf(likeCount));
        ivImage.setBackgroundColor(imageColor);

        ivLike.setOnClickListener(v -> {
            int current = Integer.parseInt(tvLike.getText().toString());
            tvLike.setText(String.valueOf(current + 1));
            Toast.makeText(this, "已点赞", Toast.LENGTH_SHORT).show();
        });

        // 返回按钮
        findViewById(R.id.ivBack).setOnClickListener(v -> finish());
    }
}
