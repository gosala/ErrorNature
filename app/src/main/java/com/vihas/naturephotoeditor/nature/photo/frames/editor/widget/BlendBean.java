package com.vihas.naturephotoeditor.nature.photo.frames.editor.widget;

public class BlendBean {
    String catName;
    String catPath;
    String catCount;
    String catOrie;
    String fPath;

    public BlendBean(String catName, String catPath, String catCount, String catOrie, String fPath) {
        this.catName = catName;
        this.catPath = catPath;
        this.catCount = catCount;
        this.catOrie = catOrie;
        this.fPath = fPath;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getCatPath() {
        return catPath;
    }

    public void setCatPath(String catPath) {
        this.catPath = catPath;
    }

    public String getCatCount() {
        return catCount;
    }

    public void setCatCount(String catCount) {
        this.catCount = catCount;
    }

    public String getCatOrie() {
        return catOrie;
    }

    public void setCatOrie(String catOrie) {
        this.catOrie = catOrie;
    }

    public String getfPath() {
        return fPath;
    }

    public void setfPath(String fPath) {
        this.fPath = fPath;
    }
}
