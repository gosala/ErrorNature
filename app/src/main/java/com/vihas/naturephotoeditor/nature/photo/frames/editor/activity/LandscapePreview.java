package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;

import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LandscapePreview extends BaseActivity {

    ImageView imageSaved;
    String orient = "land";
    ImageView preview_back;

    private void hideSystemUI() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().getInsetsController().hide(WindowInsets.Type.systemBars());
            getWindow().getInsetsController().setSystemBarsBehavior(
                    WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            );
        } else {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_FULLSCREEN
            );
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landscape_preview);
//        hideSystemUI();
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);


        imageSaved = findViewById(R.id.imageSaved);
        preview_back = findViewById(R.id.preview_back);
        preview_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("preview_back", getScreenName());
                finish();
            }
        });
        orient = getIntent().getStringExtra("orient");
        if(orient.equals("land")){
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        }else{
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        }

        String img = getIntent().getStringExtra("imgS");
        File mediaStorageDir;
        if (img != null) {
            mediaStorageDir = new File(img);
        } else {
            mediaStorageDir = null;
        }

        if (mediaStorageDir != null) {
            ExecutorService executor = Executors.newSingleThreadExecutor();
            executor.execute(() -> {
                Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                runOnUiThread(() -> {
                    if (myBitmap != null) {
                        imageSaved.setImageBitmap(myBitmap);
                    }
                });
            });
        }

    }
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }
}