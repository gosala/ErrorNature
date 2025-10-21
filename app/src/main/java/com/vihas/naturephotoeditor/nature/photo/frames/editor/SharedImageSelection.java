package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.net.Uri;

public class SharedImageSelection {
    private static Uri selectedImageUri = null;
    private static boolean isDemoImage = false; // Track if demo clicked

    private static GalleryUpdateListener listener;

    public interface GalleryUpdateListener {
        void onSelectionChanged();
    }

    public static void setSelectedImageUri(Uri uri, boolean isDemo) {
        selectedImageUri = uri;
        isDemoImage = isDemo;
        if (listener != null) {
            listener.onSelectionChanged();
        }
    }

    public static Uri getSelectedImageUri() {
        return selectedImageUri;
    }

    public static boolean isDemoImageSelected() {
        return isDemoImage;
    }

    public static void clear() {
        selectedImageUri = null;
        isDemoImage = false;
        if (listener != null) listener.onSelectionChanged();
    }

    public static void setListener(GalleryUpdateListener updateListener) {
        listener = updateListener;
    }
}
