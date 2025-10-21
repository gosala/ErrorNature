package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.CachedNativeAd;

public class FullScreenAdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.layout_native_full_container);

        FrameLayout nativeAdFrame = findViewById(R.id.nativeAD);
        CachedNativeAd.showNativeAdFullIfFail(this, nativeAdFrame);
    }
}