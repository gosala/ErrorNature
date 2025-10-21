package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EraseImage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ItemAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.EditTextportandland;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.multitouchts.MultiTouchListener2;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.FileUtilsAll;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.RealPathUtil;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.views.PhotoLayout;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class DoubleFrameActivity extends BaseActivity {
    public static int RESULT_LOAD_IMAGE = 1;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int CAMERA_REQUEST = 1888;
    LinearLayout bgLayout;
    RecyclerView edit_recycle;
    TextView framesText;
    TextView saveImage;
    static ArrayList<Object> doubleFramesShortList = new ArrayList<>();
    static ArrayList<Object> doubleFramesShortListThumb = new ArrayList<>();
    String fromMain, posName;
    public static DoubleFrameActivity dfa;
    int pos;
    public Bitmap universalBitmap;
    protected float mOutputScale = 1.0f;
    public int bgLayoutwidth = 1;
    public int getBgLayoutHeight = 1;
    int photoPosition = 1;
    private Dialog dialog_new;
    private PhotoData photoData;
    PhotoLayout mPhotoLayout;
    List<Double> xCoOrdinates;
    List<Double> yCoOrdinates;
    List<Double> dxCoOrdinates;
    List<Double> dyCoOrdinates;

    double xValue;
    double yValue;
    double dxValue;
    double dyValue;

    List<String> imageBackground;
    FrameLayout frameLayout;

    public static ArrayList<Object> stickersShortList = new ArrayList<>();
    public static ArrayList<Object> bordersShortList = new ArrayList<>();
    public static ArrayList<Object> bordersShortList1 = new ArrayList<>();

    TextView stickers, borders, text;

    private int currentColor = Color.parseColor("#00ff00");
    int shadowValue = 0;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    String app_lang;
    public TextView textViewStikcers;
    public FrameLayout border_linear;
    public static LandacepEditframesActivity lea;
    EditTextportandland listener;
    public RelativeLayout delete_text_lay;

    androidx.appcompat.app.AlertDialog dialog_save;
    public File imageFile;
    String savedImage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_double_frame);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setSecondFilepath(null);
        }
        photoData = new PhotoData(this);
        dfa = this;
        AnalyticsLogger.logEvent(DoubleFrameActivity.this, "DoubleFrameActivity", null);

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().loadInterstitialAd(DoubleFrameActivity.this, getResources().getString(R.string.result_inter_high), getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                }
            }
        }

        app_lang = "";
        stickersShortList.clear();
        bordersShortList.clear();
        bordersShortList1.clear();
        bordersShortList1.add("border_empty");
        bordersShortList.add("border_empty");
        stickers = findViewById(R.id.stickers);
        stickers.setSelected(true);
        borders = findViewById(R.id.border);
        borders.setSelected(true);
        text = findViewById(R.id.text_style);
        text.setSelected(true);
        border_linear = findViewById(R.id.border_linear);
        delete_text_lay = findViewById(R.id.delete_text_lay);

        xCoOrdinates = Arrays.asList(-169.46, 5.27, 17.33, 47.09, 0.75, -42.95, 15.824, -19.82, 7.065, 16.07, 65.55, -7.14, -9.79, 15.07

                , 0.75, 17.33, 19.59, 6.02, 21.85, 6.78, 4.52, 24.86, 12.81, 5.27, 30.39, 14.31, 5.27, 6.02

                , -0.753, -20.34, -28.63, -30.329, 36.54, -45.96, -69.32, -58.77, -57.26, -59.90, -9.01, -34.28, 12.05, -93.43

                , -03.37, 38.42, -47.47, 16.31, 17.601, 6.02, -52.74, 33.53, 7.04, 8.28, 23.35, 3.39, -22.22, -25.62

                , 3.39, 24.86, 2.26, -24.11, 39.18, -27.88, -9.82, 6.78, -44.08, 15.56, 7.158, 21.57, -11.87, 44.33

                , -5.27, -2.09, 35.03, 18.08, 30.83, 60.04, 2.2605, -4.521, 4.52, 4.84, 7.51, -1.86, 0.3767, 10.76

                , 28.62, 6.02, -23.34, -372.780, -254.20, 0.37, 24.40, -54.55, -28.45, -123.93, -56.12, -3.530, -23.35, -38.79

                , 0.753, 24.86, 8.28, -22.60, -1.88, -60.67, -49.37, -60.55, -51.99, -45.21, -36.53, -36.92, -41.21, -44.85

                , 11.22, -7.15, 9.05, -111.52, 12.05, -25.24, -18.83, 444.58, -59.59, -24.86, -49.56, -25.62, -55.55, -32.40

                , -17.55, 39.84, -2.63, -1.50, -2.63, 42.95, -2.26, 56.15, 29.01, 1.13, 12.81, 8.28, 3.76, 398.61

                , 12.81, 6.78, -17.33, -98.58, -15.82, 16.20, 92.68, 1.50, -77.99, 94.19, -61.41, -103.61, 37.67, 130.42);

        yCoOrdinates = Arrays.asList(-32.48, 39.15, 59.48, 142.80, 111.43, -108.001, -79.060, -52.707, -33.52, -64.75, -24.84, -31.624, -37.64, -54.96

                , 6.40, 102.49, 39.89, -6.02, 15.05, -19.57, 22.588, -34.63, 144.56, 51.20, 41.41, 36.14, 128.003, -9.7

                , 111.81, -26.35, -112.567, -82.07, -91.86, -103.006, -87.343, -96.37, -131.01, -91.80, -94.12, -124.21, -88.639, -94.12

                , 3.76, 103.90, 43.67, 98.63, 133.27, 110.68, 48.55, 187.73, 130.26, 53.52, 92.61, 198.02, 167.15, 161.88

                , 15.05, 39.90, 41.41, 91.10, 84.33, -68.51, -82.82, 140.80, 147.95, 61.39, 23.34, -9.20, -12.04, -26.35

                , 158.12, -27.10, 44.04, 50.44, -9.03, 54.96, -20.32, 14.30, 2.25, -18.82, 8.67, -58.73, 18.82, 1.50

                , 88.09, 79.36, -47.43, -22.29, -20.001, 8.65, 12.80, 47.8, 79.81, -19.996, -75.29, 3.530, 73.19, 36.8

                , 6.02, 34.63, 36.14, 145.32, 171.67, -49.88, -4.35, -49.58, 16.95, 176.19, 137.03, 123.48, 166.40, -68.51

                , 37.62, -54.60, 123.84, -19.57, 159.23, -17.69, 43.89, -69.27, -34.63, -9.78, -90.73, 85.08, -66.260, -58.31

                , -54.32, 54.96, 47.81, 61.79, 103.155, 15.25, 173.18, 134.77, 11.71, -14.30, 10.54, -72.28, 15.05, 190.49

                , -27.48, -36.89, 24.84, -58.73, 168.66, 130.26, 158.12, 129.87, 74.91, 166.02, 67.76, -76.31, 169.41, 119.0);

        dxCoOrdinates = Arrays.asList(358.69, 401.25, 396.71, 485.79, 470.95, 477.51, 458.90, 421.97, 411.915, 411.42, 398.62, 453.62, 431.77, 427.68

                , 408.03, 431.7, 451.98, 403.14, 453.62, 437.05, 412.23, 421.97, 432.52, 400.50, 415.58, 410.299, 421.22, 438.93

                , 443.07, 502.59, 478.87, 478.494, 442.13, 479.24, 501.10, 523.70, 528.58, 453.62, 484.52, 376.76, 530.48, 443.078

                , 408.41, 416.70, 435.54, 379.78, 405.40, 419.71, 458.90, 424.99, 457.44, 420.86, 391.08, 419.87, 454.87, 473.97

                , 451.36, 390.47, 422.90, 438.05, 425.74, 461.16, 347.37, 442.187, 475.78, 413.66, 428.09, 434.78, 388.31, 437.42

                , 417.95, 404.64, 426.48, 404.64, 382.43, 427.63, 439.31, 446.46, 431.77, 367.34, 419.71, 407.08, 429.89, 407.28

                , 382.75, 408.03, 433.27, 373.49, 431.42, 384.60, 345.60, 448.35, 444.20, 339.25, 464.53, 388.35, 419.71, 445.81

                , 424.99, 393.70, 420.09, 494.31, 422.38, 490.174, 493.290, 492.80, 464.93, 444.208, 441.57, 491.53, 477.36, 502.60

                , 444.58, 460.95, 431.94, 421.27, 483.67, 477.37, 494.15, -59.52, 443.45, 497.70, 501.85, 489.79, 530.48, 555.71

                , 486.04, 382.90, 475.78, 426.50, 434.44, 432.89, 403.65, 399.37, 397.11, 411.42, 422.34, 403.51, 403.14, -0.75

                , 408.43, 462.67, 397.11, 453.62, 513.15, 464.93, 553.45, 436.91, 446.84, 434.98, 428.70, 391.08, 480.76, 447.23);

        dyCoOrdinates = Arrays.asList(7.766, 33.02, 47.43, 0.75, -49.69, -6.89, -26.35, -59.48, -28.61, -51.45, 24.84, -16.56, -37.64, -24.84

                , 54.57, 93.61, 34.25, 84.33, 71.89, 6.78, 33.88, -21.08, 71.53, 109.93, 99.01, 22.58, 153.60, 42.165

                , -64.75, -45.17, -72.28, -66.260, -109.17, -64.001, -66.26, -79.06, -65.507, -69.93, -68.519, -85.83, -85.83, -59.48

                , 15.81, 76.80, 7.52, 103.90, 140.0, 104.66, 48.94, 149.05, 134.02, 57.22, 90.17, 162.63, 68.12, 176.0

                , 33.13, 19.57, 35.38, -72.61, -45.930, 122.73, -37.27, -44.83, -96.37, 86.59, -37.64, -13.55, 27.85, -37.64

                , -47.81, -19.57, 30.11, 42.91, 139.29, 56.84, 149.08, -89.602, -18.82, -48.18, 3.01, -78.30, 114.44, -23.34

                , 85.83, 76.04, 9.04, 95.425, -31.774, -8.28, -44.42, 62.49, 88.09, -62.799, -61.74, -4.942, 70.14, 37.1

                , 21.87, 31.24, 30.11, 200.28, -67.01, 125.36, 104.66, 109.93, -62.49, -65.50, 150.83, 5.04, 148.61, 91.86

                , 48.75, -33.25, -8.28, 127.95, -48.94, -64.001, 66.25, 119.72, 62.49, -83.57, -37.64, 153.21, -66.260, -70.02

                , -22.98, 57.22, 27.78, -5.28, 36.51, 46.48, -18.46, 45.17, -18.44, -30.87, 34.27, -91.10, 7.31, 183.72

                , -30.11, -39.90, 34.63, -58.33, 137.03, -99.78, 203.47, -81.31, -36.14, -49.71, 73.79, 161.88, -79.81, -69.27);

        imageBackground = Arrays.asList("mountainf_14", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "hoarding_double_11", "hoarding_double_10", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "hoarding_double_5", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
        );


        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
        }
        // Check and request storage permissions
        if (android.os.Build.VERSION.SDK_INT >= 32) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, PERMISSION__STORAGE_REQUEST_CODE);
            }
        } else if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE,
                            Manifest.permission.READ_EXTERNAL_STORAGE},
                    PERMISSION__STORAGE_REQUEST_CODE);
        }

        SharedPreferences pref = getApplicationContext().getSharedPreferences("N_Photo_Frames", MODE_PRIVATE);
        boolean isDoublePopShown = pref.getBoolean("isDoublePopnew", false);
        if (!isDoublePopShown) {
            changeImgWithDouble();
        }

        dialog_new = new Dialog(DoubleFrameActivity.this);
        bgLayout = (LinearLayout) findViewById(R.id.bglay);
        edit_recycle = (RecyclerView) findViewById(R.id.edit_recycle);
        framesText = (TextView) findViewById(R.id.frames);
        framesText.setSelected(true);
        saveImage = (TextView) findViewById(R.id.save);
        saveImage.setSelected(true);
        frameLayout = (FrameLayout) findViewById(R.id.FrameLayout1);
        doubleFramesShortList.clear();
        doubleFramesShortListThumb.clear();
        // fromMain = getIntent().getStringExtra("fromFea");
        pos = 1;
        if (getIntent().hasExtra("POSITION")) {
            pos = getIntent().getIntExtra("POSITION", 1);
            posName = getIntent().getStringExtra("NAME");
            fromMain = getIntent().getStringExtra("fromFea");
            xValue = getIntent().getDoubleExtra("xValue", 0.0);
            yValue = getIntent().getDoubleExtra("yValue", 0.0);
            dxValue = getIntent().getDoubleExtra("dxValue", 0.0);
            dyValue = getIntent().getDoubleExtra("dyValue", 0.0);
        }

        if (BlendList != null && BlendList.size() > 0) {
            if (fromMain != null) {

                for (int j = 0; j < BlendList.size(); j++) {
                    BlendBean blendL = (BlendBean) BlendList.get(j);

                    if (CloudDatabase.getFirebase().getMainFramePath() != null) {
                        if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
                            int c = Integer.parseInt(blendL.getCatCount());

                            String isPort = blendL.getCatOrie();
                            if (!isPort.equals("portrait")) {
                                for (int i = c; i >= 1; i--) {
                                    String mPath = CloudDatabase.getFirebase().getMainFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
                                    String sPath = CloudDatabase.getFirebase().getThumbFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";
                                    doubleFramesShortListThumb.add(sPath);
                                    doubleFramesShortList.add(mPath);

                                  /*  String[] paths = posName.split("/");
                                    if(paths.length>0){
                                        String catName = paths[paths.length - 1].split("_")[0];
                                        if(mPath.contains(catName)){
                                            if(!isValuCheck){
                                                scrollTOPos = doubleFramesShortList.size()-1;
                                                isValuCheck = true;
                                            }
                                        }
                                    }*/

                                }


                            }


                        }
                    }

                }

            }

        }
        framesText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("Double Frames", "onClick: "+"Framess");
                AnalyticsHelper.trackClick("framesText", getScreenName());
                openFrames();
            }
        });
        frameLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reoveStickerBorders();
            }
        });

        if (posName != null) {
            if (posName.contains("https")) {
                String[] paths = posName.split("/");
                File mediaStorageDir = null;
                mediaStorageDir = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                        + "/Files/" + fromMain + "/" + paths[paths.length - 1]));
                Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                universalBitmap = myBitmap;
            }

        }
        this.bgLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                bgLayoutwidth = bgLayout.getWidth();
                getBgLayoutHeight = bgLayout.getHeight();


                mOutputScale = calculateOutputScaleFactor(bgLayoutwidth, getBgLayoutHeight);
               /* Log.d("widthssss", String.valueOf(baseTemplateDetailActivity.linearLayout.getWidth()));
                Log.d("heightss", String.valueOf(baseTemplateDetailActivity.linearLayout.getHeight()));*/
                if (universalBitmap != null) {
                    setBitmap();
                } else {
                    finish();
                }


                if (Build.VERSION.SDK_INT >= 16) {
                    DoubleFrameActivity.this.bgLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    DoubleFrameActivity.this.bgLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        });
       /* saveImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("next", getScreenName());
                Bitmap bitmap=createOutputImage();
                CommonMethods.getInstance().setCommonBitmapNature(bitmap);
                Intent intent=new Intent(DoubleFrameActivity.this,LandacepEditframesActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });*/

        new Thread(() -> {
            createFonts();
        }).start();

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(DoubleFrameActivity.this, "album", getResources().getString(R.string.common_n));
            }
        }

        for (int j = 1; j < 36; j++) {
            /*if (j <= 15) {
                filtersShortList.add("filter_rj_" + j);
            }*/
            stickersShortList.add("n_" + j);
            if (j <= 20) {
                bordersShortList.add("border_icon_" + j);
                bordersShortList1.add("border_" + j);
            }
        }
        stickers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // reoveStickerBorders();
                Log.d("Double Frames", "onClick: "+"Stickersss");
                AnalyticsHelper.trackClick("stickers", getScreenName());
                openStickers();
            }
        });
       /* backgroundImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reoveStickerBorders();
            }
        });*/

        borders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("borders", getScreenName());

                // reoveStickerBorders();
                openBorders();
                Log.d("Double Frames", "onClick: "+"Bordersss");
                //  blend_layout.setVisibility(View.GONE);

            }
        });
        text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("text", getScreenName());

                reoveStickerBorders();


                // frameLay.setDrawingCacheEnabled(true);

               /* if (selcBitmap == null) {
                    Toast.makeText(EditScreen.this, "Add Image", LENGTH_SHORT).show();
                }
                else {
                    AsyncTask.execute(new Runnable() {
                        @Override
                        public void run() {
                            startActivityForResult(new Intent(EditScreen.this, LandscapeTextActivity.class),111);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                    });
                }*/
                AsyncTask.execute(new Runnable() {
                    @Override
                    public void run() {
                        startActivityForResult(new Intent(DoubleFrameActivity.this, LandscapeTextActivity.class), 111);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                });
            }
        });

        saveImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("save", getScreenName());

                reoveStickerBorders();

                withoutMark();
            }
        });
    }

    public void showEditDialog(Context context, String initialText,
                               int txtColor, final EditTextportandland listener) {
        this.listener = listener;
        Intent intent = new Intent(DoubleFrameActivity.this, LandscapeTextActivity.class);
        intent.putExtra("textedit", initialText);
        startActivityForResult(intent, 112);

    }

    public void withoutMark() {
        frameLayout.setDrawingCacheEnabled(true);

        // Show saving dialog on UI thread
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(DoubleFrameActivity.this);
        builder.setCancelable(false);
        final View customLayout = getLayoutInflater().inflate(R.layout.saving_card_port, null);
        builder.setView(customLayout);
        dialog_save = builder.create();
        dialog_save.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog_save.show();

        HandlerThread backgroundThread = new HandlerThread("SaveImageThread");
        backgroundThread.start();
        Handler backgroundHandler = new Handler(backgroundThread.getLooper());

        backgroundHandler.post(() -> {
            // Move Bitmap creation OFF the UI thread
            Bitmap b = Bitmap.createBitmap(frameLayout.getDrawingCache());
            frameLayout.setDrawingCacheEnabled(false);
            boolean saved = saveImageToSDCard(b);

            runOnUiThread(() -> {
                if (dialog_save != null && dialog_save.isShowing() && !isFinishing()) {
                    dialog_save.dismiss();
                }

                if (saved) {
                    startActivity(new Intent(DoubleFrameActivity.this, ShareFrame.class)
                            .putExtra("SAVED_IMG", savedImage));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                    Toast.makeText(DoubleFrameActivity.this, getString(R.string.saved_succesfully_album), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DoubleFrameActivity.this, "Save failed", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    public boolean saveImageToSDCard(Bitmap b) {

        if (b != null) {
            try {
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        : Environment.getExternalStorageDirectory().toString();
                File sdCardFile = new File(imgPath);
//                File sdCardFile = Environment.getExternalStorageDirectory();
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name));
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        this.imageFile = new File(viewerFile, getString(R.string.app_name) + String.format("%d.png", System.currentTimeMillis()));
//                        this.imageFile = new File(viewerFile, getString(R.string.app_name) + i + ".png");
                        if (!this.imageFile.exists()) {
                            this.imageFile.createNewFile();

                            savedImage = this.imageFile.getAbsolutePath();
                            if (Build.VERSION.SDK_INT < 29) {
                                ContentValues values = new ContentValues();
                                values.put("_data", this.imageFile.getAbsolutePath());
                                values.put("mime_type", "image/jpeg");
                                getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
                            }

                            String outputPath = this.imageFile.getAbsolutePath();
                            String mimeType = "image/*";

//                            MediaScannerConnection.scanFile(EditScreen.this, new String[]{outputPath}, new String[]{mimeType}, null);

                            break;
                        }
                        i++;
                    }
                    saveImageToGallery(this, this.imageFile);
                    FileOutputStream fileStream = new FileOutputStream(this.imageFile);
                    b.compress(Bitmap.CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();

                } else {
                    Log.e("", "IOUtility - Cannot write to SD Card");
                }
//                askRating();


                return true;
            } catch (Exception e) {
                Log.e("", "IOUtility - Error - " + e);
                e.printStackTrace();
                MediaStore.Images.Media.insertImage(getContentResolver(), b, "LoveLockets", "edited by LoveLockets");
            }
        }


        return false;
    }

    public static void saveImageToGallery(Context context, File imageFile) {
        // After saving the image, trigger a media scan to make it visible in the gallery.
        scanMediaFile(context, imageFile);
    }
    private static void scanMediaFile(Context context, File imageFile) {
        MediaScannerConnection.scanFile(
                context,
                new String[]{imageFile.getAbsolutePath()},
                null,
                new MediaScannerConnection.OnScanCompletedListener() {
                    public void onScanCompleted(String path, Uri uri) {
                        // This method will be called when the scan is completed.
                        // You can perform any additional actions here if needed.
                    }
                }
        );
    }


    private void openStickers() {
       runOnUiThread(()->{
           prepareList(stickersShortList, stickersShortList, 1011);
       });


    }

    private void openBorders() {
        runOnUiThread(()->{
            prepareList(bordersShortList, bordersShortList, 2011);
        });


    }


    private void createFonts() {
        if (app_lang.equals("hi")) {
           /* Typeface.createFromAsset(getAssets(), "fonts/font1.ttf");
            type_1 = Typeface.createFromAsset(getAssets(), "fonts/font1.ttf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/font2.ttf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/himali.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/ruchi.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/samarkan.ttf");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/vimale.ttf");*/

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        } else if (app_lang.equals("te")) {

            //   type_1 = Typeface.createFromAsset(getAssets(), "fonts/suravaram.ttf");
            //  type_2 = Typeface.createFromAsset(getAssets(), "fonts/gidugu.ttf");
//            type_3 = Typeface.createFromAsset(getAssets(), "fonts/gurajada.ttf");
//            type_4 = Typeface.createFromAsset(getAssets(), "fonts/lakkireddy.ttf");
//            type_5 = Typeface.createFromAsset(getAssets(), "fonts/mallanna.ttf");
//            type_6 = Typeface.createFromAsset(getAssets(), "fonts/ntr.ttf");
//            type_7 = Typeface.createFromAsset(getAssets(), "fonts/ramabhadra.ttf");
//            type_8 = Typeface.createFromAsset(getAssets(), "fonts/raviprakash.ttf");
//            type_9 =
//            type_10 = Typeface.createFromAsset(getAssets(), "fonts/suravaram.ttf");
//            type_11 = Typeface.createFromAsset(getAssets(), "fonts/tenaliramakrishna.ttf");
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/timmana.ttf");

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        } else {

            selectedType = Typeface.createFromAsset(getAssets(), "fonts/new_five.ttf");

            type_1 = Typeface.createFromAsset(getAssets(), "fonts/BrushScriptStd.otf");
            type_2 = Typeface.createFromAsset(getAssets(), "fonts/FancyPantsNF.otf");
            type_3 = Typeface.createFromAsset(getAssets(), "fonts/Fiddums Family.ttf");
            type_4 = Typeface.createFromAsset(getAssets(), "fonts/Fortunaschwein_complete.ttf");
            type_5 = Typeface.createFromAsset(getAssets(), "fonts/FUNDR__.TTF");
            type_6 = Typeface.createFromAsset(getAssets(), "fonts/HoboStd.otf");
            type_7 = Typeface.createFromAsset(getAssets(), "fonts/hotpizza.ttf");

            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        }


    }

    private void changeImgWithDouble() {
        if (!isFinishing()) {
            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.activity_doubletap);
            TextView t1 = dialog.findViewById(R.id.text_dialog);
            TextView t2 = dialog.findViewById(R.id.head121);
            t2.setText(R.string.change_image);
            t1.setText(R.string.change_img_msg);


            Button dialogButton = (Button) dialog.findViewById(R.id.btn_dialog);
            dialogButton.setText(R.string.ok);
            dialogButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!isFinishing()) {
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                    }

                }
            });
            if (!isFinishing()) {
                if (dialog != null) {
                    dialog.show();
                }

            }


        /*android.app.AlertDialog.Builder dialog = new android.app.AlertDialog.Builder(new ContextThemeWrapper(this, R.style.AlertDialogCustom));
        dialog.setMessage("If you want to change your image, double click on your image!");
        dialog.setTitle("Change Image!");
        dialog.setNegativeButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        android.app.AlertDialog alertDialog = dialog.create();
        alertDialog.show();*/
            SharedPreferences pref = getApplicationContext().getSharedPreferences("N_Photo_Frames", MODE_PRIVATE);
            SharedPreferences.Editor editor = pref.edit();
            editor.putBoolean("isDoublePopnew", true);
            editor.apply();
        }

    }

    public Bitmap createOutputImage() {
        Bitmap createImage = this.mPhotoLayout.createImage();
        Bitmap createBitmap = Bitmap.createBitmap(createImage.getWidth(), createImage.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(createImage, 0.0f, 0.0f, paint);
        createImage.recycle();
       /* Bitmap image = this.mPhotoView.getImage(this.mOutputScale);
        canvas.drawBitmap(image, 0.0f, 0.0f, paint);
        image.recycle();*/
        // System.gc();
        return createBitmap;
    }

    public float calculateOutputScaleFactor(int i2, int i) {
        float min = ((float) Math.min(i, i2)) / 640.0f;
        float f = 1.0f;
        if (min < 1.0f && min > 0.0f) {
            f = 1.0f / min;
        }
        //  ALog.d("ImageUtils", "calculateOutputScaleFactor, viewWidth=" + i + ", viewHeight=" + i2 + ", ratio=" + f);
        return f;
    }

    private void openFrames() {
//            prepareList(doubleFramesShortListThumb, doubleFramesShortList, 1102);
        runOnUiThread(()->{
            prepareList(doubleFramesShortListThumb, doubleFramesShortList, 1102);
        });

    }

    private void prepareList(ArrayList listThumb, ArrayList list, int code) {


        edit_recycle.setHasFixedSize(true);

        LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        ItemAdapter framesAdapter = new ItemAdapter(DoubleFrameActivity.this, listThumb, list, code);

//            edit_recycle.setLayoutManager(linearVertical);
        edit_recycle.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        edit_recycle.setItemAnimator(new DefaultItemAnimator());
        edit_recycle.setAdapter(framesAdapter);
        edit_recycle.setVisibility(View.VISIBLE);
        /*if(scrollTOPos>0){
            edit_recycle.scrollToPosition(scrollTOPos);
        }
*/
    }

    public void setBitmap() {
        if (universalBitmap != null) {
            Bitmap decodePNGImage = universalBitmap;
            int[] calculateThumbnailSize = calculateThumbnailSize(decodePNGImage.getWidth(), decodePNGImage.getHeight());
            PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage, xValue, yValue, dxValue, dyValue, true);
            int width = calculateThumbnailSize[0];
            int height = calculateThumbnailSize[1];

// Update FrameLayout1 size
            ViewGroup.LayoutParams frameParams = frameLayout.getLayoutParams();
            frameParams.width = width;
            frameParams.height = height;
            frameLayout.setLayoutParams(frameParams);
       /* int[] calculateThumbnailSize = calculateThumbnailSize(getPhotoViewWidth(), getPhotoViewHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,getPhotoViewWidth(), getPhotoViewHeight());*/


            // this.photoLayout2.setQuickActionClickListener(this);
       /* Log.d("widthssss", String.valueOf(decodePNGImage.getWidth()));
        Log.d("heightss", String.valueOf(decodePNGImage.getHeight()));

        Log.d("widthssss", String.valueOf(calculateThumbnailSize[0]));
        Log.d("heightss", String.valueOf(calculateThumbnailSize[1]));
        Log.d("checkkoutScale", String.valueOf(mOutputScale));*/

        /*photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
        //layoutParams.addRule(13);
       // this.l2.removeAllViews();
        this.linearLayout.addView(photoLayout2,layoutParams);*/

            this.mPhotoLayout = photoLayout2;
            //this.mPhotoLayout.setBackgroundImage(bitmap);
            // this.photoLayout2.setQuickActionClickListener(this);
            //  Log.d("widthssss", String.valueOf(calculateThumbnailSize[0]));
            //   Log.d("heightss", String.valueOf(calculateThumbnailSize[1]));
            this.mPhotoLayout.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);

            // photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
            //layoutParams.addRule(13);
            // this.l2.removeAllViews();
            this.bgLayout.removeAllViews();
            this.bgLayout.addView(this.mPhotoLayout, layoutParams);
        }

    }

    public void setBitmapfromAdapter(int position) {
        if (universalBitmap != null) {
            if (xCoOrdinates.size() > position && yCoOrdinates.size() > position && dxCoOrdinates.size() > position && dyCoOrdinates.size() > position) {
                xValue = xCoOrdinates.get(position);
                yValue = yCoOrdinates.get(position);
                dxValue = dxCoOrdinates.get(position);
                dyValue = dyCoOrdinates.get(position);
                CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));

                Bitmap decodePNGImage = universalBitmap;
                int[] calculateThumbnailSize = calculateThumbnailSize(decodePNGImage.getWidth(), decodePNGImage.getHeight());
                PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage, xValue, yValue, dxValue, dyValue, true);
       /* int[] calculateThumbnailSize = calculateThumbnailSize(getPhotoViewWidth(), getPhotoViewHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,getPhotoViewWidth(), getPhotoViewHeight());*/


                // this.photoLayout2.setQuickActionClickListener(this);
       /* Log.d("widthssss", String.valueOf(decodePNGImage.getWidth()));
        Log.d("heightss", String.valueOf(decodePNGImage.getHeight()));

        Log.d("widthssss", String.valueOf(calculateThumbnailSize[0]));
        Log.d("heightss", String.valueOf(calculateThumbnailSize[1]));
        Log.d("checkkoutScale", String.valueOf(mOutputScale));*/

        /*photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
        //layoutParams.addRule(13);
       // this.l2.removeAllViews();
        this.linearLayout.addView(photoLayout2,layoutParams);*/

                this.mPhotoLayout = photoLayout2;
                //this.mPhotoLayout.setBackgroundImage(bitmap);
                // this.photoLayout2.setQuickActionClickListener(this);
                //  Log.d("widthssss", String.valueOf(calculateThumbnailSize[0]));
                //   Log.d("heightss", String.valueOf(calculateThumbnailSize[1]));
                this.mPhotoLayout.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);

                // photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
                //layoutParams.addRule(13);
                // this.l2.removeAllViews();
                this.bgLayout.removeAllViews();
                this.bgLayout.addView(this.mPhotoLayout, layoutParams);
            }

        }


    }

    public int[] calculateThumbnailSize(int i, int i2) {
        int[] iArr = new int[2];
        float f = (float) i;
        float photoViewWidth = f / ((float) getPhotoViewWidth());
        float f2 = (float) i2;
        float max = Math.max(photoViewWidth, f2 / ((float) getPhotoViewHeight()));
        if (max == photoViewWidth) {
            iArr[0] = getPhotoViewWidth();
            iArr[1] = (int) (f2 / max);
        } else {
            iArr[0] = (int) (f / max);
            iArr[1] = getPhotoViewHeight();
        }
        return iArr;
    }

    private int getPhotoViewWidth() {
        return this.bgLayoutwidth;
    }

    private int getPhotoViewHeight() {
        return this.getBgLayoutHeight;
    }

    public void openCamGaldialog(int photoType) {
        if (isFinishing() || isDestroyed()) {

            return;
        }
        if (!isFinishing()) {
            if (photoType != -1) {
                this.photoPosition = photoType;
            }

            if (dialog_new == null || !dialog_new.isShowing()) {
                //SandboxChoosen.getDataInstance().setPicKImage(s);
                // this.global = s;
                dialog_new.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
                dialog_new.setCancelable(true);
                dialog_new.setContentView(R.layout.select_image_layout);
                RelativeLayout galleryImage = dialog_new.findViewById(R.id.select_gallery);
                RelativeLayout cameraImage = dialog_new.findViewById(R.id.select_camera);
                ImageView closeDialog = dialog_new.findViewById(R.id.img_crctn_back);
                closeDialog.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog_new.dismiss();
                    }
                });

                galleryImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        if (pickIntent.resolveActivity(getPackageManager()) != null) {
                            try {
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            } catch (ActivityNotFoundException e) {
                                Log.e("TAG", "Not Found.");
                            }
                        }
                        if (dialog_new != null && dialog_new.isShowing()) {
                            dialog_new.dismiss();
                        }

                    }
                });
                cameraImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if (ContextCompat.checkSelfPermission(DoubleFrameActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(DoubleFrameActivity.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
                        } else {
                            launchCamera();
                        }

                    /*if (checkCameraPermission() && checkStoragePermission()) {
                        launchCamera();
                    }*/
                        if (dialog_new != null && dialog_new.isShowing()) {
                            dialog_new.dismiss();
                        }

                    }
                });
                if (!isFinishing() && !isDestroyed()) {
                    if (dialog_new != null && !dialog_new.isShowing()) {
                        dialog_new.show();
                    }
                }

            }
        }

    }


    public boolean checkStoragePermission() {
        int result = ContextCompat.checkSelfPermission(this, READ_EXTERNAL_STORAGE);
        int result1 = ContextCompat.checkSelfPermission(this, WRITE_EXTERNAL_STORAGE);

        return result == PackageManager.PERMISSION_GRANTED && result1 == PackageManager.PERMISSION_GRANTED;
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
        ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);

    }

    public void requestStoragePermission() {
        ActivityCompat.requestPermissions((Activity) this, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PERMISSION_REQUEST_CODE);

    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        switch (requestCode) {

            case PERMISSION_CAMERA_REQUEST_CODE:
                if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
//                    Toast.makeText(getApplicationContext(), "Permission Granted", Toast.LENGTH_SHORT).show();
                    // main logic
                } else {
                    showCamPermisionDialog();
                }
                break;
        }
    }

    private void showCamPermisionDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(DoubleFrameActivity.this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setCancelable(false);
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        requestCameraPermission();

                    }
                });
        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }

    public void showPermisionDialog1() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(getString(R.string.permission_request_msg));
        dialog.setTitle(getString(R.string.permission_request));
        dialog.setPositiveButton(getString(R.string.ok),
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
//                        if (!checkCameraPermission()) {
//                            requestCameraPermission();
//
//                        }

                    }
                });
        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
        });
        AlertDialog alertDialog = dialog.create();
        alertDialog.show();
    }


    public void launchCamera() {
        if (ContextCompat.checkSelfPermission(DoubleFrameActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
          /*  File path = new File(returnElevenPath(getApplicationContext().getPackageName()+ "/temp data"));
            if (!path.exists()) path.mkdirs();
            File image = new File(path, "image_capture_frame.jpg");
            Uri imageUri = FileProvider.getUriForFile(EditScreen.this.getApplicationContext(), getApplicationContext().getPackageName() + ".provider", image);
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
            if (cameraIntent.resolveActivity(getPackageManager()) != null) {
                startActivityForResult(cameraIntent, CAMERA_REQUEST);
            }*/

            File photo = null;
            try {
                photo = createImageFiles();
                Uri photoURI = FileProvider.getUriForFile(DoubleFrameActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                // intent.putExtra(MediaStore.EXTRA_OUTPUT, Uri.fromFile(photo));
                intent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                photoData.saveUriPath(Uri.fromFile(photo).getPath());
                if (intent.resolveActivity(getPackageManager()) != null) {
                    // Start the image capture intent to take photo
                    startActivityForResult(intent, CAMERA_REQUEST);
                }

            } catch (IOException e) {
                //TODO warn the user the photo fail
            }
        }


    }


    private File createImageFiles() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        // currentPhotoPaths = image.getAbsolutePath();
        return image;
    }


    /* access modifiers changed from: protected */

    public String getPathFromUri(Context context, Uri uri) {
        String[] projection = {MediaStore.Images.Media.DATA};
        Cursor cursor = context.getContentResolver().query(uri, projection, null, null, null);

        if (cursor != null) {
            int columnIndex = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
            cursor.moveToFirst();
            String filePath = cursor.getString(columnIndex);
            cursor.close();
            return filePath;
        }

        return uri.getPath(); // Fallback to getting path directly from Uri
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == RESULT_LOAD_IMAGE && resultCode == -1 && data != null) {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setMoveToforeground(false);
            }
            Uri selectedImage = data.getData();
            //   String[] filePathColumn = {"_data"};
            if (selectedImage != null) {
                // Cursor cursor = getContentResolver().query(selectedImage, filePathColumn, null, null, null);
                // String filePath = getPathFromUri(this, selectedImage);
                //CommonMethods.getInstance().setFilePaths(filePath);
                String filePath = RealPathUtil.getPath(this, selectedImage);
                if (filePath != null) {
                    if (photoPosition == 1) {
                        CommonMethods.getInstance().setFilePaths(filePath);
                    } else {
                        CommonMethods.getInstance().setSecondFilepath(filePath);
                    }
                    // setBitmap();
                    // setBitmap(-28.07,34.31,336.06,32.74);
                    setBitmap();
                   /* this.bgLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {
                            mOutputScale = calculateOutputScaleFactor(bgLayout.getWidth(), bgLayout.getHeight());
                            if (universalBitmap!=null){
                                setBitmap();
                            }
                            else {
                                finish();
                            }


                            if (Build.VERSION.SDK_INT >= 16) {
                                DoubleFrameActivity.this.bgLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            } else {
                                DoubleFrameActivity.this.bgLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                            }
                        }
                    });*/
                }





                /*imageUri = selectedImage;
                Bitmap b = null;
                try {
                    if (imageUri != null) {
                        b = convertBitmap(imageUri, true);
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                selcBitmap = b;
//                    analyzer();
                EraseImage.getDataInstance().setPicKImage(selcBitmap);*/


                // assignBitmap(selcBitmap);
                    /*if (b != null && global != null) {
                        if (frameType == 2) {
                            blend_layout.setVisibility(View.VISIBLE);
                            addPicStickerView(b);
                            mCurrentView.originalBitmap = b;
                        } else {
                            int xCoord = 0, yCoord = 0;
                            if (xCoord == 0 && yCoord == 0) {
                                global.setBitmap(b);
                            } else {
                                global.setBitmap(b, xCoord, yCoord);
                            }
                            filterBitMap = b;
                        }
                    }*/


            }

        }
        if (requestCode == CAMERA_REQUEST && resultCode == -1) {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setMoveToforeground(false);
            }
            if (photoPosition == 1) {
                CommonMethods.getInstance().setFilePaths(photoData.getUriPath());
            } else {
                CommonMethods.getInstance().setSecondFilepath(photoData.getUriPath());
            }
            //  setBitmap(-28.07,34.31,336.06,32.74);
            setBitmap();


            // setBitmap();


           /* Bitmap b = BitmapFactory.decodeFile(photoData.getUriPath());
            selcBitmap = b;
//            analyzer();

            EraseImage.getDataInstance().setPicKImage(selcBitmap);
            assignBitmap(selcBitmap);*/


        }

        if (requestCode == 111) {
            if (resultCode == Activity.RESULT_OK) {
                String originaText = data.getStringExtra("originalText");
                int textColor = data.getIntExtra("textColor", Color.parseColor("#00ff00"));
                int shadowColor = data.getIntExtra("shadowValue", 0);
                int typeFace = data.getIntExtra("typeFace", 1);

                currentColor = textColor;
                shadowValue = shadowColor;
                if (typeFace == 1) {
                    selectedType = type_1;
                } else if (typeFace == 2) {
                    selectedType = type_2;
                } else if (typeFace == 3) {
                    selectedType = type_3;
                } else if (typeFace == 4) {
                    selectedType = type_4;
                } else if (typeFace == 5) {
                    selectedType = type_5;
                } else if (typeFace == 6) {
                    selectedType = type_6;
                } else if (typeFace == 7) {
                    selectedType = type_7;
                } else if (typeFace == 8) {
                    selectedType = type_8;
                } else if (typeFace == 9) {
                    selectedType = type_9;
                } else if (typeFace == 10) {
                    selectedType = type_10;
                } else if (typeFace == 11) {
                    selectedType = type_11;
                } else if (typeFace == 12) {
                    selectedType = type_12;
                } else if (typeFace == 13) {
                    selectedType = type_13;
                }
                addStickerView(originaText, currentColor, selectedType);


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }
        if (requestCode == 112) {
            if (resultCode == Activity.RESULT_OK) {
                String originaText = data.getStringExtra("originalText");
                int textColor = data.getIntExtra("textColor", Color.parseColor("#00ff00"));
                int shadowColor = data.getIntExtra("shadowValue", 0);
                int typeFace = data.getIntExtra("typeFace", 1);

                currentColor = textColor;
                shadowValue = shadowColor;
                if (typeFace == 1) {
                    selectedType = type_1;
                } else if (typeFace == 2) {
                    selectedType = type_2;
                } else if (typeFace == 3) {
                    selectedType = type_3;
                } else if (typeFace == 4) {
                    selectedType = type_4;
                } else if (typeFace == 5) {
                    selectedType = type_5;
                } else if (typeFace == 6) {
                    selectedType = type_6;
                } else if (typeFace == 7) {
                    selectedType = type_7;
                } else if (typeFace == 8) {
                    selectedType = type_8;
                } else if (typeFace == 9) {
                    selectedType = type_9;
                } else if (typeFace == 10) {
                    selectedType = type_10;
                } else if (typeFace == 11) {
                    selectedType = type_11;
                } else if (typeFace == 12) {
                    selectedType = type_12;
                } else if (typeFace == 13) {
                    selectedType = type_13;
                }
                if (originaText != null && currentColor != -1 && selectedType != null && shadowValue != -1) {
                    if (listener != null) {
                        listener.onEditTextUpdatedportLand(originaText, currentColor, selectedType, shadowValue);
                    }

                }
                // addStickerView(originaText, currentColor, selectedType);


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }

        /*else {

            SharedPreferences pref = getApplicationContext().getSharedPreferences("N_Photo_Frames", MODE_PRIVATE);
            boolean isDoublePopShown = pref.getBoolean("isDoublePop", false);
            if (!isDoublePopShown) {
                changeImgWithDouble();
            }

        }*/


    }

    public void addStickerView(int mResource) {

        ImageView stickerImageView = new ImageView(this);

        int width = 200;
        int height = 200;
        stickerImageView.setImageResource(mResource);
        stickerImageView.setLayoutParams(new ViewGroup.LayoutParams(width, height));

      /*  RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(width, height);
        params.addRule(RelativeLayout.CENTER_IN_PARENT);
        params.setMargins(20, 20, 20, 20);
        stickerImageView.setLayoutParams(params);*/

        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                width, height);
        layoutParams.gravity = Gravity.CENTER;
        layoutParams.setMargins(20, 20, 20, 20);
        stickerImageView.setLayoutParams(layoutParams);

        frameLayout.addView(stickerImageView);


        MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(DoubleFrameActivity.this, stickerImageView);
        stickerImageView.setOnTouchListener(multiTouchListener2view);


        /*final StickerView stickerView = new StickerView(this);
        stickerView.setImageResource(mResource);
        stickerView.setOperationListener(new StickerView.OperationListener() {
            @Override
            public void onDeleteClick() {
                if (stickerView!=null){
                    if (stickerView.getIsedit()){
                        mViews.remove(stickerView);
                        frameLay.removeView(stickerView);
                    }
                }

            }

            @Override
            public void onEdit(StickerView stickerView) {
                if (mCurrentEditTextView != null) {
                    mCurrentEditTextView.setInEdit(false);
                }
                mCurrentView.setInEdit(false);
                mCurrentView = stickerView;
                mCurrentView.setInEdit(true);
            }

            @Override
            public void onTop(StickerView stickerView) {
                int position = mViews.indexOf(stickerView);
                if (position == mViews.size() - 1) {
                    return;
                }
                if (position >= 0 && position < mViews.size()) {
                    StickerView stickerTemp = (StickerView) mViews.remove(position);
                    mViews.add(mViews.size(), stickerTemp);
                }
            }
        });
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);
        frameLay.addView(stickerView, lp);
        mViews.add(stickerView);
        setCurrentEdit(stickerView);*/
    }

    private void addStickerView(String text, int currentColor, Typeface selectedType) {


        if (text != null && selectedType != null && shadowValue != -1 && currentColor != -1) {
            textViewStikcers = new TextView(DoubleFrameActivity.this);
            textViewStikcers.setText(text);
            textViewStikcers.setTextSize(40);
            textViewStikcers.setPadding(10, 10, 10, 10);
            textViewStikcers.setGravity(Gravity.CENTER);
            textViewStikcers.setTextColor(currentColor);
            textViewStikcers.setTypeface(selectedType);
            textViewStikcers.setShadowLayer(1, shadowValue, shadowValue, Color.BLACK);

            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT);
            layoutParams.gravity = Gravity.CENTER;
            layoutParams.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(layoutParams);

            /*RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.addRule(RelativeLayout.CENTER_IN_PARENT);
            params.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(params);*/
            frameLayout.addView(textViewStikcers);


                          /*  Log.d(TAG, "onCreate checkValueText: " + GettersSetters.getInstance().isStickerZoom());
                            Log.d(TAG, "onCreate isUserImageZoomText: " + GettersSetters.getInstance().isUserImageZoom());
                            Log.d(TAG, "onCreate isTextText " + GettersSetters.getInstance().isTextZoom());*/

            MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(DoubleFrameActivity.this, textViewStikcers, textViewStikcers, currentColor);
            textViewStikcers.setOnTouchListener(multiTouchListener2view);
        }


     /*   final StickerView stickerView = new StickerView(this);
        StringBuilder sb = new StringBuilder(text);
        int i = 0;
        while ((i = sb.indexOf(" ", i + 20)) != -1) {
            sb.replace(i, i + 1, "\n");
        }
        text = sb.toString();

        Bitmap bitmap = textAsBitmap(text, 34, currentColor, selectedType);
//        Bitmap bitmap = drawMultilineTextToBitmap(ImageEditActivity.this, R.mipmap.transparent, text, currentColor, selectedType);
        stickerView.setBitmap(bitmap);
//        stickerView.setImageResource(imageName);
        stickerView.setOperationListener(new StickerView.OperationListener() {
            @Override
            public void onDeleteClick() {
                if (stickerView!=null){
                    if (stickerView.getIsedit()){
                        mViews.remove(stickerView);
                        frame.removeView(stickerView);
                    }
                }

            }

            @Override
            public void onEdit(StickerView stickerView) {
                if (mCurrentEditTextView != null) {
                    mCurrentEditTextView.setInEdit(false);
                }
                mCurrentView.setInEdit(false);
                mCurrentView = stickerView;
                mCurrentView.setInEdit(true);
            }

            @Override
            public void onTop(StickerView stickerView) {
                int position = mViews.indexOf(stickerView);
                if (position == mViews.size() - 1) {
                    return;
                }
                StickerView stickerTemp = (StickerView) mViews.remove(position);
                mViews.add(mViews.size(), stickerTemp);
            }
        });
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.MATCH_PARENT, RelativeLayout.LayoutParams.MATCH_PARENT);

        lp.addRule(RelativeLayout.ALIGN_PARENT_BOTTOM, RelativeLayout.TRUE);

        frame.addView(stickerView, lp);
        mViews.add(stickerView);
        setCurrentEdit(stickerView);*/
    }

    public void reoveStickerBorders() {
        edit_recycle.setVisibility(View.GONE);
    }

   /* @Override
    public void onConfigurationChanged(Configuration newConfig) {
        // refresh your views here
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }*/

}