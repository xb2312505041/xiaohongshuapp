package com.example.xiaohongshu;

public class NoteModel {
    private String title;
    private String author;
    private String imageUrl;
    private int likeCount;
    private int imageColor;
    private int avatarColor;

    public NoteModel(String title, String author, int likeCount, int imageColor, int avatarColor) {
        this.title = title;
        this.author = author;
        this.likeCount = likeCount;
        this.imageColor = imageColor;
        this.avatarColor = avatarColor;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public int getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(int likeCount) {
        this.likeCount = likeCount;
    }

    public int getImageColor() {
        return imageColor;
    }

    public void setImageColor(int imageColor) {
        this.imageColor = imageColor;
    }

    public int getAvatarColor() {
        return avatarColor;
    }

    public void setAvatarColor(int avatarColor) {
        this.avatarColor = avatarColor;
    }
}
