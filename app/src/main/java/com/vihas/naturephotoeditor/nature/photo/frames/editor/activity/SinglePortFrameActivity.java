package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.widget.Toast.LENGTH_SHORT;
import static androidx.databinding.DataBindingUtil.setContentView;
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
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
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
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccasionItemAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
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

public class SinglePortFrameActivity extends BaseActivity {

    public static int RESULT_LOAD_IMAGE = 1;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int CAMERA_REQUEST = 1888;
    LinearLayout bgLayout;
    RecyclerView edit_recycle;
    LinearLayout framesText;
    LinearLayout saveImage;
    /*static ArrayList<Object> doubleFramesShortList = new ArrayList<>();
    static ArrayList<Object> doubleFramesShortListThumb = new ArrayList<>();*/
   /* static ArrayList<Object> singleFramesShortList = new ArrayList<>();
    static ArrayList<Object> singleFramesShortList_thumb = new ArrayList<>();*/
    static ArrayList<Object> occasionFramesShortList = new ArrayList<>();
    static ArrayList<Object> occasionFramesShortListThumb = new ArrayList<>();
    String fromMain,posName;
    public static SinglePortFrameActivity spfa;
    int pos;
    public Bitmap universalBitmap;
    protected float mOutputScale = 1.0f;
    int photoPosition=1;
    private Dialog dialog_new;
    private PhotoData photoData;
    LinearLayout addPic;
    PhotoLayout mPhotoLayout;

    List<Double> xCoOrdinates;
    List<Double> yCoOrdinates;
    double xValue;
    double yValue;
    ImageView singlePortBack;
    List<String> imageBackground;
    FrameLayout frameLayout;

    androidx.appcompat.app.AlertDialog dialog_save;
    public File imageFile;
    String savedImage;
    EditTextportandland listener;
    public RelativeLayout delete_text_lay;
    public TextView textViewStikcers;

    private int currentColor = Color.parseColor("#00ff00");
    int shadowValue = 0;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    String app_lang;
    LinearLayout text;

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
        setContentView(R.layout.activity_single_port_frame);
//        hideSystemUI();

        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        text = findViewById(R.id.text_style);
        delete_text_lay = findViewById(R.id.delete_text_lay);

        spfa = this;
        AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "SinglePortFrameActivity", null);

        if (CloudDatabase.getFirebase()!=null){

            InterstitialAdManager.getInstance().loadInterstitialAd(SinglePortFrameActivity.this, getResources().getString(R.string.result_inter_high),getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());

            /*if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                InterstitialAdManagerDynamic.getInstance().loadInterstitialAdHigh(SinglePortFrameActivity.this, getResources().getString(R.string.result_inter_high),getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
            }
            else {
                InterstitialAdManagerDynamic.getInstance().loadInterstitialAd(SinglePortFrameActivity.this, getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
            }*/

        }

        photoData = new PhotoData(this);
        xCoOrdinates= Arrays.asList(80.87,82.27,47.117, 39.38, 52.040, 20.394, 14.06, 58.369, 13.361, 14.76, 54.853, 60.47, 45.71, 50.98
                ,33.05,41.48,33.05, 3.53, 49.579, 8.473, 35.8656, 47.82, 64.698, 37.97, -7.0609, 63.066, 48.52, 46.601);
        yCoOrdinates=Arrays.asList(220.61,211.83,257.58, 388.48, 464.058, 370.894, 414.52, 193.541, 362.44, 501.09, 320.92, 399.39, 399.046, 198.64
                ,-37.67,405.97,33.077, 0.73362, 246.325, 89.673, 282.217, 88.67, 140.757, 237.87, 7.0609, 127.91, 95.01, 104.50);
        imageBackground=Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1","single_trending_1", "single_trending_1"
                ,"single_trending_1", "single_trending_1", "single_trending_1", "love_11", "single_trending_1", "love_9","single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1","love_4", "single_trending_1" , "single_trending_1", "single_trending_1");


        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    PERMISSION_CAMERA_REQUEST_CODE);
        }
        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(SinglePortFrameActivity.this, "album", getResources().getString(R.string.common_n));
            }
        }

        createFonts();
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

        addPic=(LinearLayout) findViewById(R.id.add_pic);



        dialog_new = new Dialog(SinglePortFrameActivity.this);
        bgLayout=(LinearLayout) findViewById(R.id.bglay);
        edit_recycle=(RecyclerView) findViewById(R.id.edit_recycle);
        framesText=(LinearLayout) findViewById(R.id.frames);
        saveImage=(LinearLayout) findViewById(R.id.save);
        singlePortBack=(ImageView)findViewById(R.id.single_port_back);
        frameLayout=(FrameLayout)findViewById(R.id.FrameLayout1);
        singlePortBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "SinglePortFrameActivityTopBackClicked", null);
                AnalyticsHelper.trackClick("singlePortBack", getScreenName());
                onBackPressed();
            }
        });
        /*singleFramesShortList.clear();
        singleFramesShortList_thumb.clear();*/
        occasionFramesShortList.clear();
        occasionFramesShortListThumb.clear();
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
                                    singleFramesShortList_thumb.add(sPath);
                                    singleFramesShortList.add(mPath);

                                    *//*String[] paths = posName.split("/");
                                    if(paths.length>0){
                                        String catName = paths[paths.length - 1].split("_")[0];
                                        if(mPath.contains(catName)){
                                            if(!isValuCheck){
                                                scrollTOPos = singleFramesShortList.size()-1;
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
                for (int j = 0; j < BlendList.size(); j++) {
                    BlendBean blendL = (BlendBean) BlendList.get(j);

                    if (CloudDatabase.getFirebase().getMainFramePath() != null) {
                        if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
                            int c = Integer.parseInt(blendL.getCatCount());

                            String isPort = blendL.getCatOrie();
                            if (isPort.equals("portrait")) {
                                for (int i = c; i >= 1; i--) {
                                    String mPath = CloudDatabase.getFirebase().getMainFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
                                    String sPath = CloudDatabase.getFirebase().getThumbFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";
                                    occasionFramesShortListThumb.add(sPath);
                                    occasionFramesShortList.add(mPath);

                                }


                            }


                        }
                    }

                }

            }

        }

        AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "screen_view_frames_edit", null);

        framesText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("framesText", getScreenName());
                openFrames();
                AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "button_click_edit_frames", null);

            }
        });
        addPic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("addPic", getScreenName());
                AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "photo_source_selected_edit_camera", null);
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

        text.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("text", getScreenName());
                // reoveStickerBorders();
                //openAlertDialog();
                // addTextLayout.setVisibility(View.VISIBLE);
                // openAlertDialognew();
                //blend_layout.setVisibility(View.GONE);

                // water_mark.setVisibility(View.INVISIBLE);
        /*Bundle bundle2 = new Bundle();
        bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "SavedImages");
        if (mFirebaseAnalytics != null) {
            mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
        }*/
                //reoveStickerBorders();
                // frameLay.setDrawingCacheEnabled(true);
               /* if (selcBitmap == null) {
                    Toast.makeText(OccationEdit.this, "Add Image", LENGTH_SHORT).show();
                } else {

                    AsyncTask.execute(new Runnable() {
                        @Override
                        public void run() {
                            startActivityForResult(new Intent(OccationEdit.this, PortraiteTextActivity.class),111);
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

                        }
                    });



                }*/
                AsyncTask.execute(new Runnable() {
                    @Override
                    public void run() {
                        startActivityForResult(new Intent(SinglePortFrameActivity.this, PortraiteTextActivity.class),111);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);

                    }
                });
                // frameLay.setDrawingCacheEnabled(false);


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

                mOutputScale = calculateOutputScaleFactor(bgLayout.getWidth(), bgLayout.getHeight());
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
                    SinglePortFrameActivity.this.bgLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    SinglePortFrameActivity.this.bgLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        });

        saveImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*AnalyticsHelper.trackClick("next", getScreenName());
                AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "button_click_edit_next", null);
                Bitmap bitmap=createOutputImage();
                CommonMethods.getInstance().setCommonBitmapNature(bitmap);
                Intent intent=new Intent(SinglePortFrameActivity.this,PortraitFrameEditActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);*/

                AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "SaveImageButtonClicked", null);
                AnalyticsHelper.trackClick("save", getScreenName());
                withoutMark();
            }
        });
    }

    private void changeImgWithDouble() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.activity_odoubletap);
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

        // prepareList(singleFramesShortList_thumb, singleFramesShortList, 1101);
        prepareList(occasionFramesShortListThumb, occasionFramesShortList, 1201);


    }

    private void prepareList(ArrayList thumb, ArrayList list, int code) {


        edit_recycle.setHasFixedSize(true);

        LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        OccasionItemAdapter framesAdapter = new OccasionItemAdapter(SinglePortFrameActivity.this, thumb, list, code);

//            edit_recycle.setLayoutManager(linearVertical);
        edit_recycle.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        edit_recycle.setItemAnimator(new DefaultItemAnimator());
        edit_recycle.setAdapter(framesAdapter);
        edit_recycle.setVisibility(View.VISIBLE);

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

            // photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(calculateThumbnailSize[0], calculateThumbnailSize[1]);
            //layoutParams.addRule(13);
            // this.l2.removeAllViews();
            this.bgLayout.removeAllViews();
            this.bgLayout.addView(this.mPhotoLayout,layoutParams);
        }

    }

    public void setBitmapfromAdapter(int position){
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

                // photoLayout2.build(calculateThumbnailSize[0], calculateThumbnailSize[1], this.mOutputScale);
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
        return this.bgLayout.getWidth();
    }

    private int getPhotoViewHeight() {
        return this.bgLayout.getHeight();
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
            /*dialog_new.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
            dialog_new.setCancelable(true);
            dialog_new.setContentView(R.layout.select_image_layout);
            RelativeLayout galleryImage = dialog_new.findViewById(R.id.select_gallery);
            RelativeLayout cameraImage = dialog_new.findViewById(R.id.select_camera);*/
                dialog_new.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
                dialog_new.setCancelable(true);
                dialog_new.setContentView(R.layout.select_image_portraite);
                RelativeLayout galleryImage = dialog_new.findViewById(R.id.select_gallery_port);
                RelativeLayout cameraImage = dialog_new.findViewById(R.id.select_camera_port);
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

                        if (ContextCompat.checkSelfPermission(SinglePortFrameActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                            ActivityCompat.requestPermissions(SinglePortFrameActivity.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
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
        AlertDialog.Builder dialog = new AlertDialog.Builder(SinglePortFrameActivity.this);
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
        if (ContextCompat.checkSelfPermission(SinglePortFrameActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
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
                Uri photoURI = FileProvider.getUriForFile(SinglePortFrameActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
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

    private void withoutMark() {
        //water_mark.setVisibility(View.INVISIBLE);
        /*Bundle bundle2 = new Bundle();
        bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "SavedImages");
        if (mFirebaseAnalytics != null) {
            mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
        }*/
        // reoveStickerBorders();
        frameLayout.setDrawingCacheEnabled(true);
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(SinglePortFrameActivity.this);
        builder.setCancelable(false);
        final View customLayout = getLayoutInflater().inflate(R.layout.saving_card, null);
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

                if (SinglePortFrameActivity.this.saveImageToSDCard(b)) {
                    if (dialog_save!=null){

                        if (dialog_save.isShowing() && !((Activity) SinglePortFrameActivity.this).isFinishing()){
                            dialog_save.dismiss();
                        }

                    }

                    startActivity(new Intent(SinglePortFrameActivity.this, ShareFrame.class)
                            .putExtra("fromScreen", "Occasion")
                            .putExtra("fromScreenLog", "SinglePortFrame")
                            .putExtra("SAVED_IMG", savedImage));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    finish();
                    Toast.makeText(SinglePortFrameActivity.this, getResources().getString(R.string.saved_succesfully_album), LENGTH_SHORT).show();
                }
                else {
                    if (dialog_save!=null){

                        if (dialog_save.isShowing() && !((Activity) SinglePortFrameActivity.this).isFinishing()){
                            dialog_save.dismiss();
                        }

                    }
                }



            }
        }, 1000);
        frameLayout.setDrawingCacheEnabled(false);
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
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/micross.ttf");
            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        } else if (app_lang.equals("te")) {

            // type_1 = Typeface.createFromAsset(getAssets(), "fonts/suravaram.ttf");
            // type_2 = Typeface.createFromAsset(getAssets(), "fonts/gidugu.ttf");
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
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/micross.ttf");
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
//            type_12 = Typeface.createFromAsset(getAssets(), "fonts/micross.ttf");
            type_8 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Bold.otf");
            type_9 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCond.otf");
            type_10 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-BoldCondItalic.otf");
            type_11 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Cond.otf");
            type_12 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-CondItalic.otf");
            type_13 = Typeface.createFromAsset(getAssets(), "fonts/NuevaStd-Italic.otf");

        }


    }

    private void addStickerView(String text, int currentColor, Typeface selectedType) {

        if (text!=null && selectedType!=null && shadowValue!=-1 && currentColor!=-1){
            textViewStikcers = new TextView(SinglePortFrameActivity.this);
            textViewStikcers.setText(text);
            textViewStikcers.setTextSize(40);
            textViewStikcers.setPadding(10, 10, 10, 10);
            textViewStikcers.setGravity(Gravity.CENTER);
            textViewStikcers.setTextColor(currentColor);
            textViewStikcers.setTypeface(selectedType);
            textViewStikcers.setShadowLayer(1, shadowValue, shadowValue, Color.BLACK);

           /* RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            params.addRule(RelativeLayout.CENTER_IN_PARENT);
            params.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(params);
            frameLay.addView(textViewStikcers);*/
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT);
            layoutParams.gravity = Gravity.CENTER;
            layoutParams.setMargins(20, 20, 20, 20);
            textViewStikcers.setLayoutParams(layoutParams);
            frameLayout.addView(textViewStikcers);


                          /*  Log.d(TAG, "onCreate checkValueText: " + GettersSetters.getInstance().isStickerZoom());
                            Log.d(TAG, "onCreate isUserImageZoomText: " + GettersSetters.getInstance().isUserImageZoom());
                            Log.d(TAG, "onCreate isTextText " + GettersSetters.getInstance().isTextZoom());*/

            MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(SinglePortFrameActivity.this, textViewStikcers, textViewStikcers,currentColor);
            textViewStikcers.setOnTouchListener(multiTouchListener2view);
        }



      /*  final StickerView stickerView = new StickerView(this);
        StringBuilder sb = new StringBuilder(text);
        int i = 0;
        while ((i = sb.indexOf(" ", i + 20)) != -1) {
            //Log.d("whatisssss", String.valueOf(i));
            sb.replace(i, i + 1, "\n");
        }
        text = sb.toString();
      //  Log.d("whatisssss", text);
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
        Intent intent =new Intent(SinglePortFrameActivity.this,PortraiteTextActivity.class);
        intent.putExtra("textedit",initialText);
        startActivityForResult(intent,112);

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
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name) + " occasion");
//                    File viewerFile = new File(sdCardFile, getString(R.string.app_name));
                    viewerFile.mkdirs();
                    int i = 0;
                    while (true) {
                        if (i >= Integer.MAX_VALUE) {
                            break;
                        }
                        this.imageFile = new File(viewerFile, "occasion" + String.format("%d.png", System.currentTimeMillis()));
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

//                            MediaScannerConnection.scanFile(OccationEdit.this, new String[]{outputPath}, new String[]{mimeType}, null);

                            break;
                        }
                        i++;
                    }
                    saveImageToGallery(this, this.imageFile);
                    FileOutputStream fileStream = new FileOutputStream(this.imageFile);
                    b.compress(Bitmap.CompressFormat.JPEG, 70, fileStream);
                    fileStream.close();
                    // saveImageToGallery(this, this.imageFile);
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
    @Override
    protected void onRestart() {
        super.onRestart();
        app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");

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
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        AnalyticsLogger.logEvent(SinglePortFrameActivity.this, "SinglePortFrameActivitySystemBackClicked", null);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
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