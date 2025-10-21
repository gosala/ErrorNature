package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.ImageView;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;

public class ImageCorrectionActivity extends BaseActivity {
    ImageView backButton;
    String fromActivity;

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
        setContentView(R.layout.activity_image_correction);
//        hideSystemUI();
        if (getIntent().hasExtra("fromActivity")){
            fromActivity=getIntent().getStringExtra("fromActivity");
        }
        backButton=findViewById(R.id.img_crctn_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
    }

    @Override
    public void onBackPressed() {
       // super.onBackPressed();
        if (fromActivity!=null){
            if (fromActivity.equals("Trythis")){
                Intent returnIntent = new Intent();
                setResult(Activity.RESULT_OK, returnIntent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
            else {
                Log.d("frommmm","cropper");
                super.onBackPressed();
            }
        }
        else {
            super.onBackPressed();
        }

    }
}