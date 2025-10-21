package com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces;

public interface InterstitialListener {
    void onAdShown(String placement);
    void onAdNotShown(String placement, String reason);
}