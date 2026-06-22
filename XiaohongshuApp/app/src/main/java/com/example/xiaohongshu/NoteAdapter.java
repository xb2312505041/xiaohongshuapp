package com.example.xiaohongshu;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private List<NoteModel> noteList;
    private Context context;

    public NoteAdapter(List<NoteModel> noteList) {
        this.noteList = noteList;
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_note_card, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        NoteModel note = noteList.get(position);
        holder.tvTitle.setText(note.getTitle());
        holder.tvAuthor.setText(note.getAuthor());
        holder.tvLikeCount.setText(formatLikeCount(note.getLikeCount()));

        holder.ivImage.setBackgroundColor(note.getImageColor());
        holder.ivAvatar.setBackgroundColor(note.getAvatarColor());

        // 点击卡片跳转详情页
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, NoteDetailActivity.class);
            intent.putExtra("title", note.getTitle());
            intent.putExtra("author", note.getAuthor());
            intent.putExtra("like_count", note.getLikeCount());
            intent.putExtra("image_color", note.getImageColor());
            context.startActivity(intent);
        });
    }

    private String formatLikeCount(int count) {
        if (count >= 10000) {
            return count / 10000 + "w";
        }
        return String.valueOf(count);
    }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        ImageView ivAvatar;
        ImageView ivLike;
        TextView tvTitle;
        TextView tvAuthor;
        TextView tvLikeCount;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.ivImage);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            ivLike = itemView.findViewById(R.id.ivLike);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvAuthor = itemView.findViewById(R.id.tvAuthor);
            tvLikeCount = itemView.findViewById(R.id.tvLikeCount);
        }
    }
}
