package com.vihas.naturephotoeditor.nature.photo.frames.editor.widget;

public class SliderItem {

    private int imageResourceId;
    private String title;
    private String subtitle;

    public SliderItem(int imageResourceId, String title, String subtitle) {
        this.imageResourceId = imageResourceId;
        this.title = title;
        this.subtitle = subtitle;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }
}
