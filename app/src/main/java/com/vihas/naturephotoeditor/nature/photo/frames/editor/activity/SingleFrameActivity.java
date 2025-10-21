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
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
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
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ItemAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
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

public class SingleFrameActivity extends BaseActivity {

    public static int RESULT_LOAD_IMAGE = 1;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int CAMERA_REQUEST = 1888;
    LinearLayout bgLayout;
    RecyclerView edit_recycle;
    TextView framesText;
    TextView saveImage;
    /*static ArrayList<Object> doubleFramesShortList = new ArrayList<>();
    static ArrayList<Object> doubleFramesShortListThumb = new ArrayList<>();*/
    static ArrayList<Object> singleFramesShortList = new ArrayList<>();
    static ArrayList<Object> singleFramesShortList_thumb = new ArrayList<>();
    String fromMain,posName;
    public static SingleFrameActivity sfa;
    int pos;
    public Bitmap universalBitmap;
    protected float mOutputScale = 1.0f;
    public int bgLayoutwidth=1;
    public int getBgLayoutHeight=1;

    int photoPosition=1;
    private Dialog dialog_new;
    private PhotoData photoData;
    TextView addPic;
    PhotoLayout mPhotoLayout;
    List<Double> xCoOrdinates;
    List<Double> yCoOrdinates;
    List<String> imageBackground;
    double xValue;
    double yValue;
    FrameLayout frameLayout;
    int scrollTOPos;

    public static ArrayList<Object> stickersShortList = new ArrayList<>();
    public static ArrayList<Object> bordersShortList = new ArrayList<>();
    public static ArrayList<Object> bordersShortList1 = new ArrayList<>();

    TextView stickers,borders,text,save;

    private int currentColor = Color.parseColor("#00ff00");
    int shadowValue = 0;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    String app_lang;
    public TextView textViewStikcers;

    public FrameLayout border_linear;
    androidx.appcompat.app.AlertDialog dialog_save;
    public File imageFile;
    String savedImage;
    EditTextportandland listener;
    public RelativeLayout delete_text_lay;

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
        setContentView(R.layout.activity_single_frame);
//        hideSystemUI();
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        sfa = this;
        delete_text_lay = findViewById(R.id.delete_text_lay);
        AnalyticsLogger.logEvent(SingleFrameActivity.this, "SingleFrameActivity", null);

        if (CloudDatabase.getFirebase()!=null){
            InterstitialAdManager.getInstance().loadInterstitialAd(SingleFrameActivity.this, getResources().getString(R.string.result_inter_high),getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
            /*if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                InterstitialAdManagerDynamic.getInstance().loadInterstitialAdHigh(SingleFrameActivity.this, getResources().getString(R.string.result_inter_high),getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
            }
            else {
                InterstitialAdManagerDynamic.getInstance().loadInterstitialAd(SingleFrameActivity.this, getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
            }*/
        }

        app_lang = "";
        stickersShortList.clear();
        bordersShortList.clear();
        bordersShortList1.clear();
        bordersShortList1.add("border_empty");
        bordersShortList.add("border_empty");
        stickers=findViewById(R.id.stickers);
        stickers.setSelected(true);
        borders=findViewById(R.id.border);
        borders.setSelected(true);
        text=findViewById(R.id.text_style);
        text.setSelected(true);
        border_linear = findViewById(R.id.border_linear);


        xCoOrdinates= Arrays.asList(409.56,231.335,262.71,8.81, 498.086, 140.97, 468.69, 62.87, 478.49, 110.016, 255.44, 440.81, 274.28, 9.79, 405.40, 107.07,  214.75, -42.95, 242.63, -24.866
                , 90.42, -40.10, -22.98, 457.018, 453.89, 518.83, 394.47, 510.89, -24.866 , 212.49, -39.18 , -65.95, 441.571, 475.63, 12.668, 449.10, -45.21,437.411, 30.89, 446.45, 445.33, 176.32
                , 404.63, 454.72, 464.66 , 412.35, 387.74, 180.09, 400.88, 196.67

                , 349.35,390.56,379.02, 2.26, -6.78, 47.48, 10.94, 394.09, -20.56, 257.68, 218.52, 376.76, 431.449, 460.409

                , 32.480,262.60,326.467, 258.46, 145.45, 196.30, 30.69, 1.41, 193.28, 9.17, 197.42, 128.100, 148.08, 164.27

                , -76.48,-94.215,348.91, 431.02, 426.50, -29.116, 426.76, 452.12, -48.97, -11.98, 445.730, 434.036, 34.45, 450.61

                , -16.30,15.07,340.99, 413.91, 7.14, 429.90, 448.74, 358.53, 412.56, 411.42, 450.62, 31.52, 489.79, -16.11

                ,41.39,420.33, 365.75, -17.33, -19.96, 219.26, -3.014, 21.30, -24.11, 342.10, 196.22, 373.36, 380.91, 218.90

                , 2.82,370.12,101.67, 87.41, 164.30, 293.87, 7.76, 410.78, -33.89, 207.59, 155.22, 5.239, 61.39, -117.88

                , 387.31,395.46 ,349.26, 402.38, 477.74, -150.729, 0.32, 419.34, 366.97, 480.00, 397.112, 430.268, 428.76, 433.65

                , 434.03 ,420.11,390.88, 32.40 , 411.94, 347.42 , 25.99, 476.23, 426.50, 419.13, -25.99, 440.28, -117.91, 48.58

                , 82.88,342.85,397.11, 231.33, 47.07, 217.77, 15.07, 36.169,-7.53, 36.71, 31.72, 225.30, -25.620 , -23.603);

        yCoOrdinates=Arrays.asList(35.389, -33.883,  -11.698, 9.88, 149.83, -42.97, -24.84, -67.766, 212.70, -108.802
                , 21.082, 13.55, -44.424, -45.93, 75.29, -47.43, -45.177, -51.20, -66.63, 174.58, 112.94, -32.83, -29.36
                , -50.82, 213.20, 99.38, -73.022, 170.477, 112.31, -79.81, -129.50, -51.39, -68.51, -64.001, -14.682, -16.57, 7.138, -48.18, 60.23, 27.10, -42.79, 67.013, 23.26, 24.71, -49.18, 4.57, 102.10, -109.17, 84.33, 87.20

                , 22.72,18.98,54.21, 2.25, -31.62, -23.35, -64.001, -18.82, 16.72, 6.77, -67.76, -51.95, -20.97, -32.37

                , -76.29,28.61, -0.75, 15.059, 26.08, -31.62 , 14.12, 3.53, 7.52, 16.94, 5.27, 13.55, -10.54, 75.29

                ,-67.76,-57.94, -4.51, 6.02, 7.16, -23.34, 7.16, -28.61, -62.87, 4.37, -17.31, 53.46, 51.03, -30.87

                , 110.68,128.37,36.89, 16.08, -14.30, 6.77, -43.67, 17.31, -49.69, -33.13, -6.023, 20.32, -70.02, -17.31

                ,23.96,-18.82,29.65, -33.86, 42.16, 33.11, 105.77, -73.84, 79.06, -40.57, 14.30, -21.83, -69.27, 55.71

                , -12.709,-50.61,37.78, 38.68, -88.59, 44.42, -26.83, 47.54, 8.098, -14.306, 36.14, 62.09, 37.08, -128.042

                ,15.05,26.35, 5.64, -12.04, 54.96, -17.927, 1.44, 133.20, -11.29, 130.05, 82.82, 35.76, 55.71, 27.10

                ,136.64,62.49, 13.553, -35.38, 30.118, 57.60, -14.30, -62.872, 52.70, 7.52,-6.02, -32.37, -4.942, 30.11

                ,45.17,43.67, 48.18, 38.40, 40.65,-18.82, -38.40, -19.57, 3.764, 35.29, -16.93, -10.54, 31.62, -44.269);
        imageBackground=Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"

                , "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1"
                ,"cakef_14", "single_trending_1", "single_trending_1", "single_trending_1", "cakef_10", "single_trending_1", "cakef_8", "cakef_7", "single_trending_1", "cakef_5","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "beachf_12", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "hoarding_14", "single_trending_1","hoarding_12", "single_trending_1", "hoarding_10", "single_trending_1", "hoarding_8", "single_trending_1", "hoarding_6", "single_trending_1", "single_trending_1", "hoarding_3", "hoarding_2", "hoarding_1"
                , "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "waterfall_9", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                , "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "wild_2", "single_trending_1"
                , "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","single_trending_1", "single_trending_1" , "single_trending_1", "single_trending_1"
        );

        photoData = new PhotoData(this);


        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    PERMISSION_CAMERA_REQUEST_CODE);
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
        boolean isDoublePopShown = pref.getBoolean("isDoublePop", false);
        if (!isDoublePopShown) {
            changeImgWithDouble();
        }

        addPic=(TextView)findViewById(R.id.add_pic);
        addPic.setSelected(true);

        AnalyticsLogger.logEvent(SingleFrameActivity.this, "screen_view_frames_edit", null);

        dialog_new = new Dialog(SingleFrameActivity.this);
        bgLayout=(LinearLayout) findViewById(R.id.bglay);
        edit_recycle=(RecyclerView) findViewById(R.id.edit_recycle);
        framesText=(TextView) findViewById(R.id.frames);
        framesText.setSelected(true);
        save=(TextView) findViewById(R.id.save);
        save.setSelected(true);
        frameLayout=(FrameLayout)findViewById(R.id.FrameLayout1);
        singleFramesShortList.clear();
        singleFramesShortList_thumb.clear();
        // fromMain = getIntent().getStringExtra("fromFea");
        pos = 1;
        if (getIntent().hasExtra("POSITION")) {
            pos = getIntent().getIntExtra("POSITION", 1);
            posName = getIntent().getStringExtra("NAME");
            fromMain = getIntent().getStringExtra("fromFea");
            xValue=getIntent().getDoubleExtra("xValue",0.0);
            yValue=getIntent().getDoubleExtra("yValue",0.0);
        }

        /*if (BlendList != null && BlendList.size() > 0) {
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

                                  *//*  String[] paths = posName.split("/");
                                    if(paths.length>0){
                                        String catName = paths[paths.length - 1].split("_")[0];
                                        if(mPath.contains(catName)){
                                            if(!isValuCheck){
                                                scrollTOPos = doubleFramesShortList.size()-1;
                                                isValuCheck = true;
                                            }
                                        }
                                    }*//*

                                }


                            }


                        }
                    }

                }

            }

        }*/

        if (BlendList != null && BlendList.size() > 0) {
            if (fromMain != null) {
                boolean isValuCheck = false;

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
                                    singleFramesShortList_thumb.add(sPath);
                                    singleFramesShortList.add(mPath);

                                    /*String[] paths = posName.split("/");
                                    if(paths.length>0){
                                        String catName = paths[paths.length - 1].split("_")[0];
                                        if(mPath.contains(catName)){
                                            if(!isValuCheck){
                                                scrollTOPos = singleFramesShortList.size()-1;
                                                isValuCheck = true;
                                            }
                                        }
                                    }*/
                                    String[] paths = posName.split("/");
                                    if(paths.length>0){
                                        String catName = paths[paths.length - 1].split("_")[0];
                                        if(mPath.contains(catName)){
                                            if(!isValuCheck){
                                                scrollTOPos = singleFramesShortList.size()-1;
                                                isValuCheck = true;
                                            }
                                        }
                                    }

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
                AnalyticsHelper.trackClick("framesText", getScreenName());
                AnalyticsLogger.logEvent(SingleFrameActivity.this, "button_click_edit_frames", null);

                openFrames();


            }
        });
        addPic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("addPic", getScreenName());
                AnalyticsLogger.logEvent(SingleFrameActivity.this, "photo_source_selected_edit_camera", null);

                reoveStickerBorders();
                openCamGaldialog(1);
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
                universalBitmap=myBitmap;

            }

        }
        this.bgLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                bgLayoutwidth=bgLayout.getWidth();
                getBgLayoutHeight=bgLayout.getHeight();

                mOutputScale = calculateOutputScaleFactor(bgLayoutwidth, getBgLayoutHeight);
               /* Log.d("widthssss", String.valueOf(baseTemplateDetailActivity.linearLayout.getWidth()));
                Log.d("heightss", String.valueOf(baseTemplateDetailActivity.linearLayout.getHeight()));*/
                //setBitmap(-28.07,34.31,336.06,32.74);
                if (universalBitmap!=null){
                    setBitmap();
                }
                else {
                    finish();
                }


                if (Build.VERSION.SDK_INT >= 16) {
                    SingleFrameActivity.this.bgLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    SingleFrameActivity.this.bgLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        });
       /* saveImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("next", getScreenName());
                AnalyticsLogger.logEvent(SingleFrameActivity.this, "button_click_edit_next", null);
                Bitmap bitmap=createOutputImage();
               CommonMethods.getInstance().setCommonBitmapNature(bitmap);
               Intent intent=new Intent(SingleFrameActivity.this,LandacepEditframesActivity.class);
               startActivity(intent);
               overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

            }
        });*/

        createFonts();

        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(SingleFrameActivity.this, "album", getResources().getString(R.string.common_n));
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
                AnalyticsHelper.trackClick("stickers", getScreenName());
                openStickers();
            }
        });


        borders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("borders", getScreenName());

                // reoveStickerBorders();
                openBorders();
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
                        startActivityForResult(new Intent(SingleFrameActivity.this, LandscapeTextActivity.class),111);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                });
            }
        });

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("save", getScreenName());

                reoveStickerBorders();

                withoutMark();
            }
        });

    }


    public void withoutMark() {
        //water_mark.setVisibility(View.INVISIBLE);
        /*Bundle bundle2 = new Bundle();
        bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "SavedImages");
        if (mFirebaseAnalytics != null) {
            mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
        }*/
        // reoveStickerBorders();
        frameLayout.setDrawingCacheEnabled(true);

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(SingleFrameActivity.this);
        builder.setCancelable(false);
        final View customLayout = getLayoutInflater().inflate(R.layout.saving_card_port, null);
        builder.setView(customLayout);
        dialog_save = builder.create();
        dialog_save.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog_save.show();


        Bitmap b = Bitmap.createBitmap(frameLayout.getDrawingCache());

        HandlerThread readThreadH = new HandlerThread("");
        readThreadH.start();
        Handler myHandler = new Handler(readThreadH.getLooper());

        myHandler.postDelayed(new Runnable() {
            @Override
            public void run() {

                if (SingleFrameActivity.this.saveImageToSDCard(b)) {
                    if (dialog_save!=null){

                        if (dialog_save.isShowing() && !((Activity) SingleFrameActivity.this).isFinishing()){
                            dialog_save.dismiss();
                        }

                    }
                    startActivity(new Intent(SingleFrameActivity.this, ShareFrame.class)
                            .putExtra("SAVED_IMG", savedImage));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                    Toast.makeText(SingleFrameActivity.this, getResources().getString(R.string.saved_succesfully_album), LENGTH_SHORT).show();
                }
                else {
                    if (dialog_save!=null){

                        if (dialog_save.isShowing() && !((Activity) SingleFrameActivity.this).isFinishing()){
                            dialog_save.dismiss();
                        }

                    }
                }



            }
        }, 1000);


        frameLayout.setDrawingCacheEnabled(false);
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
        prepareList(stickersShortList, stickersShortList, 1012);
    }
    private void openBorders() {
        prepareList(bordersShortList, bordersShortList, 2012);
    }

    private void changeImgWithDouble() {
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
                dialog.dismiss();
            }
        });

        dialog.show();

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
        editor.putBoolean("isDoublePop", true);
        editor.apply();
    }

    public  float calculateOutputScaleFactor(int i2, int i) {
        float min = ((float) Math.min(i, i2)) / 640.0f;
        float f = 1.0f;
        if (min < 1.0f && min > 0.0f) {
            f = 1.0f / min;
        }
        //  ALog.d("ImageUtils", "calculateOutputScaleFactor, viewWidth=" + i + ", viewHeight=" + i2 + ", ratio=" + f);
        return f;
    }
    private void openFrames() {
        // prepareList(doubleFramesShortListThumb, doubleFramesShortList, 1102);

        prepareList(singleFramesShortList_thumb, singleFramesShortList, 1101);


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

    private void prepareList(ArrayList listThumb, ArrayList list, int code) {


        edit_recycle.setHasFixedSize(true);

        LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        ItemAdapter framesAdapter = new ItemAdapter(SingleFrameActivity.this, listThumb, list, code);

//            edit_recycle.setLayoutManager(linearVertical);
        edit_recycle.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        edit_recycle.setItemAnimator(new DefaultItemAnimator());
        edit_recycle.setAdapter(framesAdapter);
        edit_recycle.setVisibility(View.VISIBLE);
        if(scrollTOPos>0){
            edit_recycle.scrollToPosition(scrollTOPos);
        }

    }

    /*public void setBitmap(double xValue,double yValue,double dxValue, double dyValue  ){
        Bitmap decodePNGImage = universalBitmap;
        int[] calculateThumbnailSize = calculateThumbnailSize(decodePNGImage.getWidth(), decodePNGImage.getHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,xValue,yValue,dxValue,dyValue,true);
       *//* int[] calculateThumbnailSize = calculateThumbnailSize(getPhotoViewWidth(), getPhotoViewHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,getPhotoViewWidth(), getPhotoViewHeight());*//*



        // this.photoLayout2.setQuickActionClickListener(this);
        Log.d("widthssss", String.valueOf(decodePNGImage.getWidth()));
        Log.d("heightss", String.valueOf(decodePNGImage.getHeight()));

        Log.d("widthssss", String.valueOf(calculateThumbnailSize[0]));
        Log.d("heightss", String.valueOf(calculateThumbnailSize[1]));
        Log.d("checkkoutScale", String.valueOf(mOutputScale));

        *//*photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
        //layoutParams.addRule(13);
       // this.l2.removeAllViews();
        this.linearLayout.addView(photoLayout2,layoutParams);*//*

        photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
        //layoutParams.addRule(13);
        // this.l2.removeAllViews();
        this.bgLayout.removeAllViews();
        this.bgLayout.addView(photoLayout2,layoutParams);
    }*/
    public void setBitmap(){
        if (universalBitmap!=null){
            Bitmap decodePNGImage = universalBitmap;
            int[] calculateThumbnailSize = calculateThumbnailSize(decodePNGImage.getWidth(), decodePNGImage.getHeight());
            PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,xValue,yValue,false);
       /* int[] calculateThumbnailSize = calculateThumbnailSize(getPhotoViewWidth(), getPhotoViewHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,getPhotoViewWidth(), getPhotoViewHeight());*/
            int width = calculateThumbnailSize[0];
            int height = calculateThumbnailSize[1];

// Update FrameLayout1 size
            ViewGroup.LayoutParams frameParams = frameLayout.getLayoutParams();
            frameParams.width = width;
            frameParams.height = height;
            frameLayout.setLayoutParams(frameParams);



            // this.photoLayout2.setQuickActionClickListener(this);
        /*Log.d("widthssss", String.valueOf(decodePNGImage.getWidth()));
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

            //photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
            //layoutParams.addRule(13);
            // this.l2.removeAllViews();
            this.bgLayout.removeAllViews();
            this.bgLayout.addView(this.mPhotoLayout,layoutParams);
        }

    }

    public void setBitmapfromAdapter( int position){
        if (universalBitmap!=null){
            if (xCoOrdinates.size()>position && yCoOrdinates.size()>position){
                xValue=xCoOrdinates.get(position);
                yValue=yCoOrdinates.get(position);
                CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));
                Bitmap decodePNGImage = universalBitmap;
                int[] calculateThumbnailSize = calculateThumbnailSize(decodePNGImage.getWidth(), decodePNGImage.getHeight());
                PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,xValue,yValue,false);
       /* int[] calculateThumbnailSize = calculateThumbnailSize(getPhotoViewWidth(), getPhotoViewHeight());
        PhotoLayout photoLayout2 = new PhotoLayout(this, decodePNGImage,getPhotoViewWidth(), getPhotoViewHeight());*/



                // this.photoLayout2.setQuickActionClickListener(this);
        /*Log.d("widthssss", String.valueOf(decodePNGImage.getWidth()));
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

                //photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
                //layoutParams.addRule(13);
                // this.l2.removeAllViews();
                this.bgLayout.removeAllViews();
                this.bgLayout.addView(this.mPhotoLayout,layoutParams);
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
        if (!isFinishing()){
            if (photoType!=-1){
                this.photoPosition=photoType;
            }

            if (dialog_new == null || !dialog_new.isShowing()) {
                //SandboxChoosen.getDataInstance().setPicKImage(s);
                // this.global = s;
                dialog_new.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
                dialog_new.setCancelable(true);
                dialog_new.setContentView(R.layout.select_image_layout);
                RelativeLayout galleryImage = dialog_new.findViewById(R.id.select_gallery);
                RelativeLayout cameraImage = dialog_new.findViewById(R.id.select_camera);
                ImageView closeDialog=dialog_new.findViewById(R.id.img_crctn_back);
                closeDialog.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        dialog_new.dismiss();
                    }
                });

                galleryImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        AnalyticsHelper.trackClick("galleryImage", getScreenName());

                        Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        if (pickIntent.resolveActivity(getPackageManager()) != null) {
                            try {
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            } catch (ActivityNotFoundException e) {
                                Log.e("TAG", "Not Found.");
                            }
                        }
                        if (dialog_new!=null && dialog_new.isShowing()){
                            dialog_new.dismiss();
                        }

                    }
                });
                cameraImage.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        AnalyticsHelper.trackClick("cameraImage", getScreenName());

                        if (ContextCompat.checkSelfPermission(SingleFrameActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(SingleFrameActivity.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
                        } else {
                            launchCamera();
                        }

                    /*if (checkCameraPermission() && checkStoragePermission()) {
                        launchCamera();
                    }*/
                        if (dialog_new!=null && dialog_new.isShowing()){
                            dialog_new.dismiss();
                        }


                    }
                });
                if (!isFinishing() && !isDestroyed()) {
                    if (dialog_new != null && !dialog_new.isShowing()) {
                        dialog_new.show();
                    }
                }
                //dialog_new.show();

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
        AlertDialog.Builder dialog = new AlertDialog.Builder(SingleFrameActivity.this);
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
        if (ContextCompat.checkSelfPermission(SingleFrameActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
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
                Uri photoURI = FileProvider.getUriForFile(SingleFrameActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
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

    public  String getPathFromUri(Context context, Uri uri) {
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
            if (CommonMethods.getInstance()!=null){
                CommonMethods.getInstance().setMoveToforeground(false);
            }

            Uri selectedImage = data.getData();
            //   String[] filePathColumn = {"_data"};
            if (selectedImage != null) {
                // Cursor cursor = getContentResolver().query(selectedImage, filePathColumn, null, null, null);
                // String filePath = getPathFromUri(this, selectedImage);
                //CommonMethods.getInstance().setFilePaths(filePath);
                String filePath= RealPathUtil.getPath(this,selectedImage);

                if (filePath!=null){
                    if (photoPosition==1){
                        CommonMethods.getInstance().setFilePaths(filePath);
                    }
                    else {
                        CommonMethods.getInstance().setSecondFilepath(filePath);
                    }
                    // setBitmap();
                    //setBitmap(-28.07,34.31,336.06,32.74);
                    setBitmap();

                    /*this.bgLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                        public void onGlobalLayout() {

                            mOutputScale = calculateOutputScaleFactor(bgLayout.getWidth(), bgLayout.getHeight());
                            if (universalBitmap!=null){
                                setBitmap();
                            }
                            else {
                                finish();
                            }


                            if (Build.VERSION.SDK_INT >= 16) {
                                SingleFrameActivity.this.bgLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                            } else {
                                SingleFrameActivity.this.bgLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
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
            if (CommonMethods.getInstance()!=null){
                CommonMethods.getInstance().setMoveToforeground(false);
            }
            if (photoPosition==1){
                CommonMethods.getInstance().setFilePaths(photoData.getUriPath());
            }
            else {
                CommonMethods.getInstance().setSecondFilepath(photoData.getUriPath());
            }
            //setBitmap(-28.07,34.31,336.06,32.74);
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
                int textColor=data.getIntExtra("textColor", Color.parseColor("#00ff00"));
                int shadowColor=data.getIntExtra("shadowValue",0);
                int typeFace=data.getIntExtra("typeFace",1);

                currentColor=textColor;
                shadowValue=shadowColor;
                if (typeFace==1){
                    selectedType=type_1;
                }
                else if (typeFace==2){
                    selectedType=type_2;
                }
                else if (typeFace==3){
                    selectedType=type_3;
                }
                else if (typeFace==4){
                    selectedType=type_4;
                }
                else if (typeFace==5){
                    selectedType=type_5;
                }
                else if (typeFace==6){
                    selectedType=type_6;
                }
                else if (typeFace==7){
                    selectedType=type_7;
                }
                else if (typeFace==8){
                    selectedType=type_8;
                }
                else if (typeFace==9){
                    selectedType=type_9;
                }
                else if (typeFace==10){
                    selectedType=type_10;
                }
                else if (typeFace==11){
                    selectedType=type_11;
                }
                else if (typeFace==12){
                    selectedType=type_12;
                }
                else if (typeFace==13){
                    selectedType=type_13;
                }
                addStickerView(originaText, currentColor, selectedType);


            }
            if (resultCode == Activity.RESULT_CANCELED) {
                // Write your code if there's no result
            }
        }
        if (requestCode==112){
            if (resultCode == Activity.RESULT_OK) {
                String originaText = data.getStringExtra("originalText");
                int textColor=data.getIntExtra("textColor",Color.parseColor("#00ff00"));
                int shadowColor=data.getIntExtra("shadowValue",0);
                int typeFace=data.getIntExtra("typeFace",1);

                currentColor=textColor;
                shadowValue=shadowColor;
                if (typeFace==1){
                    selectedType=type_1;
                }
                else if (typeFace==2){
                    selectedType=type_2;
                }
                else if (typeFace==3){
                    selectedType=type_3;
                }
                else if (typeFace==4){
                    selectedType=type_4;
                }
                else if (typeFace==5){
                    selectedType=type_5;
                }
                else if (typeFace==6){
                    selectedType=type_6;
                }
                else if (typeFace==7){
                    selectedType=type_7;
                }
                else if (typeFace==8){
                    selectedType=type_8;
                }
                else if (typeFace==9){
                    selectedType=type_9;
                }
                else if (typeFace==10){
                    selectedType=type_10;
                }
                else if (typeFace==11){
                    selectedType=type_11;
                }
                else if (typeFace==12){
                    selectedType=type_12;
                }
                else if (typeFace==13){
                    selectedType=type_13;
                }
                if (originaText!=null && currentColor!=-1 && selectedType!=null&&shadowValue!=-1){
                    if (listener!=null){
                        listener.onEditTextUpdatedportLand(originaText,currentColor,selectedType,shadowValue);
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


    public void addStickerView(int mResource) {

        ImageView stickerImageView= new ImageView(this);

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


        MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(SingleFrameActivity.this, stickerImageView);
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


        if (text!=null && selectedType!=null && shadowValue!=-1 && currentColor!=-1){
            textViewStikcers = new TextView(SingleFrameActivity.this);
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

            MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(SingleFrameActivity.this, textViewStikcers, textViewStikcers,currentColor);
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

    public  void showEditDialog(Context context, String initialText,
                                int txtColor,final EditTextportandland listener){
        this.listener=listener;
        Intent intent =new Intent(SingleFrameActivity.this,LandscapeTextActivity.class);
        intent.putExtra("textedit",initialText);
        startActivityForResult(intent,112);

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