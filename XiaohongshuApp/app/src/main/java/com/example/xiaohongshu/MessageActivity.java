package com.example.xiaohongshu;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MessageActivity extends AppCompatActivity {

    private ListView listView;

    private String[] messages = {
            "系统通知：欢迎使用小红书",
            "点赞通知：小红薯爱穿搭 赞了你的笔记",
            "评论通知：美食探店王 评论了你的笔记",
            "关注通知：学习小达人 关注了你",
            "系统通知：你的笔记已被推荐",
            "私信：摄影小陈 发来一条消息",
            "点赞通知：烘焙爱好者 赞了你的笔记",
            "系统通知：恭喜获得100个粉丝"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message);

        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, messages);
        listView.setAdapter(adapter);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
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
