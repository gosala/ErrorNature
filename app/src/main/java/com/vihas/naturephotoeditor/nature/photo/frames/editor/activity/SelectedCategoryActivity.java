package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.content.ContentValues.TAG;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper.getAdSize;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.FaceSwapFramesActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.PreSelectedImageActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.ProcessingActivity;

public class SelectedCategoryActivity extends BaseActivity {
    LinearLayout singleFramesCategory;
    LinearLayout doubleFramesCategory;
    private String selectedCategory;
    CardView singleFaceSwap;
    RelativeLayout singleFrames;
    RelativeLayout dualAiFrames;
    RelativeLayout doubleFrames;
    ImageView backTohome;
    Dialog noserverNullDialog;
    private boolean singleFramesClicked;
    private static final int REQUEST_CAMERA_PERMISSION = 1;
    private static final int REQUEST_STORAGE_PERMISSION = 2;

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
        setContentView(R.layout.activity_selected_category);
//        hideSystemUI();

        singleFramesCategory=(LinearLayout)findViewById(R.id.single_frames_category);
        doubleFramesCategory=(LinearLayout)findViewById(R.id.dual_frames_category);
        singleFaceSwap=(CardView)findViewById(R.id.single_faceswap);
        singleFrames=(RelativeLayout)findViewById(R.id.single_linear);
        dualAiFrames=(RelativeLayout)findViewById(R.id.dual_ai_frames);
        doubleFrames=(RelativeLayout)findViewById(R.id.double_frames);
        backTohome=(ImageView)findViewById(R.id.frame_back);

        backTohome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        if (getIntent().hasExtra("selectedCategory")){
            selectedCategory=getIntent().getStringExtra("selectedCategory");
            if (selectedCategory!=null){
                if (selectedCategory.equals("single")){
                    singleFramesCategory.setVisibility(View.VISIBLE);
                    doubleFramesCategory.setVisibility(View.GONE);
                }
                else {
                    singleFramesCategory.setVisibility(View.GONE);
                    doubleFramesCategory.setVisibility(View.VISIBLE);
                }
            }
        }

        singleFaceSwap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (CloudDatabase.getFirebase().isEnableFaceSwap()){
                    if (CommonMethods.getInstance()!=null){

                        if (CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson()!=null) {
                            if (!CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson().equals("")) {
                                String jsonString = CloudDatabase.getFirebase().getNewSinglefaceSwapCategoriesJson();
                                CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                            }
                        }

                    }

                    Intent i = new Intent(SelectedCategoryActivity.this, FaceSwapFramesActivity.class);
                    i.putExtra("FROM_FEATURE", "FACE_SWAP");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                }
                else {
                    noServerDialog();
                }


            }
        });
        singleFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                singleFramesClicked=true;



                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                    }
                    else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    }
                    else {

                        Intent i = new Intent(SelectedCategoryActivity.this, BlendFrames.class);
                        i.putExtra("FROM_FEATURE", "SINGLE");
                        i.putExtra("FRAME_ID", 1);
                        startActivity(i);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                }
                else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                }
                else {


                    Intent i = new Intent(SelectedCategoryActivity.this, BlendFrames.class);
                    i.putExtra("FROM_FEATURE", "SINGLE");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                }

            }
        });
        dualAiFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (CloudDatabase.getFirebase().isEnableCoupleFaceSwap()){
                    if (CommonMethods.getInstance()!=null){

                        if (CloudDatabase.getFirebase().getFaceSwapCoupleJson()!=null) {
                            if (!CloudDatabase.getFirebase().getFaceSwapCoupleJson().equals("")) {
                                String jsonString = CloudDatabase.getFirebase().getFaceSwapCoupleJson();
                                // Log.d("coupleeeeeeeeeeeeee",jsonString);
                                CommonMethods.getInstance().setCommonFaceSwapJson(jsonString);
                            }
                        }

                    }

                    Intent i = new Intent(SelectedCategoryActivity.this, FaceSwapFramesActivity.class);
                    i.putExtra("FROM_FEATURE", "FACE_SWAP");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                }
                else {

                    noServerDialog();

                }
            }
        });
        doubleFrames.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                singleFramesClicked=false;


                if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                    }
                    else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                    }
                    else {


//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));

                        startActivity(new Intent(SelectedCategoryActivity.this, BlendFrames.class)
                                .putExtra("FROM_FEATURE", "DOUBLE")
                                .putExtra("FRAME_ID", 3));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                }
                else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);
                }
                else {


//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));

                    startActivity(new Intent(SelectedCategoryActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();

                }



            }
        });
    }

    public void noServerDialog(){
        if (!isFinishing()) {
            // ((ProcessingActivity)mcontext).addLoadingText();
            noserverNullDialog = new Dialog(SelectedCategoryActivity.this);
            noserverNullDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            noserverNullDialog.setContentView(R.layout.dialog_no_server);
            noserverNullDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            noserverNullDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            noserverNullDialog.getWindow().setGravity(Gravity.CENTER);
            noserverNullDialog.setCancelable(false);
            if (noserverNullDialog!=null && !noserverNullDialog.isShowing()) {
                noserverNullDialog.show();
            }

            final TextView go_homee = noserverNullDialog.findViewById(R.id.cancel_warning_dialog);

            go_homee.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (noserverNullDialog.isShowing()) {
                        noserverNullDialog.dismiss();
                    }



                }
            });

        }


    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1000) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Log.d(TAG, "Permission granted");

            } else {
                Log.d(TAG, "Permission denied");
            }
        }
        if (requestCode == REQUEST_STORAGE_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openCamera();

                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(this,
                            new String[]{Manifest.permission.CAMERA},
                            REQUEST_CAMERA_PERMISSION);
                }
            } else {
                showStoragePermisionDialog();

            }
        }
        if (requestCode == REQUEST_CAMERA_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //openGallery();

                if (singleFramesClicked){

                    Intent i = new Intent(SelectedCategoryActivity.this, BlendFrames.class);
                    i.putExtra("FROM_FEATURE", "SINGLE");
                    i.putExtra("FRAME_ID", 1);
                    startActivity(i);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                }
                else {

//                startActivity(new Intent(Home.this, FramesListActivity.class)
//                        .putExtra("FROM_FEATURE", "DOUBLE")
//                        .putExtra("FRAME_ID", 4));

                    startActivity(new Intent(SelectedCategoryActivity.this, BlendFrames.class)
                            .putExtra("FROM_FEATURE", "DOUBLE")
                            .putExtra("FRAME_ID", 3));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                }








            } else {
                showPermisionDialog1();
            }
        }





    }

    private void showStoragePermisionDialog() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        dialog.dismiss();
//                        requestStoragePermission(0);
                        if (android.os.Build.VERSION.SDK_INT >= 32) {
                            if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                                ActivityCompat.requestPermissions(SelectedCategoryActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                            }
                        } else if (ContextCompat.checkSelfPermission(SelectedCategoryActivity.this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                                != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(SelectedCategoryActivity.this,
                                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                                            Manifest.permission.READ_EXTERNAL_STORAGE},
                                    REQUEST_STORAGE_PERMISSION);
                        }
                    }
                });
        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        android.app.AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }


    public void showPermisionDialog1() {
        android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(R.string.permission_request);
        dialog.setCancelable(false);
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        if (!checkCameraPermission()) {
                            requestCameraPermission();

                        }

                    }
                });
        dialog.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        android.app.AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }

    public boolean checkCameraPermission() {

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_DENIED) {
            return false;
        }

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // Permission is not granted
            return false;
        }
        return true;
    }

    public void requestCameraPermission() {
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, REQUEST_CAMERA_PERMISSION);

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