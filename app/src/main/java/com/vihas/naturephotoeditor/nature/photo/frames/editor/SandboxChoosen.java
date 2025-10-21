package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.graphics.Bitmap;

public class SandboxChoosen {

    public SandboxView picKImage;
    private SandboxView imagePath;


    public static final SandboxChoosen dataInstance = new SandboxChoosen();

    public static SandboxChoosen getDataInstance() {
        return dataInstance;
    }

    public SandboxView getPicKImage() {
        return picKImage;
    }

    public SandboxView getImagePath() {
        return imagePath;
    }

    public void setImagePath(SandboxView imagePath) {
        this.imagePath = imagePath;
    }

    public void setPicKImage(SandboxView picKImage) {
        this.picKImage = picKImage;
    }
}
