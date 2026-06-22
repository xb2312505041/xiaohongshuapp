package com.example.xiaohongshu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FeedFragment extends Fragment {

    private static final String ARG_TAB_NAME = "tab_name";
    private String tabName;

    public static FeedFragment newInstance(String tabName) {
        FeedFragment fragment = new FeedFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TAB_NAME, tabName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            tabName = getArguments().getString(ARG_TAB_NAME);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feed, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 2));

        List<NoteModel> notes = generateMockData();
        NoteAdapter adapter = new NoteAdapter(notes);
        recyclerView.setAdapter(adapter);

        return view;
    }

    private List<NoteModel> generateMockData() {
        List<NoteModel> notes = new ArrayList<>();
        String[] titles = {
                "今日穿搭分享 | 夏日清凉搭配",
                "探店 | 城市角落的宝藏咖啡店",
                "学习笔记 | 如何高效学英语",
                "旅行攻略 | 三天两夜云南之旅",
                "美食制作 | 在家做日式拉面",
                "护肤心得 | 夏季防晒必备清单",
                "读书推荐 | 今年最值得读的5本书",
                "健身打卡 | 30天腹肌挑战记录",
                "家居改造 | 小户型收纳技巧",
                "摄影技巧 | 手机也能拍大片",
                "职场经验 | 应届生面试指南",
                "烘焙日记 | 草莓蛋糕制作全过程",
                "数码测评 | 最新平板电脑对比",
                "宠物日常 | 我家猫咪的一天",
                "手账分享 | 月度计划本排版",
                "穿搭灵感 | 通勤OL穿搭合集"
        };
        String[] authors = {
                "小红薯爱穿搭", "美食探店王", "学习小达人", "旅行小仙女",
                "厨房新手", "护肤小百科", "书虫日记", "健身教练Amy",
                "收纳达人", "摄影师小陈", "职场老司机", "烘焙爱好者",
                "数码极客", "猫奴日记", "手账少女", "时尚编辑"
        };
        Random random = new Random();

        for (int i = 0; i < titles.length; i++) {
            int imageColor = generatePastelColor(random);
            int avatarColor = generatePastelColor(random);
            int likeCount = random.nextInt(9999) + 100;
            notes.add(new NoteModel(titles[i], authors[i], likeCount, imageColor, avatarColor));
        }
        return notes;
    }

    private int generatePastelColor(Random random) {
        int r = 150 + random.nextInt(105);
        int g = 150 + random.nextInt(105);
        int b = 150 + random.nextInt(105);
        return android.graphics.Color.rgb(r, g, b);
    }
}
