package com.vihas.naturephotoeditor.nature.photo.frames.editor.activity;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.fromFeatureMain;

import android.Manifest;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EraseImage;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.OccationEdit;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.SaveActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.TrythisActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.PhotoData;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.RealPathUtil;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class SelectImageActivity extends BaseActivity {

    String checkOrientation;
    String posName;
    String fromMain;
    ImageView selectedBackground, selectedBackgroundLand;
    CardView landscapeCard, portraitCard;
    LinearLayout takePicture, chooseImage;
    public static int RESULT_LOAD_IMAGE = 1;
    private static final int PERMISSION_CAMERA_REQUEST_CODE = 201;
    private static final int CAMERA_REQUEST = 1888;
    private PhotoData photoData;
    private boolean isOutSide = false;
    int position;
    String showADorNot;
    ImageView backgroundBack;
    private NativeAd nativeAd;
    private String subCategory;
    List<Double> xCoOrdinates;
    List<Double> yCoOrdinates;
    List<Double> dxCoOrdinates;
    List<Double> dyCoOrdinates;
    List<String> imageBackground;
    //List<Double> list = Arrays.asList(1.38, 2.56, 4.3);
    String thumbnailPath;
    FrameLayout adAtSelectImage;
    private static final int REQUEST_STORAGE_PERMISSION = 2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_image);

        adAtSelectImage = findViewById(R.id.adAtSelectImage);
        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            CustomNative.loadNativeAd(this, adAtSelectImage, getResources().getString(R.string.choose_img));
        } else {
            adAtSelectImage.setVisibility(View.GONE);
        }
        AnalyticsLogger.logEvent(SelectImageActivity.this, "SelectImageActivity", null);

        AnalyticsLogger.logEvent(SelectImageActivity.this, "screen_view_frames", null);

        backgroundBack = findViewById(R.id.background_back);
        backgroundBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("backgroundBack", getScreenName());
                onBackPressed();
            }
        });
        showADorNot = getIntent().getStringExtra("showAd");
        subCategory = getIntent().getStringExtra("sub_category");
        if (showADorNot != null) {
            if (showADorNot.equals("true")) {
                if (CloudDatabase.getFirebase().getFrameSelectionInterstitial() != null) {
                    if (CloudDatabase.getFirebase().getFrameSelectionInterstitial().equals("true")) {
                        InterstitialAdManager.getInstance().showInterstitialAd(this, "imageSel");
                    }
                }

                //  AppHelper.displayFBAD(SelectImageActivity.this);
                // AppHelper.displayFBAD(SelectImageActivity.this);
            }
        }
        if (CloudDatabase.getFirebase().getShowNativeAd() != null) {
            if (CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
//                loadUnifiedNativeAD();
            }
        }
        photoData = new PhotoData(this);
        takePicture = findViewById(R.id.take_picture);
        chooseImage = findViewById(R.id.choose_from_gallery);
        selectedBackground = findViewById(R.id.portrait_image);
        selectedBackgroundLand = findViewById(R.id.landscape_image);
        landscapeCard = findViewById(R.id.landscape_frame);
        portraitCard = findViewById(R.id.portrait_frame);
        checkOrientation = getIntent().getStringExtra("orientation_check");

        position = getIntent().getIntExtra("POSITION", 1);
        posName = getIntent().getStringExtra("NAME");
        fromMain = getIntent().getStringExtra("fromFea");
        thumbnailPath = getIntent().getStringExtra("thumbnail");
        // Log.d("posnmaeeee",posName);
        // Log.d("thumbnailPathh",thumbnailPath);

        /*String[] paths = posName.split("/");
        File mediaStorageDir = null;
        mediaStorageDir = new File(returnElevenPath(this.getApplicationContext().getPackageName()
                + "/Files/" + fromMain + "/" + paths[paths.length - 1]));
        Bitmap myBitmap = BitmapFactory.decodeFile(mediaStorageDir.getAbsolutePath());
        BitmapDrawable background = new BitmapDrawable(myBitmap);*/
        if (fromFeatureMain != null) {
            if (fromFeatureMain.equals("SINGLE")) {
                if (subCategory.equals("trending")) {
                    xCoOrdinates = Arrays.asList(409.56, 231.335, 262.71, 8.81, 498.086, 140.97, 468.69, 62.87, 478.49, 110.016, 255.44, 440.81, 274.28, 9.79, 405.40, 107.07, 214.75, -42.95, 242.63, -24.866
                            , 90.42, -40.10, -22.98, 457.018, 453.89, 518.83, 394.47, 510.89, -24.866, 212.49, -39.18, -65.95, 441.571, 475.63, 12.668, 449.10, -45.21, 437.411, 30.89, 446.45, 445.33, 176.32
                            , 404.63, 454.72, 464.66, 412.35, 387.74, 180.09, 400.88, 196.67);
                    yCoOrdinates = Arrays.asList(35.389, -33.883, -11.698, 9.88, 149.83, -42.97, -24.84, -67.766, 212.70, -108.802
                            , 21.082, 13.55, -44.424, -45.93, 75.29, -47.43, -45.177, -51.20, -66.63, 174.58, 112.94, -32.83, -29.36
                            , -50.82, 213.20, 99.38, -73.022, 170.477, 112.31, -79.81, -129.50, -51.39, -68.51, -64.001, -14.682, -16.57, 7.138, -48.18, 60.23, 27.10, -42.79, 67.013, 23.26, 24.71, -49.18, 4.57, 102.10, -109.17, 84.33, 87.20);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                            , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                            , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                            , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1"
                            , "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("mountain")) {
                    xCoOrdinates = Arrays.asList(349.35, 390.56, 379.02, 2.26, -6.78, 47.48, 10.94, 394.09, -20.56, 257.68, 218.52, 376.76, 431.449, 460.409);
                    yCoOrdinates = Arrays.asList(22.72, 18.98, 54.21, 2.25, -31.62, -23.35, -64.001, -18.82, 16.72, 6.77, -67.76, -51.95, -20.97, -32.37);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");
                } else if (subCategory.equals("cake")) {
                    //  Log.d("positionnns", String.valueOf(position));
                    xCoOrdinates = Arrays.asList(32.480, 262.60, 326.467, 258.46, 145.45, 196.30, 30.69, 1.41, 193.28, 9.17, 197.42, 128.100, 148.08, 164.27);
                    yCoOrdinates = Arrays.asList(-76.29, 28.61, -0.75, 15.059, 26.08, -31.62, 14.12, 3.53, 7.52, 16.94, 5.27, 13.55, -10.54, 75.29);
                    imageBackground = Arrays.asList("cakef_14", "single_trending_1", "single_trending_1", "single_trending_1", "cakef_10", "single_trending_1", "cakef_8", "cakef_7", "single_trending_1", "cakef_5", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("bike")) {
                    xCoOrdinates = Arrays.asList(-76.48, -94.215, 348.91, 431.02, 426.50, -29.116, 426.76, 452.12, -48.97, -11.98, 445.730, 434.036, 34.45, 450.61);
                    yCoOrdinates = Arrays.asList(-67.76, -57.94, -4.51, 6.02, 7.16, -23.34, 7.16, -28.61, -62.87, 4.37, -17.31, 53.46, 51.03, -30.87);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("coffee")) {
                    xCoOrdinates = Arrays.asList(80.87, 82.27, 47.117, 39.38, 52.040, 20.394, 14.06, 58.369, 13.361, 14.76, 54.853, 60.47, 45.71, 50.98);
                    yCoOrdinates = Arrays.asList(220.61, 211.83, 257.58, 388.48, 464.058, 370.894, 414.52, 193.541, 362.44, 501.09, 320.92, 399.39, 399.046, 198.64);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("village")) {
                    xCoOrdinates = Arrays.asList(-16.30, 15.07, 340.99, 413.91, 7.14, 429.90, 448.74, 358.53, 412.56, 463.42, 450.62, 31.52, 489.79, 35.03);
                    yCoOrdinates = Arrays.asList(110.68, 128.37, 36.89, 16.08, -14.30, 6.77, -43.67, 17.31, -49.69, 499.59, -6.023, 20.32, -70.02, -0.37);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("beach")) {
                    xCoOrdinates = Arrays.asList(41.39, 420.33, 365.75, -17.33, -19.96, 219.26, -3.014, 21.30, -24.11, 342.10, 196.22, 373.36, 380.91, 218.90);
                    yCoOrdinates = Arrays.asList(23.96, -18.82, 29.65, -33.86, 42.16, 33.11, 105.77, -73.84, 79.06, -40.57, 14.30, -21.83, -69.27, 55.71);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "beachf_12", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("hoarding")) {
                    xCoOrdinates = Arrays.asList(2.82, 370.12, 101.67, 87.41, 164.30, 293.87, 7.76, 410.78, -33.89, 207.59, 155.22, 5.239, 61.39, -117.88);
                    yCoOrdinates = Arrays.asList(-12.709, -50.61, 37.78, 38.68, -88.59, 44.42, -26.83, 47.54, 8.098, -14.306, 36.14, 62.09, 37.08, -128.042);
                    imageBackground = Arrays.asList("hoarding_14", "single_trending_1", "hoarding_12", "single_trending_1", "hoarding_10", "single_trending_1", "hoarding_8", "single_trending_1", "hoarding_6", "single_trending_1", "single_trending_1", "hoarding_3", "hoarding_2", "hoarding_1");

                } else if (subCategory.equals("waterfall")) {
                    xCoOrdinates = Arrays.asList(387.31, 395.46, 349.26, 402.38, 477.74, -150.729, 0.32, 419.34, 366.97, 480.00, 397.112, 430.268, 428.76, 433.65);
                    yCoOrdinates = Arrays.asList(15.05, 26.35, 5.64, -12.04, 54.96, -17.927, 1.44, 133.20, -11.29, 130.05, 82.82, 35.76, 55.71, 27.10);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "waterfall_9", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("wild")) {
                    xCoOrdinates = Arrays.asList(434.03, 420.11, 390.88, 32.40, 411.94, 347.42, 25.99, 476.23, 426.50, 419.13, -25.99, 440.28, -117.91, 48.58);
                    yCoOrdinates = Arrays.asList(136.64, 62.49, 13.553, -35.38, 30.118, 57.60, -14.30, -62.872, 52.70, 7.52, -6.02, -32.37, -4.942, 30.11);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "wild_2", "single_trending_1");

                } else if (subCategory.equals("romantic")) {
                    xCoOrdinates = Arrays.asList(33.05, 41.48, 33.05, 3.53, 49.579, 8.473, 35.8656, 47.82, 64.698, 37.97, -7.0609, 63.066, 48.52, 46.601);
                    yCoOrdinates = Arrays.asList(-37.67, 405.97, 33.077, 0.73362, 246.325, 89.673, 282.217, 88.67, 140.757, 237.87, 7.0609, 127.91, 95.01, 104.50);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "love_11", "single_trending_1", "love_9", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "love_4", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("garden")) {
                    xCoOrdinates = Arrays.asList(82.88, 342.85, 397.11, 231.33, 47.07, 217.77, 15.07, 36.169, -7.53, 36.71, 31.72, 225.30, -25.620, -23.603);
                    yCoOrdinates = Arrays.asList(45.17, 43.67, 48.18, 38.40, 40.65, -18.82, -38.40, -19.57, 3.764, 35.29, -16.93, -10.54, 31.62, -44.269);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                }
            } else if (fromFeatureMain.equals("DOUBLE")) {
                if (subCategory.equals("mountain")) {
                    xCoOrdinates = Arrays.asList(-169.46, 5.27, 17.33, 47.09, 0.75, -42.95, 15.824, -19.82, 7.065, 16.07, 65.55, -7.14, -9.79, 15.07);
                    yCoOrdinates = Arrays.asList(-32.48, 39.15, 59.48, 142.80, 111.43, -108.001, -79.060, -52.707, -33.52, -64.75, -24.84, -31.624, -37.64, -54.96);

                    dxCoOrdinates = Arrays.asList(358.69, 401.25, 396.71, 485.79, 470.95, 477.51, 458.90, 421.97, 411.915, 411.42, 398.62, 453.62, 431.77, 427.68);
                    dyCoOrdinates = Arrays.asList(7.766, 33.02, 47.43, 0.75, -49.69, -6.89, -26.35, -59.48, -28.61, -51.45, 24.84, -16.56, -37.64, -24.84);
                    imageBackground = Arrays.asList("mountainf_14", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");
                } else if (subCategory.equals("cake")) {
                    xCoOrdinates = Arrays.asList(0.75, 17.33, 19.59, 6.02, 21.85, 6.78, 4.52, 24.86, 12.81, 5.27, 30.39, 14.31, 5.27, 6.02);
                    yCoOrdinates = Arrays.asList(6.40, 102.49, 39.89, -6.02, 15.05, -19.57, 22.588, -34.63, 144.56, 51.20, 41.41, 36.14, 128.003, -9.7);

                    dxCoOrdinates = Arrays.asList(408.03, 431.7, 451.98, 403.14, 453.62, 437.05, 412.23, 421.97, 432.52, 400.50, 415.58, 410.299, 421.22, 438.93);
                    dyCoOrdinates = Arrays.asList(54.57, 93.61, 34.25, 84.33, 71.89, 6.78, 33.88, -21.08, 71.53, 109.93, 99.01, 22.58, 153.60, 42.165);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("bike")) {
                    xCoOrdinates = Arrays.asList(-0.753, -20.34, -28.63, -30.329, 36.54, -45.96, -69.32, -58.77, -57.26, -59.90, -9.01, -34.28, 12.05, -93.43);
                    yCoOrdinates = Arrays.asList(111.81, -26.35, -112.567, -82.07, -91.86, -103.006, -87.343, -96.37, -131.01, -91.80, -94.12, -124.21, -88.639, -94.12);

                    dxCoOrdinates = Arrays.asList(443.07, 502.59, 478.87, 478.494, 442.13, 479.24, 501.10, 523.70, 528.58, 453.62, 484.52, 376.76, 530.48, 443.078);
                    dyCoOrdinates = Arrays.asList(-64.75, -45.17, -72.28, -66.260, -109.17, -64.001, -66.26, -79.06, -65.507, -69.93, -68.519, -85.83, -85.83, -59.48);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("coffee")) {
                    xCoOrdinates = Arrays.asList(-03.37, 38.42, -47.47, 16.31, 17.601, 6.02, -52.74, 33.53, 7.04, 8.28, 23.35, 3.39, -22.22, -25.62);
                    yCoOrdinates = Arrays.asList(3.76, 103.90, 43.67, 98.63, 133.27, 110.68, 48.55, 187.73, 130.26, 53.52, 92.61, 198.02, 167.15, 161.88);

                    dxCoOrdinates = Arrays.asList(408.41, 416.70, 435.54, 379.78, 405.40, 419.71, 458.90, 424.99, 457.44, 420.86, 391.08, 419.87, 454.87, 473.97);
                    dyCoOrdinates = Arrays.asList(15.81, 76.80, 7.52, 103.90, 140.0, 104.66, 48.94, 149.05, 134.02, 57.22, 90.17, 162.63, 68.12, 176.0);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("village")) {
                    xCoOrdinates = Arrays.asList(3.39, 24.86, 2.26, -24.11, 39.18, -27.88, -9.82, 6.78, -44.08, 15.56, 7.158, 21.57, -11.87, 44.33);
                    yCoOrdinates = Arrays.asList(15.05, 39.90, 41.41, 91.10, 84.33, -68.51, -82.82, 140.80, 147.95, 61.39, 23.34, -9.20, -12.04, -26.35);

                    dxCoOrdinates = Arrays.asList(451.36, 390.47, 422.90, 438.05, 425.74, 461.16, 347.37, 442.187, 475.78, 413.66, 428.09, 434.78, 388.31, 437.42);
                    dyCoOrdinates = Arrays.asList(33.13, 19.57, 35.38, -72.61, -45.930, 122.73, -37.27, -44.83, -96.37, 86.59, -37.64, -13.55, 27.85, -37.64);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("beach")) {
                    xCoOrdinates = Arrays.asList(-5.27, -2.09, 35.03, 18.08, 30.83, 60.04, 2.2605, -4.521, 4.52, 4.84, 7.51, -1.86, 0.3767, 10.76);
                    yCoOrdinates = Arrays.asList(158.12, -27.10, 44.04, 50.44, -9.03, 54.96, -20.32, 14.30, 2.25, -18.82, 8.67, -58.73, 18.82, 1.50);

                    dxCoOrdinates = Arrays.asList(417.95, 404.64, 426.48, 404.64, 382.43, 427.63, 439.31, 446.46, 431.77, 367.34, 419.71, 407.08, 429.89, 407.28);
                    dyCoOrdinates = Arrays.asList(-47.81, -19.57, 30.11, 42.91, 139.29, 56.84, 149.08, -89.602, -18.82, -48.18, 3.01, -78.30, 114.44, -23.34);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("hoarding")) {
                    xCoOrdinates = Arrays.asList(28.62, 6.02, -23.34, -372.780, -254.20, 0.37, 24.40, -54.55, -28.45, -123.93, -56.12, -3.530, -23.35, -38.79);
                    yCoOrdinates = Arrays.asList(88.09, 79.36, -47.43, -22.29, -20.001, 8.65, 12.80, 47.8, 79.81, -19.996, -75.29, 3.530, 73.19, 36.89);

                    dxCoOrdinates = Arrays.asList(382.75, 408.03, 433.27, 373.49, 431.42, 384.60, 345.60, 448.35, 444.20, 339.25, 464.53, 388.35, 419.71, 445.81);
                    dyCoOrdinates = Arrays.asList(85.83, 76.04, 9.04, 95.425, -31.774, -8.28, -44.42, 62.49, 88.09, -62.799, -61.74, -4.942, 70.14, 37.1);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "hoarding_double_11", "hoarding_double_10", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "hoarding_double_5", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("waterfall")) {
                    xCoOrdinates = Arrays.asList(0.753, 24.86, 8.28, -22.60, -1.88, -60.67, -49.37, -60.55, -51.99, -45.21, -36.53, -36.92, -41.21, -44.85);
                    yCoOrdinates = Arrays.asList(6.02, 34.63, 36.14, 145.32, 171.67, -49.88, -4.35, -49.58, 16.95, 176.19, 137.03, 123.48, 166.40, -68.51);

                    dxCoOrdinates = Arrays.asList(424.99, 393.70, 420.09, 494.31, 422.38, 490.174, 493.290, 492.80, 464.93, 444.208, 441.57, 491.53, 477.36, 502.60);
                    dyCoOrdinates = Arrays.asList(21.87, 31.24, 30.11, 200.28, -67.01, 125.36, 104.66, 109.93, -62.49, -65.50, 150.83, 5.04, 148.61, 91.86);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("wild")) {
                    xCoOrdinates = Arrays.asList(11.22, -7.15, 9.05, -111.52, 12.05, -25.24, -18.83, 444.58, -59.59, -24.86, -49.56, -25.62, -55.55, -32.40);
                    yCoOrdinates = Arrays.asList(37.62, -54.60, 123.84, -19.57, 159.23, -17.69, 43.89, -69.27, -34.63, -9.78, -90.73, 85.08, -66.260, -58.31);

                    dxCoOrdinates = Arrays.asList(444.58, 460.95, 431.94, 421.27, 483.67, 477.37, 494.15, -59.52, 443.45, 497.70, 501.85, 489.79, 530.48, 555.71);
                    dyCoOrdinates = Arrays.asList(48.75, -33.25, -8.28, 127.95, -48.94, -64.001, 66.25, 119.72, 62.49, -83.57, -37.64, 153.21, -66.260, -70.02);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("romantic")) {
                    xCoOrdinates = Arrays.asList(-17.55, 39.84, -2.63, -1.50, -2.63, 42.95, -2.26, 56.15, 29.01, 1.13, 12.81, 8.28, 3.76, 398.61);
                    yCoOrdinates = Arrays.asList(-54.32, 54.96, 47.81, 61.79, 103.155, 15.25, 173.18, 134.77, 11.71, -14.30, 10.54, -72.28, 15.05, 190.49);

                    dxCoOrdinates = Arrays.asList(486.04, 382.90, 475.78, 426.50, 434.44, 432.89, 403.65, 399.37, 397.11, 411.42, 422.34, 403.51, 403.14, -0.75);
                    dyCoOrdinates = Arrays.asList(-22.98, 57.22, 27.78, -5.28, 36.51, 46.48, -18.46, 45.17, -18.44, -30.87, 34.27, -91.10, 7.31, 183.72);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                } else if (subCategory.equals("garden")) {
                    xCoOrdinates = Arrays.asList(12.81, 6.78, -17.33, -98.58, -15.82, 16.20, 92.68, 1.50, -77.99, 94.19, -61.41, -103.61, 37.67, 130.42);
                    yCoOrdinates = Arrays.asList(-27.48, -36.89, 24.84, -58.73, 168.66, 130.26, 158.12, 129.87, 74.91, 166.02, 67.76, -76.31, 169.41, 119.0);

                    dxCoOrdinates = Arrays.asList(408.43, 462.67, 397.11, 453.62, 513.15, 464.93, 553.45, 436.91, 446.84, 434.98, 428.70, 391.08, 480.76, 447.23);
                    dyCoOrdinates = Arrays.asList(-30.11, -39.90, 34.63, -58.33, 137.03, -99.78, 203.47, -81.31, -36.14, -49.71, 73.79, 161.88, -79.81, -69.27);
                    imageBackground = Arrays.asList("single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1", "single_trending_1");

                }
            }
        }


        if (checkOrientation.equals("portrait")) {
            portraitCard.setVisibility(View.VISIBLE);
            landscapeCard.setVisibility(View.GONE);
            // selectedBackground.setBackgroundDrawable(background);
            Glide.with(this).load(thumbnailPath)
                    .placeholder(R.drawable.loading_verticle)
                    .into(selectedBackground);
        } else {
            portraitCard.setVisibility(View.GONE);
            landscapeCard.setVisibility(View.VISIBLE);
            // selectedBackgroundLand.setBackgroundDrawable(background);

            Glide.with(this).load(thumbnailPath)
                    .placeholder(R.drawable.loading)
                    .into(selectedBackgroundLand);
        }

        takePicture.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("takePicture", getScreenName());

                if (ContextCompat.checkSelfPermission(SelectImageActivity.this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectImageActivity.this, new String[]{Manifest.permission.CAMERA}, PERMISSION_CAMERA_REQUEST_CODE);
                } else {
                    launchCamera();
                }

            }
        });
        chooseImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("chooseImage", getScreenName());
                AnalyticsLogger.logEvent(SelectImageActivity.this, "photo_source_selected_frames_gallery", null);
               /* if (android.os.Build.VERSION.SDK_INT >= 32) {
                    if (ContextCompat.checkSelfPermission(SelectImageActivity.this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                        ActivityCompat.requestPermissions(SelectImageActivity.this, new String[]{Manifest.permission.READ_MEDIA_IMAGES}, REQUEST_STORAGE_PERMISSION);
                    } else {
                        Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        pickIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        pickIntent.setType("image/*");
                        //  Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        if (pickIntent.resolveActivity(getPackageManager()) != null) {
                            try {
                                startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                            } catch (ActivityNotFoundException e) {
                                Log.e("TAG", "Not Found.");
                            }
                        }
//                        finish();

                    }
                } else if (ContextCompat.checkSelfPermission(SelectImageActivity.this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(SelectImageActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, REQUEST_STORAGE_PERMISSION);
                } else {

                    Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    pickIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    pickIntent.setType("image/*");
                    //  Intent pickIntent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    if (pickIntent.resolveActivity(getPackageManager()) != null) {
                        try {
                            startActivityForResult(pickIntent, RESULT_LOAD_IMAGE);
                        } catch (ActivityNotFoundException e) {
                            Log.e("TAG", "Not Found.");
                        }
                    }

                }*/

                Intent intent = new Intent(SelectImageActivity.this, InAppGalleryActivity.class);
                intent.putExtra("faceChoice", 1);
                intent.putExtra("fromscreeenss","yes");
                startActivityForResult(intent, RESULT_LOAD_IMAGE);

            }
        });


    }

    public void launchCamera() {
        if (ContextCompat.checkSelfPermission(SelectImageActivity.this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            AnalyticsLogger.logEvent(SelectImageActivity.this, "photo_source_selected_frames_camera", null);
            File photo = null;
            try {
                photo = createImageFiles();
                Uri photoURI = FileProvider.getUriForFile(SelectImageActivity.this, getApplicationContext().getPackageName() + ".provider", photo);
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

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.d("checkImageeee1", "1111");
        if (requestCode == RESULT_LOAD_IMAGE && resultCode == RESULT_OK) {
            if (data != null && data.hasExtra("selected_image_uri")) {
                String uriString = data.getStringExtra("selected_image_uri");

                // Uri selectedImage = data.getData();
                Uri selectedImage = Uri.parse(uriString);
                if (selectedImage != null) {
                    //   String[] filePathColumn = {"_data"};
                    // Log.d("checkImageeee1", String.valueOf(selectedImage));
                    Uri imageUri = selectedImage;
                    String filePath = RealPathUtil.getPath(this, imageUri);
                    if (selectedImage != null) {
                        // Cursor cursor = getContentResolver().query(selectedImage, filePathColumn, null, null, null);

                        if (filePath != null) {
                            CommonMethods.getInstance().setFilePaths(filePath);
                            CommonMethods.getInstance().setSecondFilepath(filePath);
                            Bitmap b = null;
                            try {
                                if (imageUri != null) {
                                    b = convertBitmap(imageUri, true);
                                }
                            } catch (Exception e) {
                                System.out.println(e.getMessage());
                            }
                            //selcBitmap = b;
//                    analyzer();
                            EraseImage.getDataInstance().setPicKImage(b);


                            if (fromFeatureMain != null) {


                                if (fromFeatureMain.equals("DOUBLE")) {
                                    if (imageBackground != null) {
                                        if (xCoOrdinates != null && yCoOrdinates != null) {
                                            if (dxCoOrdinates != null && dyCoOrdinates != null) {
                                                CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));
                                                startActivity(new Intent(SelectImageActivity.this, DoubleFrameActivity.class)
                                                        .putExtra("POSITION", position)
                                                        .putExtra("fromFea", fromMain)
                                                        .putExtra("NAME", posName)
                                                        .putExtra("xValue", xCoOrdinates.get(position))
                                                        .putExtra("yValue", yCoOrdinates.get(position))
                                                        .putExtra("dxValue", dxCoOrdinates.get(position))
                                                        .putExtra("dyValue", dyCoOrdinates.get(position)));
                                                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            }
                                        }
                                    }

                                } else if (fromFeatureMain.equals("SINGLE")) {

                                    if (imageBackground != null) {
                                        if (xCoOrdinates != null && yCoOrdinates != null) {
                                            CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));
                                            if (checkOrientation.equals("portrait")) {
                                                startActivity(new Intent(SelectImageActivity.this, SinglePortFrameActivity.class)
                                                        .putExtra("POSITION", position)
                                                        .putExtra("fromFea", fromMain)
                                                        .putExtra("NAME", posName)
                                                        .putExtra("xValue", xCoOrdinates.get(position))
                                                        .putExtra("yValue", yCoOrdinates.get(position)));
                                            } else {
                                                startActivity(new Intent(SelectImageActivity.this, SingleFrameActivity.class)
                                                        .putExtra("POSITION", position)
                                                        .putExtra("fromFea", fromMain)
                                                        .putExtra("NAME", posName)
                                                        .putExtra("xValue", xCoOrdinates.get(position))
                                                        .putExtra("yValue", yCoOrdinates.get(position)));
                                                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                            }
                                        }
                                    }


                                } else {
                                    if (fromFeatureMain.equals("BLEND")) {
                                        if (checkOrientation.equals("portrait")) {
                                            startActivity(new Intent(SelectImageActivity.this, OccationEdit.class)
                                                    .putExtra("POSITION", position)
                                                    .putExtra("fromFea", fromMain)
                                                    .putExtra("NAME", posName));
                                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                        } else {
                                            startActivity(new Intent(SelectImageActivity.this, EditScreen.class)
                                                    .putExtra("POSITION", position)
                                                    .putExtra("fromFea", fromMain)
                                                    .putExtra("NAME", posName));
                                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                                        }
                                    }

                                }

                            }
                        }


                    }

                }
            }
        }


        if (requestCode == CAMERA_REQUEST && resultCode == -1) {

            Bitmap b = BitmapFactory.decodeFile(photoData.getUriPath());
            String filePath = photoData.getUriPath();
            CommonMethods.getInstance().setFilePaths(filePath);
            CommonMethods.getInstance().setSecondFilepath(filePath);
            // selcBitmap = b;
//            analyzer();

            EraseImage.getDataInstance().setPicKImage(b);
            //assignBitmap(selcBitmap);
            if (fromFeatureMain != null) {
                if (fromFeatureMain.equals("DOUBLE")) {
                    if (imageBackground != null) {
                        if (xCoOrdinates != null && yCoOrdinates != null) {
                            if (dxCoOrdinates != null && dyCoOrdinates != null) {
                                CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));
                                startActivity(new Intent(SelectImageActivity.this, DoubleFrameActivity.class)
                                        .putExtra("POSITION", position)
                                        .putExtra("fromFea", fromMain)
                                        .putExtra("NAME", posName)
                                        .putExtra("xValue", xCoOrdinates.get(position))
                                        .putExtra("yValue", yCoOrdinates.get(position))
                                        .putExtra("dxValue", dxCoOrdinates.get(position))
                                        .putExtra("dyValue", dyCoOrdinates.get(position)));
                                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            }
                        }
                    }

                } else if (fromFeatureMain.equals("SINGLE")) {
                    if (imageBackground != null) {
                        if (xCoOrdinates != null && yCoOrdinates != null) {
                            Log.d("checkImageeee", imageBackground.get(position));
                            CommonMethods.getInstance().setSelectImageBack(imageBackground.get(position));
                            if (checkOrientation.equals("portrait")) {
                                startActivity(new Intent(SelectImageActivity.this, SinglePortFrameActivity.class)
                                        .putExtra("POSITION", position)
                                        .putExtra("fromFea", fromMain)
                                        .putExtra("NAME", posName)
                                        .putExtra("xValue", xCoOrdinates.get(position))
                                        .putExtra("yValue", yCoOrdinates.get(position)));
                            } else {
                                startActivity(new Intent(SelectImageActivity.this, SingleFrameActivity.class)
                                        .putExtra("POSITION", position)
                                        .putExtra("fromFea", fromMain)
                                        .putExtra("NAME", posName)
                                        .putExtra("xValue", xCoOrdinates.get(position))
                                        .putExtra("yValue", yCoOrdinates.get(position)));
                                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                            }
                        }
                    }

                } else {
                    if (fromFeatureMain.equals("BLEND")) {
                        if (checkOrientation.equals("portrait")) {
                            startActivity(new Intent(SelectImageActivity.this, OccationEdit.class)
                                    .putExtra("POSITION", position)
                                    .putExtra("fromFea", fromMain)
                                    .putExtra("NAME", posName));
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        } else {
                            startActivity(new Intent(SelectImageActivity.this, EditScreen.class)
                                    .putExtra("POSITION", position)
                                    .putExtra("fromFea", fromMain)
                                    .putExtra("NAME", posName));
                            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                        }
                    }

                }

            }


        }


    }


    public Bitmap convertBitmap(Uri uri, boolean fromCamera) {
        try {
            // Use BitmapFactory to decode the URI into a Bitmap
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);
            return bitmap;
            // return BitmapFactory.decodeStream(context.getContentResolver().openInputStream(uri));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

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
        AnalyticsLogger.logEvent(SelectImageActivity.this, "navigation_back_frames", null);
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }


    public void populateNativeAdView(NativeAd nativeAd, NativeAdView adView) {
        adView.setMediaView((MediaView) adView.findViewById(R.id.ad_media));

        // Set other ad assets.
        adView.setHeadlineView(adView.findViewById(R.id.ad_headline));
        adView.setBodyView(adView.findViewById(R.id.ad_body));
        adView.setCallToActionView(adView.findViewById(R.id.ad_call_to_action));
        adView.setIconView(adView.findViewById(R.id.ad_app_icon));
        adView.setPriceView(adView.findViewById(R.id.ad_price));
        adView.setStarRatingView(adView.findViewById(R.id.ad_stars));
        adView.setStoreView(adView.findViewById(R.id.ad_store));
        adView.setAdvertiserView(adView.findViewById(R.id.ad_advertiser));

        // The headline and mediaContent are guaranteed to be in every NativeAd.
        ((TextView) adView.getHeadlineView()).setText(nativeAd.getHeadline());
        adView.getMediaView().setMediaContent(nativeAd.getMediaContent());

        // These assets aren't guaranteed to be in every NativeAd, so it's important to
        // check before trying to display them.
        if (nativeAd.getBody() == null) {
            adView.getBodyView().setVisibility(View.GONE);
        } else {
            adView.getBodyView().setVisibility(View.GONE);
            ((TextView) adView.getBodyView()).setText(nativeAd.getBody());
        }

        if (nativeAd.getCallToAction() == null) {
            adView.getCallToActionView().setVisibility(View.INVISIBLE);
        } else {
            adView.getCallToActionView().setVisibility(View.VISIBLE);
            ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
        }

        if (nativeAd.getIcon() == null) {
            adView.getIconView().setVisibility(View.GONE);
        } else {
            ((ImageView) adView.getIconView()).setImageDrawable(
                    nativeAd.getIcon().getDrawable());
            adView.getIconView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getPrice() == null) {
            adView.getPriceView().setVisibility(View.GONE);
        } else {
            adView.getPriceView().setVisibility(View.GONE);
            ((TextView) adView.getPriceView()).setText(nativeAd.getPrice());
        }

        if (nativeAd.getStore() == null) {
            adView.getStoreView().setVisibility(View.GONE);
        } else {
            adView.getStoreView().setVisibility(View.GONE);
            ((TextView) adView.getStoreView()).setText(nativeAd.getStore());
        }

        if (nativeAd.getStarRating() == null) {
            adView.getStarRatingView().setVisibility(View.INVISIBLE);
        } else {
            ((RatingBar) adView.getStarRatingView())
                    .setRating(nativeAd.getStarRating().floatValue());
            adView.getStarRatingView().setVisibility(View.VISIBLE);
        }

        if (nativeAd.getAdvertiser() == null) {
            adView.getAdvertiserView().setVisibility(View.INVISIBLE);
        } else {
            ((TextView) adView.getAdvertiserView()).setText(nativeAd.getAdvertiser());
            adView.getAdvertiserView().setVisibility(View.VISIBLE);
        }

        // This method tells the Google Mobile Ads SDK that you have finished populating your
        // native ad view with this native ad.
        adView.setNativeAd(nativeAd);

        // Get the video controller for the ad. One will always be provided, even if the ad doesn't
        // have a video asset.
        VideoController vc = nativeAd.getMediaContent().getVideoController();

        // Updates the UI to say whether or not this ad has a video asset.
        if (vc.hasVideoContent()) {


            // Create a new VideoLifecycleCallbacks object and pass it to the VideoController. The
            // VideoController will call methods on this object when events occur in the video
            // lifecycle.
            vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
                @Override
                public void onVideoEnd() {
                    // Publishers should allow native ads to complete video playback before
                    // refreshing or replacing them with another ad in the same UI location.
                    super.onVideoEnd();
                }
            });
        } else {
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("onPauseeeee", "1");
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setUniversalAppOpen(true);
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