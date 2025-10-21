package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.graphics.Bitmap;

public class EraseImage {

    public Bitmap picKImage;
    private String imagePath = "";
    private Bitmap bBitmap;
    private String modelName;


    public static final EraseImage dataInstance = new EraseImage();

    public static EraseImage getDataInstance() {
        return dataInstance;
    }

    public Bitmap getPicKImage() {
        return picKImage;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public void setPicKImage(Bitmap picKImage) {
        this.picKImage = picKImage;
    }

    public Bitmap getbBitmap() {
        return bBitmap;
    }

    public void setbBitmap(Bitmap bBitmap) {
        this.bBitmap = bBitmap;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }
}
