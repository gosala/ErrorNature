package com.vihas.naturephotoeditor.nature.photo.frames.editor.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.DeleteImageland;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.Deleteimage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.DelgalleryImage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.UpdatePosition;


public class Datastore {

    private static final Datastore ourRemote = new Datastore();
    private Deleteimage deleteimage;
    private DeleteImageland deleteImageland;
    private DelgalleryImage delgalleryImage;
    private UpdatePosition upPosition;

    public static Datastore getOurRemote(){
        return ourRemote;
    }

    public Deleteimage getDeleteimage() {
        return deleteimage;
    }

    public void setDeleteimage(Deleteimage deleteimage) {
        this.deleteimage = deleteimage;
    }

    public DeleteImageland getDeleteImageland() {
        return deleteImageland;
    }

    public void setDeleteImageland(DeleteImageland deleteImageland) {
        this.deleteImageland = deleteImageland;
    }

    public DelgalleryImage getDelgalleryImage() {
        return delgalleryImage;
    }

    public void setDelgalleryImage(DelgalleryImage delgalleryImage) {
        this.delgalleryImage = delgalleryImage;
    }

    public UpdatePosition getUpPosition() {
        return upPosition;
    }

    public void setUpPosition(UpdatePosition upPosition) {
        this.upPosition = upPosition;
    }
}
