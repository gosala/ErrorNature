package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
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
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.media.MediaScannerConnection;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.MediaStore;
import android.provider.MediaStore.Images.Media;
import android.text.Editable;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.firebase.analytics.FirebaseAnalytics;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.LandscapeTextActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.PortraiteTextActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.SingleFrameActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.interfaces.EditTextportandland;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.multitouchts.MultiTouchListener2;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


import yuku.ambilwarna.AmbilWarnaDialog;
import yuku.ambilwarna.BuildConfig;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.widget.Toast.LENGTH_SHORT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods.returnElevenPath;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.localCordinates;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

public class EditScreen extends BaseActivity {
    private static final int PERMISSION_REQUEST_CODE = 200;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int PERMISSION__STORAGE_REQUEST_CODE = 200;
    private static final int CAMERA_REQUEST = 1888;
    public static EditScreen eds;
    /* access modifiers changed from: private */
    public static int RESULT_LOAD_IMAGE = 1;
    public static Uri imageUri;
    static ArrayList<Object> singleFramesShortList = new ArrayList<>();
    static ArrayList<Object> singleFramesShortList_thumb = new ArrayList<>();
    static ArrayList<Object> occasionShortList = new ArrayList<>();

    static ArrayList<Object> stickersShortList = new ArrayList<>();
    static ArrayList<Object> bordersShortList = new ArrayList<>();
    static ArrayList<Object> bordersShortList1 = new ArrayList<>();
    static ArrayList<Object> filtersShortList = new ArrayList<>();
    static ArrayList<Object> doubleFramesShortList = new ArrayList<>();
    static ArrayList<Object> doubleFramesShortListThumb = new ArrayList<>();
    static ArrayList<Object> tripleFramesShortList = new ArrayList<>();
    static ArrayList<Object> greetingFramesShortList = new ArrayList<>();
    static ArrayList<Object> greetingFramesShortListThumb = new ArrayList<>();
    /* access modifiers changed from: private */
    public File imageFile;
    Locale myLocale;
    SeekBar outerTrans, opacitybar;
    //    boolean styleBitmpa, opacityBitmap;
//    Bitmap originalBitmap, effectBitmap;
    Bitmap filterBitMap;
    LinearLayout l1, l2, blend_layout;
    TextView linearOne, linearTwo;
    String posName, fromMain;
    int pos;
    String savedImage;
    LinearLayout frame;
    FrameLayout frameLay, border_linear, transpAdd;
    RecyclerView edit_recycle;
    Typeface type_1, type_2, type_3, type_4, type_5, type_6, type_7, type_8, type_9, type_10, type_11, type_12,
            type_13, type_14, type_15, type_16, type_17, type_18, type_19, type_20, type_21, type_22, selectedType;
    SandboxView imag2;
    SandboxView selSandbox;
    SandboxView global;
    int MIN = 10;
    int MAX = 160;
    int STEP = 5;
    int shadowValue = 0;
    String app_lang, phone_lang;
    private int frameType = 0;
    private TextView frames, stickers, borders, filters, text, add_pic, album, blend, save, share, eraser;
    private String[] types, types_hi, types_te;
    private int currentColor = Color.parseColor("#00ff00");
    //    Views
    private StickerView mCurrentView;
    private ArrayList<View> mViews;
    private BubbleTextView mCurrentEditTextView;
    private AlertDialog dialog;
    private Dialog dialog_new;
    private boolean isOutSide = false;
    androidx.appcompat.app.AlertDialog alertDialog;
    androidx.appcompat.app.AlertDialog.Builder alertDialogBuilder;
    RewardedAd mRewardedVideoAd;
    private static boolean canRewarded = false;
    private static boolean rewardVideoComplete = false;
    TextView water_mark;
    String occNamed = "";
    private PhotoData photoData;
    //    private MLImageSegmentationAnalyzer analyzer;
    Bitmap selcBitmap;
    HandlerThread readThreadH;
    AlertDialog dialogPrepare;
    static int transPartX = 0;
    static int transPartY = 0;
    private boolean isOtertrance = true;
    FrameLayout toast_alpha;
    int scrollTOPos;
    ProgressDialog pDialog;
    androidx.appcompat.app.AlertDialog dialog_save;
    public TextView textViewStikcers;
    EditTextportandland listener;
    public  RelativeLayout delete_text_lay;

    public static PointF getTransparentCenter(Bitmap bitmap, Point viewSize) {
        List<Point> transparentPoints = new ArrayList<>();
        for (int i = 0; i < bitmap.getWidth(); i++) {
            for (int j = 0; j < bitmap.getHeight(); j++) {
                int pixel = bitmap.getPixel(i, j);
                if ((pixel & 0xff000000) == 0) {
                    //the point color is transparent
                    transparentPoints.add(new Point(i, j));
                }
            }
        }
        int totalX = 0;
        int totalY = 0;
        for (Point transparentPoint : transparentPoints) {
            totalX += transparentPoint.x;
            totalY += transparentPoint.y;
        }
        float centerX = (float) totalX / transparentPoints.size();
        float centerY = (float) totalY / transparentPoints.size();
        float x = viewSize.x * centerX / bitmap.getWidth();
        float y = viewSize.y * centerY / bitmap.getHeight();
        return new PointF(x, y);
    }

    private static final String SHOWCASE_ID_SINGLE_LAND = "single land";
    private static final String SHOWCASE_ID_BLEND_LAND = "blend land";
    private static final String SHOWCASE_ID_DOUBLE_LAND_ONE = "double land one";
    private static final String SHOWCASE_ID_DOUBLE_LAND_TWO = "double land two";
    String contentString2 = "You can select images \nby clicking on this.";

    public void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_frame);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        delete_text_lay = findViewById(R.id.delete_text_lay);
        photoData = new PhotoData(this);
        this.pDialog = new ProgressDialog(this);
        AnalyticsLogger.logEvent(EditScreen.this, "EditScreen", null);

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().loadInterstitialAd(EditScreen.this, getResources().getString(R.string.result_inter_high), getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                }
            }
        }

        if (CloudDatabase.getFirebase().getOccasionName() != null) {
            if (!CloudDatabase.getFirebase().getOccasionName().equals("")) {
                occNamed = CloudDatabase.getFirebase().getOccasionName();
            }
        }
        app_lang = "";

        toast_alpha = findViewById(R.id.toast_alpha);
        toast_alpha.setVisibility(View.GONE);
        onInit();

        eds = this;
        alertDialogBuilder = new androidx.appcompat.app.AlertDialog.Builder(this);
        alertDialog = alertDialogBuilder.create();
        dialog_new = new Dialog(this);

        edit_recycle.setVisibility(View.GONE);
        blend_layout.setVisibility(View.GONE);
        this.global = imag2;

        selcBitmap = EraseImage.getDataInstance().getPicKImage();
        assignBitmap(selcBitmap);
       // frames.performClick();

        /*if (global != null) {
            if (global.getBitmap() != null) {
                editImgAler();
            } else {
                showDialog(imag2);
            }
        } else {
            showDialog(imag2);
        }*/


    }

    void onInit() {
        mViews = new ArrayList<>();

        types = new String[]{"earwig factory", "action jackson", "barbatrick", "if", "BrushScriptStd",
                "FancyPantsNF", "Fiddums Family", "Fortunaschwein_complete", "FUNDR__", "HoboStd",
                "hotpizza", "NuevaStd-Bold", "NuevaStd-BoldCond", "NuevaStd-BoldCondItalic",
                "NuevaStd-Cond", "NuevaStd-CondItalic", "NuevaStd-Italic"};
        types_hi = new String[]{
                "font1", "font2", "himali", "ruchi", "samarkan", "vimale"
        };
        types_te = new String[]{"Gidugu", "Suravaram"};

        /*if (!checkCameraPermission()) {
            requestCameraPermission();
        }*/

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

        outerTrans = findViewById(R.id.outerTrans);
        add_pic = findViewById(R.id.add_pic);
        add_pic.setSelected(true);
        blend = findViewById(R.id.blend);
        blend.setSelected(true);
        filters = findViewById(R.id.filters);
        filters.setSelected(true);
        eraser = findViewById(R.id.eraser);
        eraser.setSelected(true);
        water_mark = findViewById(R.id.water_mark);

        add_pic.setText(R.string.add);
        blend.setText(R.string.blend);
        filters.setText(R.string.filters);
        blend_layout = findViewById(R.id.blend_layout);
        opacitybar = findViewById(R.id.opacitybar);
        border_linear = findViewById(R.id.border_linear);
        l1 = (LinearLayout) findViewById(R.id.imageLay1);
        linearOne = (TextView) findViewById(R.id.textt_imglay1);
        linearTwo = (TextView) findViewById(R.id.textt_imglay2);
        frame = findViewById(R.id.bg_frame);
        frameLay = (FrameLayout) findViewById(R.id.FrameLayout1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.bglay);
        l2 = (LinearLayout) findViewById(R.id.imageLay2);
        pos = 1;
        if (getIntent().hasExtra("POSITION")) {
            pos = getIntent().getIntExtra("POSITION", 1);
            posName = getIntent().getStringExtra("NAME");
            fromMain = getIntent().getStringExtra("fromFea");
        }

//        int pos = getIntent().getExtras().getInt(DBhelper.EMP_ID);
        SandboxView imag1 = new SandboxView(this, null, 0);
        imag1.setActivit(this);
        imag2 = new SandboxView(this, null, 0);
        imag2.setActivit(this);
//        l2.setBackground(getResources().getDrawable(R.drawable.right_half));

        if (getIntent().hasExtra("toon")) {
            if (getIntent().getStringExtra("toon").equals("true")) {
                fromFeatureMain = "SINGLE";
                SandboxChoosen.getDataInstance().setPicKImage(imag2);
                this.global = imag2;
            }
        }

        if (fromMain.toLowerCase().equals("single")) {
            if (posName != null) {
                if (posName.contains("https")) {
                    String[] paths = posName.split("/");
                    File mediaStorageDir = null;
                    mediaStorageDir = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                            + "/Files/" + fromMain + "/" + "back_" + paths[paths.length - 1]));
                    if (mediaStorageDir.exists()) {
                        Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                        BitmapDrawable background = new BitmapDrawable(myBitmap);
//                        l2.setBackgroundDrawable(background);
                    }
                }
            }
//            l1.setBackground(getResources().getDrawable(R.drawable.aapthi_frame44));
        } else if (fromMain.toLowerCase().equals("double")) {
            if (posName != null) {
                if (posName.contains("https")) {
                    String[] paths = posName.split("/");
                    File mediaStorageDirLeft = null;
                    File mediaStorageDirRight = null;
                    mediaStorageDirLeft = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                            + "/Files/" + fromMain + "/" + "left_" + paths[paths.length - 1]));
                    mediaStorageDirRight = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                            + "/Files/" + fromMain + "/" + "right_" + paths[paths.length - 1]));
                    if (mediaStorageDirLeft.exists()) {
                        Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDirLeft.getAbsolutePath());
                        BitmapDrawable background = new BitmapDrawable(myBitmap);
//                        l1.setBackgroundDrawable(background);
                    }
                    if (mediaStorageDirRight.exists()) {
                        Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDirRight.getAbsolutePath());
                        BitmapDrawable background = new BitmapDrawable(myBitmap);
//                        l2.setBackgroundDrawable(background);
                    }
                }
            }
        }
        l1.addView(imag1);
        l2.addView(imag2);

//        l1.setBackground(getResources().getDrawable(R.drawable.first_half));
        /*l2.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog(imag2);
            }
        });*/

        if (fromFeatureMain != null) {
            Bundle bundle = new Bundle();
            switch (fromFeatureMain) {
                case "SINGLE":
                    frameType = 1;
                    /*bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Single Position: " + pos + " URL: " + posName);
                    if (mFirebaseAnalytics != null) {
                        mFirebaseAnalytics.logEvent("Nature_Frames", bundle);
                    }*/
                    // [END image_view_event]
                    blend.setVisibility(View.GONE);



                    /*new MaterialShowcaseView.Builder(this)
                            .setTarget(add_pic)
                            .setDismissStyle(Typeface.defaultFromStyle(Typeface.ITALIC))
                            .setDismissTextColor(getResources().getColor(R.color.black))
                            .setContentText(contentString2)
                            .setMaskColour(getResources().getColor(R.color.demo_color))
                            .withCircleShape()
                            .setDismissOnTouch(true)
                            .singleUse(SHOWCASE_ID_SINGLE_LAND)
                            .show();*/

                    break;
                case "BLEND":
                    Log.d("check","blend_or_not");
                    frameType = 2;
                    l1.setVisibility(View.GONE);
                    imag1.setVisibility(View.GONE);
                    imag2.setVisibility(View.GONE);
                    filters.setVisibility(View.GONE);
                    blend.setVisibility(View.VISIBLE);
                    frame.setOnClickListener(new OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            blend_layout.setVisibility(View.GONE);
                            if (frameType == 2) {
                                reoveStickerBorders();
                            }
                        }
                    });
                    blend.setOnClickListener(new OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            AnalyticsHelper.trackClick("blend", getScreenName());
                            reoveStickerBorders();
                            if (blend_layout.getVisibility() == View.VISIBLE) {
                                blend_layout.setVisibility(View.GONE);
                            } else {
                                blend_layout.setVisibility(View.VISIBLE);
                            }
                        }
                    });

                    /*new MaterialShowcaseView.Builder(this)
                            .setTarget(add_pic)
                            .setDismissStyle(Typeface.defaultFromStyle(Typeface.ITALIC))
                            .setDismissTextColor(getResources().getColor(R.color.black))
                            .setContentText(contentString2)
                            .setMaskColour(getResources().getColor(R.color.demo_color))
                            .withCircleShape()
                            .setDismissOnTouch(true)
                            .singleUse(SHOWCASE_ID_BLEND_LAND)
                            .show();*/

                    /*Bundle bundle1 = new Bundle();
                    bundle1.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Blend Position: " + pos + " URL: " + posName);
                    if (mFirebaseAnalytics != null) {
                        mFirebaseAnalytics.logEvent("Nature_Frames", bundle1);
                    }*/
                    break;
                case "DOUBLE":
                    frameType = 3;
                    l1.setVisibility(View.VISIBLE);
                    blend.setVisibility(View.GONE);
                    add_pic.setVisibility(View.GONE);

                    if (!CommonMethods.getInstance().isDoublefirsttime(EditScreen.this)) {

                        /*LayoutInflater inflater = getLayoutInflater();
                        View alertView = inflater.inflate(R.layout.transparent_dialog, null);

                        Dialog dialogTr = new androidx.appcompat.app.AlertDialog.Builder(this)
                                .setView(alertView)
                                .create();
                        dialogTr.getWindow().setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.white_transperent)));
                        dialogTr.show();
                        dialogTr.setCancelable(false);
                        final Button cancelButt = alertView.findViewById(R.id.cancel);
                        cancelButt.setOnClickListener(new OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                dialogTr.dismiss();
                            }
                        });*/
                        /*CommonMethods.getInstance().doubleFirst(EditScreen.this);
                        linearTwo.setVisibility(View.VISIBLE);
                        linearOne.setVisibility(View.VISIBLE);

                        ShowcaseConfig config = new ShowcaseConfig();
                        config.setDelay(500); // half second between each showcase view



                        MaterialShowcaseSequence sequence = new MaterialShowcaseSequence(this, SHOWCASE_ID_DOUBLE_LAND_ONE);
                        sequence.singleUse(SHOWCASE_ID_DOUBLE_LAND_ONE);


                        sequence.setConfig(config);

                        sequence.addSequenceItem(linearOne,
                                contentString2, "GOT IT");
                        sequence.setOnItemDismissedListener(new MaterialShowcaseSequence.OnSequenceItemDismissedListener() {
                            @Override
                            public void onDismiss(MaterialShowcaseView itemView, int position) {
                                linearOne.setVisibility(View.GONE);
                            }
                        });

                        sequence.addSequenceItem(linearTwo,
                                contentString2, "GOT IT");

                        sequence.setOnItemDismissedListener(new MaterialShowcaseSequence.OnSequenceItemDismissedListener() {
                            @Override
                            public void onDismiss(MaterialShowcaseView itemView, int position) {
                                linearTwo.setVisibility(View.GONE);
                            }
                        });

                        sequence.start();*/

                    }


//            Toast.makeText(this, "Double click on image to change", LENGTH_SHORT).show();


                    /*Bundle bundle2 = new Bundle();
                    bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "Double Position: " + pos + " URL: " + posName);
                    if (mFirebaseAnalytics != null) {
                        mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
                    }*/
                    break;

                default:
                    blend.setVisibility(View.GONE);
                    break;
            }
        } else {
            finish();
            Toast.makeText(EditScreen.this, getResources().getString(R.string.try_again), LENGTH_SHORT).show();
        }
//        frame.setBackgroundResource(UtilMy.imageIDs[pos].intValue());
        if (posName != null) {
            if (posName.contains("https")) {
                String[] paths = posName.split("/");
                File mediaStorageDir = null;
                mediaStorageDir = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                        + "/Files/" + fromMain + "/" + paths[paths.length - 1]));
                Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
                BitmapDrawable background = new BitmapDrawable(myBitmap);
                frame.setBackgroundDrawable(background);
                if (fromMain.toLowerCase().equals("single")) {
                    AsyncTask.execute(new Runnable() {
                        @Override
                        public void run() {
                            List<Point> transparentPoints = new ArrayList<>();
                            if (myBitmap != null) {
                                for (int i = 0; i < myBitmap.getWidth(); i++) {
                                    for (int j = 0; j < myBitmap.getHeight(); j++) {
                                        int pixel = myBitmap.getPixel(i, j);
                                        if ((pixel & 0xff000000) == 0) {
                                            //the point color is transparent
                                            transparentPoints.add(new Point(i, j));
                                        }
                                    }
                                }
                                if (transparentPoints.size() > 100) {
                                    int halfSize = transparentPoints.size() / 2;
                                    transPartX = transparentPoints.get(halfSize).x;
                                    transPartY = transparentPoints.get(halfSize).y;
                                }
                            }
                        }
                    });
                } else if (fromMain.toLowerCase().equals("double")) {
                    transPartX = 1;
                    transPartY = 1;
                }

            } else {
                if (!posName.equals("")) {

                    Resources resources = EditScreen.this.getResources();
                    int resourceId = resources.getIdentifier(posName, "drawable",
                            EditScreen.this.getPackageName());
                    if (Objects.requireNonNull(getResources()).getIdentifier(posName, "drawable", getPackageName()) > 0) {
                        if (resourceId > 0) {
                            Drawable drawable = resources.getDrawable(resourceId);
                            frame.setBackground(drawable);
                           // Bitmap largeIcon = BitmapFactory.decodeResource(getResources(), R.drawable.single_1);
                        }
                    }

//                    Drawable drawable = Objects.requireNonNull(getResources()).getDrawable(Objects.requireNonNull(getResources()).getIdentifier(posName, "drawable", getPackageName()));

                }
                if (posName.contains("aapthi_blend")) {
//                    add_pic.setVisibility(View.GONE);
                }
            }

        }

        opacitybar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int opacity = 100; // from 0 to 255

            @Override
            public void onProgressChanged(SeekBar seekBar, int progresValue, boolean fromUser) {
                changeOPacity(progresValue);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });

        outerTrans.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
//                myMethod(250);
                if (isOtertrance) {
                    myMethod(i);
                    System.out.println("https: " + "DON3");
//                    System.out.println("Surendra"+i);
                }


            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                System.out.println(seekBar);
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                System.out.println(seekBar);
            }
        });

        (findViewById(R.id.whatsapp)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {

                frameLay.setDrawingCacheEnabled(true);
                Bitmap save = frameLay.getDrawingCache();
                String imgPath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ?
                        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath()
                        : Environment.getExternalStorageDirectory().toString();
                File sdCardFile = new File(imgPath);
//                File sdCardFile = Environment.getExternalStorageDirectory();
                if (sdCardFile.canWrite()) {
                    File viewerFile = new File(sdCardFile, getString(R.string.app_name));
                    viewerFile.mkdirs();
                    EditScreen.this.imageFile = new File(viewerFile, "" + getString(R.string.app_name) + ".png");
                    if (EditScreen.this.imageFile.exists()) {
                        EditScreen.this.imageFile.delete();
                    }
                    try {
                        EditScreen.this.imageFile.createNewFile();
                        FileOutputStream fileStream = new FileOutputStream(EditScreen.this.imageFile);
                        save.compress(CompressFormat.PNG, 100, fileStream);
                        fileStream.close();
                        Intent i = new Intent("android.intent.action.SEND");
                        i.setType("image/*");
                        String sAux = "" + getString(R.string.app_name) + ": \n";
                        sAux = sAux + "https://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName();
                        i.putExtra(Intent.EXTRA_TEXT, sAux);


                        Uri uri = FileProvider.getUriForFile(EditScreen.this, BuildConfig.APPLICATION_ID + ".provider", EditScreen.this.imageFile);

                        i.putExtra("android.intent.extra.STREAM", uri);
//                        i.putExtra("android.intent.extra.STREAM", Uri.fromFile(EditScreen.this.imageFile));


                        EditScreen.this.startActivity(Intent.createChooser(i, EditScreen.this.getString(R.string.share).toString())); //Sareap
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                frameLay.setDrawingCacheEnabled(false);
            }
        });

        (findViewById(R.id.save)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                AnalyticsHelper.trackClick("save", getScreenName());

//                l1.setBackgroundColor(Color.parseColor("#FFFFFF"));
//                l2.setBackgroundColor(Color.parseColor("#FFFFFF"));

                /*if (CloudDatabase.getFirebase().getEnableWatermarkReward() != null) {
                    if (!CloudDatabase.getFirebase().getEnableWatermarkReward().equals("")) {
                        if (CloudDatabase.getFirebase().getEnableWatermarkReward().equals("true")) {
                            showWaterMarkDialog();
                        } else {
                        }
                    }
                }*/
                AnalyticsLogger.logEvent(EditScreen.this, "button_click_edit_save", null);

                withoutMark();


            }
        });

        frameLay.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "framelayout_clicked");
                bundle.putString("Activity", "EditscreenEdit");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("framelayout_clicked_landscape", bundle);
                }
                reoveStickerBorders();
            }
        });
        add_pic.setOnClickListener(new OnClickListener() {

            @Override
            public void onClick(View view) {

                AnalyticsHelper.trackClick("add_pic", getScreenName());

                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "addpick_clicked");
                bundle.putString("Activity", "EditscreenEdit");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("addpick_clicked_landscape", bundle);
                }

                edit_recycle.setVisibility(View.GONE);
                blend_layout.setVisibility(View.GONE);
                if (global != null) {
                    if (global.getBitmap() != null) {
                        editImgAler();
                    } else {
                        showDialog(imag2);
                    }
                } else {
                    showDialog(imag2);
                }


            }
        });
        album = findViewById(R.id.album);
        album.setSelected(true);
        album.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "album_clicked");
                bundle.putString("Activity", "EditscreenEdit");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("album_clicked_landscape", bundle);
                }
                startActivity(new Intent(EditScreen.this, AlbumActivity.class));
//                getAllCreations();
            }
        });

        edit_recycle = findViewById(R.id.edit_recycle);
        frames = findViewById(R.id.frames);
        frames.setSelected(true);
        stickers = findViewById(R.id.stickers);
        stickers.setSelected(true);
        borders = findViewById(R.id.border);
        borders.setSelected(true);
        text = findViewById(R.id.text_style);
        text.setSelected(true);
        frames.setText(R.string.frames);
        stickers.setText(R.string.stickers);
        borders.setText(R.string.border);
        text.setText(R.string.text);

        save = findViewById(R.id.save);
        save.setText(R.string.save);
        save.setSelected(true);

        share = findViewById(R.id.whatsapp);
        share.setSelected(true);
        share.setText(R.string.share);

        album = findViewById(R.id.album);
        album.setSelected(true);
        album.setText(R.string.album);

        preparData();

        if (CloudDatabase.getFirebase()!=null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(EditScreen.this, "album", getResources().getString(R.string.common_n));
            }
        }

        frames.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("frames", getScreenName());
                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "frames_clicked");
                bundle.putString("Activity", "EditscreenEdit");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("frames_clicked_landscape", bundle);
                }
                reoveStickerBorders();
                openFrames();
                blend_layout.setVisibility(View.GONE);

            }
        });

        stickers.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("stickers", getScreenName());

                AnalyticsLogger.logEvent(EditScreen.this, "button_click_add_sticker", null);
                reoveStickerBorders();
                openStickers();
                blend_layout.setVisibility(View.GONE);

            }
        });

        borders.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("borders", getScreenName());
                AnalyticsLogger.logEvent(EditScreen.this, "button_click_add_border", null);

                reoveStickerBorders();
                openBorders();
                blend_layout.setVisibility(View.GONE);

            }
        });
        filters.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {

                reoveStickerBorders();
                openFilter();
                blend_layout.setVisibility(View.GONE);

            }
        });

        text.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("text", getScreenName());
                // reoveStickerBorders();
                // openAlertDialog();
                // blend_layout.setVisibility(View.GONE);
//               startActivity(new Intent(EditScreen.this, TextSettingsActivity.class));

                Bundle bundle = new Bundle();
                bundle.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "addtext_clicked");
                bundle.putString("Activity", "EditscreenEdit");
                if (mFirebaseAnalytics != null){
                    mFirebaseAnalytics.logEvent("addtext_clicked_lanscape", bundle);
                }


                water_mark.setVisibility(View.INVISIBLE);
        /*Bundle bundle2 = new Bundle();
        bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "SavedImages");
        if (mFirebaseAnalytics != null) {
            mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
        }*/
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
                        startActivityForResult(new Intent(EditScreen.this, LandscapeTextActivity.class),111);
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                    }
                });


            }
        });
        /*eraser.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                if (EraseImage.getDataInstance() != null) {
                    if (EraseImage.getDataInstance().getPicKImage() != null) {
                        startActivityForResult(new Intent(EditScreen.this, ImageEdit.class), 102);
                    }
                }
            }
        });*/


        if (getIntent().hasExtra("toon")) {
            if(getIntent().getStringExtra("toon").equals("true")){
                if(EraseImage.getDataInstance().getPicKImage()!=null){
                    selcBitmap = EraseImage.getDataInstance().getPicKImage();
                    assignBitmap(selcBitmap);
                    frames.performClick();
                }
            }
        }



    }

    private void showWaterMarkDialog() {
        final Dialog dialog = new Dialog(EditScreen.this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.save_mark);

        TextView markImg = dialog.findViewById(R.id.mark);
        TextView noMarkImg = dialog.findViewById(R.id.nomark);
        noMarkImg.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                startRewardVideoAd();
                dialog.dismiss();
            }
        });
        markImg.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                withMark();
            }
        });

        dialog.show();
    }

    public static EditScreen getInstance() {
        return eds;
    }

    public void changeOpacityofFrame() {
        frame.setAlpha(1);
        toast_alpha.setVisibility(View.GONE);
    }

    private void withMark() {
        water_mark.setVisibility(View.VISIBLE);
        reoveStickerBorders();
        frameLay.setDrawingCacheEnabled(true);

        if (selcBitmap == null) {
            Toast.makeText(EditScreen.this, getResources().getString(R.string.add_image), LENGTH_SHORT).show();
        } else {
          /*  pDialog.setMessage("Please wait...");
            pDialog.show();
            pDialog.setCancelable(false);
            if (EditScreen.this.saveImageToSDCard(frameLay.getDrawingCache())) {
                startActivity(new Intent(EditScreen.this, ShareFrame.class)
                        .putExtra("SAVED_IMG", savedImage));
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
                Toast.makeText(EditScreen.this, "Saved successfully in Album", LENGTH_SHORT).show();
            }*/
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(EditScreen.this);
            builder.setCancelable(false);
            final View customLayout = getLayoutInflater().inflate(R.layout.saving_card_port, null);
            builder.setView(customLayout);
            dialog_save = builder.create();
            dialog_save.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog_save.show();


            Bitmap b = Bitmap.createBitmap(frameLay.getDrawingCache());

            HandlerThread readThreadH = new HandlerThread("");
            readThreadH.start();
            Handler myHandler = new Handler(readThreadH.getLooper());

            myHandler.postDelayed(new Runnable() {
                @Override
                public void run() {

                    if (EditScreen.this.saveImageToSDCard(b)) {
                        if (dialog_save!=null){

                            if (dialog_save.isShowing() && !((Activity) EditScreen.this).isFinishing()){
                                dialog_save.dismiss();
                            }

                        }
                        startActivity(new Intent(EditScreen.this, ShareFrame.class)
                                .putExtra("SAVED_IMG", savedImage));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();
                        Toast.makeText(EditScreen.this, getResources().getString(R.string.saved_succesfully_album), LENGTH_SHORT).show();
                    }
                    else {
                        if (dialog_save!=null){

                            if (dialog_save.isShowing() && !((Activity) EditScreen.this).isFinishing()){
                                dialog_save.dismiss();
                            }

                        }
                    }



                }
            }, 1000);


        }
        frameLay.setDrawingCacheEnabled(false);
    }


    private void startRewardVideoAd() {


        /*if (CloudDatabase.getFirebase()!=null){
            if (CloudDatabase.getFirebase().getAdReward()!=null){
                if (!CloudDatabase.getFirebase().getAdReward().equals("")){
                    alertDialog.setMessage("please wait..until Ad is load...");
                    alertDialog.setCancelable(false);
                    alertDialog.setIcon(R.drawable.icon);
                    alertDialog.show();
                    if (mRewardedVideoAd == null) {
                        AdRequest adRequest = new AdRequest.Builder().build();
                        RewardedAd.load(
                                EditScreen.this,
                                CloudDatabase.getFirebase().getAdReward(),
                                adRequest,
                                new RewardedAdLoadCallback() {
                                    @Override
                                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                        mRewardedVideoAd = null;
                                        if (alertDialog != null) {
                                            if (alertDialog.isShowing() && !isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                        }
                                    }

                                    @Override
                                    public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                                        if (alertDialog != null) {
                                            if (alertDialog.isShowing() && !isFinishing()) {
                                                alertDialog.dismiss();
                                            }
                                        }
                                        mRewardedVideoAd = rewardedAd;
                                        showRewardedVideo();
                                    }
                                });
                    }
                }
            }

        }*/


    }

    /*private void showRewardedVideo() {
        if (mRewardedVideoAd == null) {
            Log.d("TAG", "The rewarded ad wasn't ready yet.");
            return;
        }

        mRewardedVideoAd.setFullScreenContentCallback(
                new FullScreenContentCallback() {
                    @Override
                    public void onAdShowedFullScreenContent() {
                    }

                    @Override
                    public void onAdFailedToShowFullScreenContent(AdError adError) {
                        mRewardedVideoAd = null;
                    }

                    @Override
                    public void onAdDismissedFullScreenContent() {
                        if (rewardVideoComplete && canRewarded) {
                        } else {
                            rewardVideoComplete = false;
                            canRewarded = false;
                        }
                        mRewardedVideoAd = null;
                    }
                });
        mRewardedVideoAd.show(
                EditScreen.this,
                new OnUserEarnedRewardListener() {
                    @Override
                    public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                        canRewarded = true;
                        rewardVideoComplete = true;
                    }
                });
    }*/

    public void withoutMark() {
        water_mark.setVisibility(View.INVISIBLE);
        /*Bundle bundle2 = new Bundle();
        bundle2.putString(FirebaseAnalytics.Param.CONTENT_TYPE, "SavedImages");
        if (mFirebaseAnalytics != null) {
            mFirebaseAnalytics.logEvent("Nature_Frames", bundle2);
        }*/
        reoveStickerBorders();
        frameLay.setDrawingCacheEnabled(true);

        if (selcBitmap == null) {
            Toast.makeText(EditScreen.this, getResources().getString(R.string.add_image), LENGTH_SHORT).show();
        } else {

            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(EditScreen.this);
            builder.setCancelable(false);
            final View customLayout = getLayoutInflater().inflate(R.layout.saving_card_port, null);
            builder.setView(customLayout);
            dialog_save = builder.create();
            dialog_save.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog_save.show();


            Bitmap b = Bitmap.createBitmap(frameLay.getDrawingCache());

            HandlerThread readThreadH = new HandlerThread("");
            readThreadH.start();
            Handler myHandler = new Handler(readThreadH.getLooper());

            myHandler.postDelayed(new Runnable() {
                @Override
                public void run() {

                    if (EditScreen.this.saveImageToSDCard(b)) {
                        if (dialog_save!=null){

                            if (dialog_save.isShowing() && !((Activity) EditScreen.this).isFinishing()){
                                dialog_save.dismiss();
                            }

                        }
                        startActivity(new Intent(EditScreen.this, ShareFrame.class)
                                .putExtra("SAVED_IMG", savedImage));
                        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        finish();
                        Toast.makeText(EditScreen.this, getResources().getString(R.string.saved_succesfully_album), LENGTH_SHORT).show();
                    }
                    else {
                        if (dialog_save!=null){

                            if (dialog_save.isShowing() && !((Activity) EditScreen.this).isFinishing()){
                                dialog_save.dismiss();
                            }

                        }
                    }



                }
            }, 1000);



        }
        frameLay.setDrawingCacheEnabled(false);
    }

    Bitmap CropBitmapTransparencyS(Bitmap sourceBitmap) {
        int minX = sourceBitmap.getWidth();
        int minY = sourceBitmap.getHeight();
        int maxX = -1;
        int maxY = -1;
        for (int y = 0; y < sourceBitmap.getHeight(); y++) {
            for (int x = 0; x < sourceBitmap.getWidth(); x++) {
                int alpha = (sourceBitmap.getPixel(x, y) >> 24) & 255;
                if (alpha > 0)   // pixel is not 100% transparent
                {
                    if (x < minX)
                        minX = x;
                    if (x > maxX)
                        maxX = x;
                    if (y < minY)
                        minY = y;
                    if (y > maxY)
                        maxY = y;
                }
            }
        }
        if ((maxX < minX) || (maxY < minY))
            return null; // Bitmap is entirely transparent

        // crop bitmap to non-transparent area and return:
        return Bitmap.createBitmap(sourceBitmap, minX, minY, (maxX - minX) + 1, (maxY - minY) + 1);
    }

    private void changeOPacity(int progresValue) {
        if (mCurrentView != null) {
            Bitmap newBitmap = null;
            mCurrentView.opacityBitmap = true;
            if (mCurrentView.styleBitmpa) {
                if (mCurrentView.effectBitmap!=null){
                    newBitmap = Bitmap.createBitmap(mCurrentView.effectBitmap.getWidth(), mCurrentView.effectBitmap.getHeight(), Config.ARGB_8888);
                    Canvas canvas = new Canvas(newBitmap);
                    Paint alphaPaint = new Paint();
                    alphaPaint.setAlpha(progresValue);
                    canvas.drawBitmap(mCurrentView.effectBitmap, 0, 0, alphaPaint);
                }

//                mCurrentView.effectBitmap = newBitmap;

            } else {
                if (mCurrentView.originalBitmap != null) {
                    newBitmap = Bitmap.createBitmap(mCurrentView.originalBitmap.getWidth(), mCurrentView.originalBitmap.getHeight(), Config.ARGB_8888);
                    Canvas canvas = new Canvas(newBitmap);
                    Paint alphaPaint = new Paint();
                    alphaPaint.setAlpha(progresValue);
                    canvas.drawBitmap(mCurrentView.originalBitmap, 0, 0, alphaPaint);
                    mCurrentView.effectBitmap = mCurrentView.originalBitmap;
                }
            }

//            bitmap.a(progresValue * 25);
            /*final Paint paint = new Paint();
            Canvas canvas = new Canvas(bitmap);

            paint.setAlpha(100);*/
//            canvas.drawRect(0, 0, bitmap.getWidth(), bitmap.getHeight(), paint);
//            canvas.drawBitmap(bitmap, 0, 0, paint);

            /*Bitmap transBmp = Bitmap.createBitmap(mCurrentView.getBitmap().getWidth(),
                    mCurrentView.getBitmap().getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(transBmp);
            final Paint paint = new Paint();
            paint.setAlpha((int) 0.5f);
            canvas.drawRect(0, 0, bitmap.getWidth(), bitmap.getHeight(), paint);*/
//            canvas.drawBitmap(mCurrentView.getBitmap(), 0, 0, paint);

            if (newBitmap != null) {
                mCurrentView.setBitmap(newBitmap, "blend");
            }

        }
    }

    private void editImgAler() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(R.string.change_msg);
        dialog.setTitle(R.string.require_change_image);
        dialog.setPositiveButton(R.string.ok,
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,
                                        int which) {
                        showDialog(imag2);

                    }
                });
        dialog.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        AlertDialog alertDialog = dialog.create();
        alertDialog.show();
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
        dialogButton.setOnClickListener(new OnClickListener() {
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

    private void preparData() {
        PhotoFilter photoFilter = new PhotoFilter();
        stickersShortList.clear();
        bordersShortList.clear();
        bordersShortList1.clear();
        filtersShortList.clear();
        singleFramesShortList.clear();
        singleFramesShortList_thumb.clear();
        occasionShortList.clear();
        doubleFramesShortList.clear();
        doubleFramesShortListThumb.clear();
        tripleFramesShortList.clear();
        greetingFramesShortList.clear();
        greetingFramesShortListThumb.clear();
        bordersShortList.add("border_empty");
        bordersShortList1.add("border_empty");
//        filtersShortList.add("filter_rj_0");
        for (int j = 1; j < 36; j++) {
            /*if (j <= 15) {
                filtersShortList.add("filter_rj_" + j);
            }*/
            stickersShortList.add("n_" + j);
            if (j <= 20) {
                bordersShortList.add("border_icon_" + j);
                bordersShortList1.add("border_" + j);
            }

            if (j <= 10) {
//                singleFramesShortList.add("single_" + j);
                tripleFramesShortList.add("triple_" + j);
//                greetingFramesShortList.add("greeting_frame_" + j);
            }
            if (j <= 20) {

//                doubleFramesShortList.add("double_" + j);
            }
            if (j <= 2) {
//                greetingFramesShortList.add("aapthi_blend_" + j);
            }
        }
        checkDownloadedFiles();

        createFonts();

    }

//    private void checkDownloadedFiles() {
//        boolean isValuCheck = false;
//        if (fromMain.toLowerCase().equals("single")) {
//
//            if (BlendList != null && BlendList.size() > 0) {
//                if (fromMain != null) {
//
//                    for (int j = 0; j < BlendList.size(); j++) {
//                        BlendBean blendL = (BlendBean) BlendList.get(j);
//
//                        if (CloudDatabase.getFirebase().getMainFramePath() != null) {
//                            if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
//                                int c = Integer.parseInt(blendL.getCatCount());
//
//                                String isPort = blendL.getCatOrie();
//                                if (!isPort.equals("portrait")) {
//                                    for (int i = c; i >= 1; i--) {
//                                        String mPath = CloudDatabase.getFirebase().getMainFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
//                                        String sPath = CloudDatabase.getFirebase().getThumbFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";
//                                        singleFramesShortList_thumb.add(sPath);
//                                        singleFramesShortList.add(mPath);
//
//                                        String[] paths = posName.split("/");
//                                        if(paths.length>0){
//                                            String catName = paths[paths.length - 1].split("_")[0];
//                                            if(mPath.contains(catName)){
//                                                if(!isValuCheck){
//                                                    scrollTOPos = singleFramesShortList.size()-1;
//                                                    isValuCheck = true;
//                                                }
//                                            }
//                                        }
//
//                                    }
//
//
//                                }
//
//
//                            }
//                        }
//
//                    }
//
//                }
//
//            }
//
//        } else if (fromMain.toLowerCase().equals("double")) {
//
//            if (BlendList != null && BlendList.size() > 0) {
//                if (fromMain != null) {
//
//                    for (int j = 0; j < BlendList.size(); j++) {
//                        BlendBean blendL = (BlendBean) BlendList.get(j);
//
//                        if (CloudDatabase.getFirebase().getMainFramePath() != null) {
//                            if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
//                                int c = Integer.parseInt(blendL.getCatCount());
//
//                                String isPort = blendL.getCatOrie();
//                                if (!isPort.equals("portrait")) {
//                                    for (int i = c; i >= 1; i--) {
//                                        String mPath = CloudDatabase.getFirebase().getMainFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
//                                        String sPath = CloudDatabase.getFirebase().getThumbFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";
//                                        doubleFramesShortListThumb.add(sPath);
//                                        doubleFramesShortList.add(mPath);
//
//                                    }
//
//
//                                }
//
//
//                            }
//                        }
//
//                    }
//
//                }
//
//            }
//
//        } else if (fromMain.toLowerCase().equals("blend")) {
//
//            if (BlendList != null && BlendList.size() > 0) {
//                if (fromMain != null) {
//
//                    for (int j = 0; j < BlendList.size(); j++) {
//                        BlendBean blendL = (BlendBean) BlendList.get(j);
//
//                        if (CloudDatabase.getFirebase().getMainFramePath() != null) {
//                            if (!CloudDatabase.getFirebase().getMainFramePath().equals("")) {
//                                int c = Integer.parseInt(blendL.getCatCount());
//
//                                String isPort = blendL.getCatOrie();
//                                if (!isPort.equals("portrait")) {
//                                    for (int i = c; i >= 1; i--) {
//                                        String mPath = CloudDatabase.getFirebase().getMainFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
//                                        String sPath = CloudDatabase.getFirebase().getThumbFramePath() + fromMain.toLowerCase() + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";
//                                        greetingFramesShortListThumb.add(sPath);
//                                        greetingFramesShortList.add(mPath);
//
//                                    }
//
//
//                                }
//
//
//                            }
//                        }
//
//                    }
//
//                }
//
//            }
//
//        }
//
//
//        File mediaStorageDir = null;
//
//        mediaStorageDir = new File(returnElevenPath(getApplicationContext().getPackageName()
//                + "/Files/" + fromMain.toLowerCase() + "/"));
//
//        if (mediaStorageDir.exists()) {
//            File[] files = mediaStorageDir.listFiles();
//            if (files != null) {
//                Log.d("Files", "Size: " + files.length);
//                for (File file : files) {
//                    Log.d("Files", "FileName:" + file.getName());
//                    if (fromMain.toLowerCase().equals("single") && !file.getName().contains("coffeef") && !file.getName().contains("love")) {
//                        if (!file.getName().contains("back_")) {
//                            // singleFramesShortList.add(file.getName());
//                        }
//                    } else if (fromMain.toLowerCase().equals("double")) {
//                        if (!file.getName().contains("left_") && !file.getName().contains("right_")) {
//                            // doubleFramesShortList.add(file.getName());
//                        }
//                    } else if (fromMain.toLowerCase().equals("blend") && !file.getName().contains("coffeef")) {
//                        //greetingFramesShortList.add(file.getName());
//                    }
//                    /*if(file.getName().contains("aapthi_frame")){
//                        singleFramesShortList.add(file.getName());
//                    }else if(file.getName().contains("aapthi_blend_")){
//                        greetingFramesShortList.add(file.getName());
//                    }
//                    else if(file.getName().contains(occNamed))
//                    {
//                            occasionShortList.add(file.getName());
//                    }*/
//                }
//            }
//        }
//    }
private void checkDownloadedFiles() {
    ExecutorService executor = Executors.newSingleThreadExecutor();
    Handler mainHandler = new Handler(Looper.getMainLooper());

    executor.execute(() -> {
        boolean isValuCheck = false;
        int tempScrollToPos = 0;

        if (BlendList != null && BlendList.size() > 0 && fromMain != null) {
            String type = fromMain.toLowerCase();

            for (BlendBean blendL : BlendList) {
                if (CloudDatabase.getFirebase().getMainFramePath() != null &&
                        !CloudDatabase.getFirebase().getMainFramePath().isEmpty()) {

                    int c = Integer.parseInt(blendL.getCatCount());
                    String isPort = blendL.getCatOrie();

                    if (!isPort.equals("portrait")) {
                        for (int i = c; i >= 1; i--) {
                            String mPath = CloudDatabase.getFirebase().getMainFramePath() +
                                    type + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".png";
                            String sPath = CloudDatabase.getFirebase().getThumbFramePath() +
                                    type + "/" + blendL.getCatPath() + "/" + blendL.getfPath() + i + ".jpg";

                            switch (type) {
                                case "single":
                                    singleFramesShortList.add(mPath);
                                    singleFramesShortList_thumb.add(sPath);
                                    break;
                                case "double":
                                    doubleFramesShortList.add(mPath);
                                    doubleFramesShortListThumb.add(sPath);
                                    break;
                                case "blend":
                                    greetingFramesShortList.add(mPath);
                                    greetingFramesShortListThumb.add(sPath);
                                    break;
                            }

                            // handle scrollTOPos for single
                            if (type.equals("single") && !isValuCheck && posName != null) {
                                String[] paths = posName.split("/");
                                if (paths.length > 0) {
                                    String catName = paths[paths.length - 1].split("_")[0];
                                    if (mPath.contains(catName)) {
                                        tempScrollToPos = singleFramesShortList.size() - 1;
                                        isValuCheck = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Process media directory
        File mediaStorageDir = new File(returnElevenPath(getApplicationContext().getPackageName()
                + "/Files/" + fromMain.toLowerCase() + "/"));
        if (mediaStorageDir.exists()) {
            File[] files = mediaStorageDir.listFiles();
            if (files != null) {
                Log.d("Files", "Size: " + files.length);
                for (File file : files) {
                    Log.d("Files", "FileName:" + file.getName());
                    // You can optionally handle existing files here
                }
            }
        }

        // Once all processing is done, update UI on main thread
        final int finalScrollPos = tempScrollToPos;
        mainHandler.post(() -> {
            if (fromMain.toLowerCase().equals("single")) {
                scrollTOPos = finalScrollPos;
            }
            // update RecyclerView adapters or UI here if needed
        });
    });
}


    private void openFrames() {
        if (frameType == 2) {
            prepareList(greetingFramesShortListThumb, greetingFramesShortList, 1103);
        } else if (frameType == 3) {
            prepareList(doubleFramesShortListThumb, doubleFramesShortList, 1102);
        } else if (frameType == 1) {
            prepareList(singleFramesShortList_thumb, singleFramesShortList, 1101);
        } else {
            prepareList(singleFramesShortList_thumb, occasionShortList, 1001);
        }


    }

    private void openStickers() {
        prepareList(singleFramesShortList_thumb, stickersShortList, 101);
    }

    private void openBorders() {
        prepareList(singleFramesShortList_thumb, bordersShortList, 201);
    }

    private void openFilter() {
//        l2.setDrawingCacheEnabled(true);
//        filterBitMap = l2.getDrawingCache();
        prepareList(singleFramesShortList_thumb, filtersShortList, 301);
    }

    private void getAllCreations() {

        String path = Environment.getExternalStorageDirectory().toString() + "/" + getString(R.string.app_name);
        Log.d("Files", "Path: " + path);
        File directory = new File(path);
        File[] files = directory.listFiles();
        Log.d("Files", "Size: " + files.length);
        for (int i = 0; i < files.length; i++) {
            Log.d("Files", "FileName:" + files[i].getName());
        }
        System.out.println(files.length);
    }

    private void openAlertDialog() {
        final AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = (this).getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.alert_label_editor, null);
        final EditText enteredText = (EditText) dialogView.findViewById(R.id.text_view);
        final TextView textView = (TextView) dialogView.findViewById(R.id.text);
        final ImageButton cancelBtn = (ImageButton) dialogView.findViewById(R.id.cancel_text_btn);
        final ImageButton colorPickerBtn = (ImageButton) dialogView.findViewById(R.id.color_picker_btn);
        final SeekBar shadowBg = (SeekBar) dialogView.findViewById(R.id.shadow_bg);
        final Spinner spinner = (Spinner) dialogView.findViewById(R.id.spinner);
        ArrayAdapter<String> adapter;
        if (app_lang.equals("hi")) {
            adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, types_hi);
        } else if (app_lang.equals("te")) {
            adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, types_te);
        } else {
            adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, types);
        }
//        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, types);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 0:
                        textView.setTypeface(type_1);
                        selectedType = type_1;
                        break;
                    case 1:
                        textView.setTypeface(type_2);
                        selectedType = type_2;
                        break;
                    case 2:
                        textView.setTypeface(type_3);
                        selectedType = type_3;
                        break;
                    case 3:
                        textView.setTypeface(type_4);
                        selectedType = type_4;
                        break;
                    case 4:
                        textView.setTypeface(type_5);
                        selectedType = type_5;
                        break;
                    case 5:
                        textView.setTypeface(type_6);
                        selectedType = type_6;
                        break;
                    case 6:
                        textView.setTypeface(type_7);
                        selectedType = type_7;
                        break;
                    case 7:
                        textView.setTypeface(type_8);
                        selectedType = type_8;
                        break;
                    case 8:
                        textView.setTypeface(type_9);
                        selectedType = type_9;
                        break;
                    case 9:
                        textView.setTypeface(type_10);
                        selectedType = type_10;
                        break;
                    case 10:
                        textView.setTypeface(type_11);
                        selectedType = type_11;
                        break;
                    case 11:
                        textView.setTypeface(type_12);
                        selectedType = type_12;
                        break;
                    case 12:
                        textView.setTypeface(type_13);
                        selectedType = type_13;
                        break;
                    case 13:
                        textView.setTypeface(type_14);
                        selectedType = type_14;
                        break;
//                    case 14:
//                        textView.setTypeface(type_15);
//                        selectedType = type_15;
//                        break;
//                    case 15:
//                        textView.setTypeface(type_16);
//                        selectedType = type_16;
//                        break;
//                    case 16:
//                        textView.setTypeface(type_17);
//                        selectedType = type_17;
//                        break;
//                    case 17:
//                        textView.setTypeface(type_18);
//                        selectedType = type_18;
//                        break;
//                    case 18:
//                        textView.setTypeface(type_19);
//                        selectedType = type_19;
//                        break;
//                    case 19:
//                        textView.setTypeface(type_20);
//                        selectedType = type_20;
//                        break;
//                    case 20:
//                        textView.setTypeface(type_21);
//                        selectedType = type_21;
//                        break;
//                    case 21:
//                        textView.setTypeface(type_22);
//                        selectedType = type_22;
//                        break;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        shadowBg.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progresValue, boolean fromUser) {
                textView.setShadowLayer(1, progresValue / 5, progresValue / 5, Color.BLACK);
                shadowValue = progresValue / 5;
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });
//        spinner.setTe
        enteredText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    cancelBtn.setVisibility(View.VISIBLE);
                } else {
                    cancelBtn.setVisibility(View.INVISIBLE);
                }
                textView.setText(enteredText.getText().toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });
//

        currentColor = ContextCompat.getColor(this, R.color.colorAccent);
        cancelBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                enteredText.setText("");
            }
        });
        colorPickerBtn.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                AmbilWarnaDialog dialog = new AmbilWarnaDialog(EditScreen.this, currentColor, true, new AmbilWarnaDialog.OnAmbilWarnaListener() {
                    @Override
                    public void onOk(AmbilWarnaDialog dialog, int color) {
                        currentColor = color;
                        textView.setTextColor(currentColor);
//                        colorLayout.setBackgroundColor(color);
                    }

                    @Override
                    public void onCancel(AmbilWarnaDialog dialog) {
                        Toast.makeText(getApplicationContext(), "Action canceled!", LENGTH_SHORT).show();
                    }
                });
                dialog.show();
            }
        });
        builder.setView(dialogView);
        builder.setPositiveButton(getString(R.string.ok), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String text = enteredText.getText().toString();
                if (!text.isEmpty()) {
//                    addBubble(text, currentColor, selectedType);
                    addStickerView(text, currentColor, selectedType);
                } else {
                    enteredText.setError("This should not be empty");
                }
            }
        });
        builder.setNegativeButton(getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            }
        });
        builder.create();
        builder.show();
    }

    private void prepareList(ArrayList listThumb, ArrayList list, int code) {


        edit_recycle.setHasFixedSize(true);

        LinearLayoutManager linearVertical = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        ItemAdapter framesAdapter = new ItemAdapter(EditScreen.this, listThumb, list, code);

//            edit_recycle.setLayoutManager(linearVertical);
        edit_recycle.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        edit_recycle.setItemAnimator(new DefaultItemAnimator());
        edit_recycle.setAdapter(framesAdapter);
        edit_recycle.setVisibility(View.VISIBLE);
        if(scrollTOPos>0){
            edit_recycle.scrollToPosition(scrollTOPos);
        }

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

    private void addStickerView(String text, int currentColor, Typeface selectedType) {


        if (text!=null && selectedType!=null && shadowValue!=-1 && currentColor!=-1){
            textViewStikcers = new TextView(EditScreen.this);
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
            frameLay.addView(textViewStikcers);


                          /*  Log.d(TAG, "onCreate checkValueText: " + GettersSetters.getInstance().isStickerZoom());
                            Log.d(TAG, "onCreate isUserImageZoomText: " + GettersSetters.getInstance().isUserImageZoom());
                            Log.d(TAG, "onCreate isTextText " + GettersSetters.getInstance().isTextZoom());*/

            MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(EditScreen.this, textViewStikcers, textViewStikcers,currentColor);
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

    public Bitmap textAsBitmap(String text, float textSize, int textColor, Typeface selectedType) {
        Paint paint = new TextPaint();
        DisplayMetrics dm = getResources().getDisplayMetrics();
        paint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, textSize, dm));
        paint.setTypeface(selectedType);
        paint.setColor(textColor);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setShadowLayer(1, shadowValue, shadowValue, Color.BLACK);
        float baseline = -paint.ascent(); // ascent() is negative
        int width = (int) (paint.measureText(text) + 0.0f); // round
        //  int height = (int) (baseline + paint.descent() + 140.0f);
        int height = (int) (baseline + paint.descent() + 140.0f);
        Bitmap image = Bitmap.createBitmap(width, height, Config.ARGB_8888);
        Canvas canvas = new Canvas(image);


        canvas.drawText(text, 0, baseline, paint);
        return image;
    }

    public Bitmap textAsBitmap1(String text, float textSize, int textColor, Typeface selectedType) {
        Paint paint = new TextPaint();
        DisplayMetrics dm = getResources().getDisplayMetrics();
        paint.setTextSize(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, textSize, dm));
        paint.setTypeface(selectedType);
        paint.setColor(textColor);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setAntiAlias(true);
        float baseline = -paint.ascent(); // ascent() is negative
        int width = (int) (paint.measureText(text) + 0.0f); // round
        int height = (int) (baseline + paint.descent() + 0.0f);
        Bitmap image = Bitmap.createBitmap(width, height, Config.ARGB_8888);

        Canvas canvas = new Canvas(image);

//        for (String line: text.split("\n"))
//        {
//            canvas.drawText(line, 0, baseline, paint);
//            baseline += -paint.ascent() + paint.descent();
//        }
//
//        String[] lines = text.split("\n");
//        float lineSpace = textSize * 0.2f;
//
//        float TReheight = (lines.length * (baseline + lineSpace) + baseline);
//        float top = (image.getHeight() - height) / 2;
//        top += baseline;
//        for (String textsa : lines) {
//            if (TextUtils.isEmpty(textsa)) {
//                continue;
//            }
//            canvas.drawText(text, image.getWidth(), top, paint);
//            top += baseline + lineSpace;
//        }
//        canvas.drawBitmap(image,0,0,null);
//        canvas.drawBitmap(image, matrix, null);

        String[] lines = text.split("\n");
        float lineSpace = textSize * 0.7f;

        image = Bitmap.createBitmap(width, height * lines.length, Config.ARGB_8888);
        canvas.setBitmap(image);
        for (int i = 0; i < lines.length; ++i) {
            canvas.drawText(lines[i], 0, baseline + (textSize + lineSpace) * i, paint);
//            image = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        }
//        canvas.drawBitmap(image, 0, 0, null);
//        canvas.drawText(text, 0, baseline, paint);
        return image;
    }

    public void reoveStickerBorders() {
        if (mCurrentEditTextView != null) {
            mCurrentEditTextView.setInEdit(false);
        }
        if (mCurrentView != null)
            mCurrentView.setInEdit(false);

        edit_recycle.setVisibility(View.GONE);
//        l2.setVisibility(View.INVISIBLE);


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
        AlertDialog.Builder dialog = new AlertDialog.Builder(EditScreen.this);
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
                                getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, values);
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
                    b.compress(CompressFormat.JPEG, 70, fileStream);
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
                Media.insertImage(getContentResolver(), b, "LoveLockets", "edited by LoveLockets");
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



    private void askRating() {
        if (!AppHelper.isRatingDone(this)) {
           // startActivity(new Intent(EditScreen.this, Rating.class));
        }
    }


    public void captureSandbox(SandboxView s) {
        this.selSandbox = s;
    }

    public void showDialog(SandboxView s) {

        if (dialog_new == null || !dialog_new.isShowing()) {
            SandboxChoosen.getDataInstance().setPicKImage(s);
            this.global = s;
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

            galleryImage.setOnClickListener(new OnClickListener() {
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
                    dialog_new.dismiss();

                }
            });
            cameraImage.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View view) {
                    AnalyticsHelper.trackClick("cameraImage", getScreenName());

                    if (ContextCompat.checkSelfPermission(EditScreen.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(EditScreen.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
                    } else {
                        launchCamera();
                    }

                    /*if (checkCameraPermission() && checkStoragePermission()) {
                        launchCamera();
                    }*/
                    dialog_new.dismiss();

                }
            });
            dialog_new.show();
//            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 17367057, new String[]{"Take from Camera", "Select from Gallery"});
           /* ArrayAdapter<String> adapter = new ArrayAdapter<>(EditScreen.this, android.R.layout.simple_list_item_1, new String[]{getString(R.string.take_camera), getString(R.string.select_gallery),});
            AlertDialog.Builder builder = new AlertDialog.Builder(EditScreen.this);
            builder.setTitle(getString(R.string.select_option));
            builder.setAdapter(adapter, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
                    File photo;
                    if (which == 0) {

                        if (checkCameraPermission() && checkStoragePermission()) {
                            launchCamera();
                        }
                    }
                    if (which == 1) {
                        Intent pickIntent = new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI);
                        if (pickIntent.resolveActivity(getPackageManager()) != null) {
                            try{
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            }catch (ActivityNotFoundException e){
                                Log.e("TAG", "Not Found.");
                            }
                        }

                    }
                }
            });
            dialog = builder.create();
            dialog.show();*/
            /*Intent cameraIntent = new Intent("android.media.action.IMAGE_CAPTURE");

                        ContentValues localContentValues = new ContentValues();
                        localContentValues.put(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_TITLE, getString(R.string.new_picture));
                        localContentValues.put(PlusShare.KEY_CONTENT_DEEP_LINK_METADATA_DESCRIPTION, getString(R.string.from_camera));
                        imageUri = getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, localContentValues);
                        cameraIntent.putExtra("output", imageUri);
                        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
                            startActivityForResult(cameraIntent, CAMERA_REQUEST);
                        }*/
        }
    }

    public void launchCamera() {
        if (ContextCompat.checkSelfPermission(EditScreen.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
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
                Uri photoURI = FileProvider.getUriForFile(EditScreen.this, getApplicationContext().getPackageName() + ".provider", photo);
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
                imageUri = selectedImage;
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
                EraseImage.getDataInstance().setPicKImage(selcBitmap);
                assignBitmap(selcBitmap);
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
            Bitmap b = BitmapFactory.decodeFile(photoData.getUriPath());
            selcBitmap = b;
//            analyzer();

            EraseImage.getDataInstance().setPicKImage(selcBitmap);
            assignBitmap(selcBitmap);
        }
        if (resultCode == 102) {
            if (EraseImage.getDataInstance() != null) {
                if (EraseImage.getDataInstance().getPicKImage() != null) {
//                    this.global = SandboxChoosen.getDataInstance().getPicKImage();
//                    assignBitmap(EraseImage.getDataInstance().getPicKImage());
                }
            }
        }
        if (requestCode == 111) {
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
        else {

            SharedPreferences pref = getApplicationContext().getSharedPreferences("N_Photo_Frames", MODE_PRIVATE);
            boolean isDoublePopShown = pref.getBoolean("isDoublePop", false);
            if (!isDoublePopShown) {
               // changeImgWithDouble();
            }

        }




    }

    public  void showEditDialog(Context context, String initialText,
                                int txtColor,final EditTextportandland listener){
        this.listener=listener;
        Intent intent =new Intent(EditScreen.this,LandscapeTextActivity.class);
        intent.putExtra("textedit",initialText);
        startActivityForResult(intent,112);

    }

    private void timerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setCancelable(true);
        final View customLayout = getLayoutInflater().inflate(R.layout.removing_bg, null);
        builder.setView(customLayout);
        readThreadH = new HandlerThread("");
        readThreadH.start();
        Handler myHandler = new Handler(readThreadH.getLooper());
        myHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                dialogPrepare.dismiss();
            }
        }, 3000);

        dialogPrepare = builder.create();
        dialogPrepare.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogPrepare.setCancelable(false);
        dialogPrepare.show();
    }

    /*private void analyzer() {
        timerDialog();
        if (selcBitmap != null) {
            this.analyzer = MLAnalyzerFactory.getInstance().getImageSegmentationAnalyzer(new MLImageSegmentationSetting.Factory().setExact(false).setAnalyzerType(0).setScene(0).create());
            this.analyzer.asyncAnalyseFrame(new MLFrame.Creator().setBitmap(selcBitmap).create()).addOnSuccessListener(new OnSuccessListener<MLImageSegmentation>() {

                public void onSuccess(MLImageSegmentation mLImageSegmentation) {
                    if (mLImageSegmentation != null) {
                        EditScreen.this.displaySuccess(mLImageSegmentation);
                    } else {
                        EditScreen.this.displayFailure();
                    }
                }
            }).addOnFailureListener(new OnFailureListener() {

                @Override
                public void onFailure(Exception exc) {
                    EditScreen.this.displayFailure();
                }
            });
        }
    }

    @SuppressLint("WrongConstant")
    private void displayFailure() {
        Toast.makeText(getApplicationContext(), "Fail", 0).show();
    }

    private void displaySuccess(MLImageSegmentation mLImageSegmentation) {
        if (selcBitmap == null) {
            displayFailure();
            return;
        }
        Bitmap foreground = mLImageSegmentation.getForeground();
        if (foreground != null) {
            Bitmap backgroundRemovedBitmap = foreground;
            EraseImage.getDataInstance().setPicKImage(backgroundRemovedBitmap);
            assignBitmap(backgroundRemovedBitmap);
        } else {
            displayFailure();
        }

    }*/

    private void assignBitmap(Bitmap backgroundRemovedBitmap) {
        if (backgroundRemovedBitmap != null && global != null) {
            if (frameType == 2) {
                //stickker view
               Log.d("check_blendd","yes");
              //  blend_layout.setVisibility(View.VISIBLE);
                addPicStickerView(backgroundRemovedBitmap);
                mCurrentView.originalBitmap = backgroundRemovedBitmap;
            } else {
                // image in frame
                int xCoord = 0, yCoord = 0;
                if (transPartX == 0 && transPartY == 0) {
                    global.setBitmap(backgroundRemovedBitmap);
                } else {
                    global.setBitmap(backgroundRemovedBitmap, transPartX, transPartY);
                }
                if (fromMain.toLowerCase().equals("single")) {
                    filterBitMap = backgroundRemovedBitmap;
                    frame.setAlpha((float) 0.6);
                    toast_alpha.setVisibility(View.VISIBLE);
                }
            }
        }
    }

    public Bitmap convertBitmap(Uri uri, boolean fromCamera) {
        Bitmap bitmap = null;
        Options bfOptions = new Options();
        bfOptions.inDither = false;
        bfOptions.inPurgeable = true;
        bfOptions.inInputShareable = true;
        File file = null;
        if (this.isOutSide) {
            try {
                file = new File(new URI(uri.toString()));
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            this.isOutSide = false;
        } else {
            if (uri != null) {
                file = new File(getRealPathFromURI(uri));
            }
        }
        FileInputStream fs = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            fs = fileInputStream;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
        }
        if (fs != null) {
            try {
                bitmap = BitmapFactory.decodeFileDescriptor(fs.getFD(), null, bfOptions);
            } catch (IOException e3) {
                e3.printStackTrace();
                if (fs != null) {
                    try {
                        fs.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Throwable th) {
                if (fs != null) {
                    try {
                        fs.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                throw th;
            }
        }
        if (fs != null) {
            try {
                fs.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }
        ExifInterface exif = null;
        try {
            exif = new ExifInterface(file.getCanonicalPath());
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        int rotate = 0;
        if (exif != null) {
            int a = Objects.requireNonNull(exif).getAttributeInt("Orientation", 1);
            switch (a) {
                case 3:
                    rotate = 180;
                    break;
                case 6:
                    rotate = 90;
                    break;
                case 8:
                    rotate = 270;
                    break;
            }
        }
        Bitmap bitmap2 = getResizedBitmap(bitmap, getWindowManager().getDefaultDisplay().getWidth() / 1, getWindowManager().getDefaultDisplay().getHeight() / 1);
        if (rotate == 0) {
            return bitmap2;
        }
        int w = bitmap2.getWidth();
        int h = bitmap2.getHeight();
        Matrix mtx = new Matrix();
        mtx.preRotate((float) rotate);
        return Bitmap.createBitmap(bitmap2, 0, 0, w, h, mtx, false).copy(Config.ARGB_8888, true);
    }

    private String getRealPathFromURI(Uri contentURI) {
        Cursor cursor = getContentResolver().query(contentURI, null, null, null, null);
        if (cursor == null) {
            return contentURI.getPath();
        }
        cursor.moveToFirst();
        return cursor.getString(cursor.getColumnIndex("_data"));


    }

    public Bitmap getResizedBitmap(Bitmap bm, int newHeight, int newWidth) {
        int width = bm.getWidth();
        int height = bm.getHeight();
        if (newWidth > newHeight) {
            int scaleWidth = newWidth;
            return Bitmap.createScaledBitmap(bm, scaleWidth, (height * scaleWidth) / width, true);
        }
        int scaleHeight = newHeight;
        return Bitmap.createScaledBitmap(bm, (width * scaleHeight) / height, scaleHeight, true);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
//        AppHelper.displayFBAD(EditScreen.this);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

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

        frameLay.addView(stickerImageView);


        MultiTouchListener2 multiTouchListener2view = new MultiTouchListener2(EditScreen.this, stickerImageView);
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

    public void addPicStickerView(Bitmap bitmap) {
        final StickerView stickerView = new StickerView(this);
        stickerView.setBitmap(bitmap);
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
        setCurrentEdit(stickerView);
    }

    Bitmap CropBitmapTransparency(Bitmap sourceBitmap) {
        sourceBitmap.setHasAlpha(true);
        int startWidth = sourceBitmap.getWidth();//  int minX
        int startHeight = sourceBitmap.getHeight();//  int minY
        int endWidth = -1;//  int maxX
        int endHeight = -1;//  int maxY
        for (int y = 0; y < sourceBitmap.getHeight(); y++) {
            for (int x = 0; x < sourceBitmap.getWidth(); x++) {
                int alpha = ((sourceBitmap.getPixel(x, y) & 0xff000000) >> 24);
                //
                if (alpha == 0)   // pixel is not 100% transparent
                {
                    // Log.d("Alpha",alpha+" ");
                    if (x < startWidth)
                        startWidth = x;
                    if (x > endWidth)
                        endWidth = x;
                    if (y < startHeight)
                        startHeight = y;
                    if (y > endHeight)
                        endHeight = y;
                }
            }
        }
        if ((endWidth < startWidth) || (endHeight < startHeight))
            return null; // Bitmap is entirely transparent
        Log.w("Startwidh = ", startWidth + " ");
        Log.w("StartHeight = ", startHeight + " ");
        Log.w("Endwidh = ", endWidth + " ");
        Log.w("End Height = ", endHeight + " ");

        // angle=getAngle(startWidth,startHeight,endWidth,endHeight);

        // crop bitmap to non-transparent area and return:
        return Bitmap.createBitmap(sourceBitmap, startWidth, startHeight, (endWidth - startWidth) + 1, (endHeight - startHeight) + 1);
    }

    private void setCurrentEdit(StickerView stickerView) {
        if (mCurrentView != null) {
            mCurrentView.setInEdit(false);
        }
        if (mCurrentEditTextView != null) {
            mCurrentEditTextView.setInEdit(false);
        }
        mCurrentView = stickerView;
        stickerView.setInEdit(true);
    }

    private void myMethod(int n) {

       // outerTrans.setEnabled(false);
      //  Log.d("checkCountttt", String.valueOf(n));
        if (mCurrentView != null) {
            if (mCurrentView.opacityBitmap) {
                if (mCurrentView.effectBitmap != null) {
                    isOtertrance = false;
                    Bitmap bitmap = mCurrentView.effectBitmap;
                    Shader shaderA = new LinearGradient(mCurrentView.effectBitmap.getWidth() - n, 0, mCurrentView.effectBitmap.getWidth(), 0, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shaderB = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    //Shader shaderC = new LinearGradient(0, 0, 100, bitmap.getHeight(), 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderC = new LinearGradient(0, 0, 0, n, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderD = new LinearGradient(0, 0, n, 0, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderE = new LinearGradient(0, bitmap.getHeight() - n, 0, bitmap.getHeight(), 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shader1 = new ComposeShader(shaderA, shaderB, PorterDuff.Mode.SRC_IN);
                    Shader shader2 = new ComposeShader(shaderC, shader1, PorterDuff.Mode.SRC_IN);
                    Shader shader3 = new ComposeShader(shaderD, shader2, PorterDuff.Mode.SRC_IN);
                    Paint paint = new Paint();
                    paint.setShader(new ComposeShader(shaderE, shader3, PorterDuff.Mode.SRC_IN));
                    //lets create a new empty bitmap
                    Bitmap newBitmap = Bitmap.createBitmap(mCurrentView.effectBitmap.getWidth(), mCurrentView.effectBitmap.getHeight(), Config.ARGB_8888);
//        // create a canvas where we can draw on
                    Canvas canvas = new Canvas(newBitmap);



                    Runnable r = new Runnable()
                    {
                        @Override
                        public void run()
                        {
                            canvas.drawRect(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), paint);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {

//                mCurrentView.effectBitmap = newBitmap;
                                    mCurrentView.setBitmap(newBitmap, "blend");
                                    mCurrentView.styleBitmpa = true;

                                    //outerTrans.setEnabled(true);
                                    isOtertrance = true;
                                }
                            });
                        }
                    };

                    Thread t = new Thread(r);
                    t.start();

                }
            } else {
                if (mCurrentView.originalBitmap != null) {
                    isOtertrance = false;
                    Bitmap bitmap = mCurrentView.originalBitmap;
                    Paint paint = new Paint();
                    Shader shaderA = new LinearGradient(mCurrentView.getBitmap().getWidth() - n, 0, mCurrentView.getBitmap().getWidth(), 0, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shaderB = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
                    //Shader shaderC = new LinearGradient(0, 0, 100, bitmap.getHeight(), 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderC = new LinearGradient(0, 0, 0, n, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderD = new LinearGradient(0, 0, n, 0, 0x00ffffff, 0xffffffff, Shader.TileMode.CLAMP);
                    Shader shaderE = new LinearGradient(0, bitmap.getHeight() - n, 0, bitmap.getHeight(), 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
                    Shader shader1 = new ComposeShader(shaderA, shaderB, PorterDuff.Mode.SRC_IN);
                    Shader shader2 = new ComposeShader(shaderC, shader1, PorterDuff.Mode.SRC_IN);
                    Shader shader3 = new ComposeShader(shaderD, shader2, PorterDuff.Mode.SRC_IN);
                    paint.setShader(new ComposeShader(shaderE, shader3, PorterDuff.Mode.SRC_IN));
                    // lets create a new empty bitmap
                    Bitmap newBitmap = Bitmap.createBitmap(mCurrentView.getBitmap().getWidth(), mCurrentView.getBitmap().getHeight(), Config.ARGB_8888);
//        // create a canvas where we can draw on
                    Canvas canvas = new Canvas(newBitmap);

                    Runnable r = new Runnable()
                    {
                        @Override
                        public void run()
                        {
                            canvas.drawRect(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), paint);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {

//                mCurrentView.effectBitmap = newBitmap;
                                    mCurrentView.effectBitmap = newBitmap;
                                    mCurrentView.setBitmap(newBitmap, "blend");
                                    mCurrentView.styleBitmpa = true;

                                  //  outerTrans.setEnabled(true);
                                    isOtertrance = true;
                                }
                            });
                        }
                    };

                    Thread t = new Thread(r);
                    t.start();

                }
            }
        }

    }

    @Override
    protected void onRestart() {
        super.onRestart();
        /*app_lang = getSharedPreferences("PHOTOFR", MODE_PRIVATE).getString("Lang", "en");
        phone_lang = Locale.getDefault().getLanguage();
        if (app_lang.equals(phone_lang)) {
//            onInit();
        } else {
            switch (app_lang) {
                case "hi":
                    setLocale("hi");
                    break;
                case "te":
                    setLocale("te");
                    break;
                case "se":
                    setLocale("se");
                    break;
                case "fr":
                    setLocale("fr");
                    break;
                case "de":
                    setLocale("de");
                    break;
                case "ga":
                    setLocale("ga");
                    break;
                case "pt":
                    setLocale("pt");
                    break;
                default:
                    setLocale("en");
                    break;
            }
        }*/
    }

    public void setLocale(String lang) {
        myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
//        conf.locale = myLocale;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }
//        res.updateConfiguration(conf, dm);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            getApplicationContext().createConfigurationContext(conf);
        } else {
            res.updateConfiguration(conf, dm);
        }
//        Intent refresh = new Intent(this, StartingActivity.class);
//        startActivity(refresh);

        onInit();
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