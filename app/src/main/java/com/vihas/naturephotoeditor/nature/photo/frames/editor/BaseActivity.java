package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;

public class BaseActivity extends AppCompatActivity {

    protected String getScreenName() {
        return this.getClass().getSimpleName();
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        String screenName = getScreenName();
        ((MyApplication) getApplication()).setCurrentScreen(screenName);
        AnalyticsHelper.trackScreen(screenName);
    }
    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}