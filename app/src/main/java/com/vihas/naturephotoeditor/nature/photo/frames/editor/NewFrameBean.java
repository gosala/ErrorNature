package com.vihas.naturephotoeditor.nature.photo.frames.editor;

public class NewFrameBean {
    String mainCate;
    String subCate;
    String thumbPath;
    String mainPath;
    String orient;

    public NewFrameBean(String mainCate, String subCate, String thumbPath, String mainPath, String orient) {
        this.mainCate = mainCate;
        this.subCate = subCate;
        this.thumbPath = thumbPath;
        this.mainPath = mainPath;
        this.orient = orient;
    }

    public String getMainCate() {
        return mainCate;
    }

    public void setMainCate(String mainCate) {
        this.mainCate = mainCate;
    }

    public String getSubCate() {
        return subCate;
    }

    public void setSubCate(String subCate) {
        this.subCate = subCate;
    }

    public String getThumbPath() {
        return thumbPath;
    }

    public void setThumbPath(String thumbPath) {
        this.thumbPath = thumbPath;
    }

    public String getMainPath() {
        return mainPath;
    }

    public void setMainPath(String mainPath) {
        this.mainPath = mainPath;
    }

    public String getOrient() {
        return orient;
    }

    public void setOrient(String orient) {
        this.orient = orient;
    }
}
