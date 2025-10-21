package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static android.content.ContentValues.TAG;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper.getAdSize;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.sObj;
import static java.lang.System.out;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.analytics.FirebaseAnalytics;

import com.vihas.naturephotoeditor.nature.photo.frames.editor.AppHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameAdapter;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.NewFrameBean;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.No_Ads_Activity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.RewardAdSingleton;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.cartoon.myTouch.MultiTouchListener2;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class ResultActivity extends BaseActivity {

    ImageView outputImage, back, dummy_outputImage;
    CardView save, enhanc;
    Dialog goBack;
    Dialog saving_image;
    public String savePath;
    String imagePath;
    public static String LASTSAVEIMAGE;
    RelativeLayout newZoomLayout;
    public MultiTouchListener2 multiTouchListener2m;
    Bitmap savedBitmap;
    String BASE_URL;
    Dialog loading_dialog;
    Dialog noServerDialog;
    Bitmap bitmap;
    Bitmap apiCartoonBitmap = null;
    boolean isEnhancerWorking;
    private Dialog watchRewaradDialog;
    private Dialog loadingADS;
    private RewardedAd mRewardedAd;
    boolean rewardShown;
    private static boolean canRewarded = false;
    private static boolean rewardVideoComplete = false;
    boolean IAPpurchaseUser;
    private SharedPreferences sharedPrefer;
    TextView standardDownload;
    LinearLayout watermarkClose;
    boolean isWaterMarkClose;
    ImageView watermark_close;
    String resultFrom;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_result);


        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setResultscreenOpen(false);
        }

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(ResultActivity.this, "save", getResources().getString(R.string.save_img_n));
            }
        }
        AnalyticsLogger.logEvent(ResultActivity.this, "ResultActivity", null);


        SharedPreferences sharedPreferences1 = getSharedPreferences("daily_limit", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences1.edit();
        int clickCount = sharedPreferences1.getInt("clickCount", 0);
        clickCount++;

        editor.putLong("lastClickTimestamp", System.currentTimeMillis());
        editor.putInt("clickCount", clickCount);
        editor.apply();
        if (!getIntent().hasExtra("isNotLicenced")) {

        }


        AnalyticsLogger.logEvent(this, "screen_view_result", null);

        IAPpurchaseUser = false;
        outputImage = findViewById(R.id.outputImage);
        dummy_outputImage = findViewById(R.id.dummy_outputImage);
        standardDownload = findViewById(R.id.standard_down);
        back = findViewById(R.id.backresult);
        save = findViewById(R.id.saveImage);
        watermark_close = findViewById(R.id.watermark_close);
        newZoomLayout = (RelativeLayout) findViewById(R.id.combineLayout);
        watermarkClose = findViewById(R.id.watermarkClose);
        if (standardDownload != null) {
            standardDownload.setSelected(true);
        }

        sharedPrefer = getSharedPreferences("SUBSCRIBE", this.MODE_PRIVATE);
        IAPpurchaseUser = sharedPrefer.getBoolean("ITEM_OWNED", false);


        if (CloudDatabase.getFirebase().getEnhanceUrlNew() != null) {
            if (!CloudDatabase.getFirebase().getEnhanceUrlNew().equals("")) {
                BASE_URL = CloudDatabase.getFirebase().getEnhanceUrlNew();
            }
        }

        if (IAPpurchaseUser) {
            isWaterMarkClose = true;
            watermarkClose.setVisibility(View.GONE);
        }

        watermarkClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("watermarkClose", getScreenName());
                AnalyticsLogger.logEvent(ResultActivity.this, "button_click_remove_watermark", null);
                watchAdtoremowatrmark();
            }
        });

        if (getIntent().hasExtra("isNotLicenced")) {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getSelectedImageUrl() != null) {
                    Glide.with(this).load(CommonMethods.getInstance().getSelectedImageUrl()).into(outputImage);
                    Glide.with(this).load(CommonMethods.getInstance().getSelectedImageUrl()).into(dummy_outputImage);
                }
            }
        } else {
            if (CommonMethods.getInstance() != null) {
                if (CommonMethods.getInstance().getResultBitmap() != null) {
                    savedBitmap = CommonMethods.getInstance().getResultBitmap();
                    if (savedBitmap != null) {
                        Glide.with(this).load(savedBitmap)
                                .into(outputImage);
                        Glide.with(this).load(savedBitmap)
                                .into(dummy_outputImage);
                    }
                }
            }
        }


        multiTouchListener2m = new MultiTouchListener2(this, newZoomLayout, newZoomLayout);
        newZoomLayout.setOnTouchListener(multiTouchListener2m);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("back", getScreenName());
                homeDialog();
            }
        });

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("save", getScreenName());
                AnalyticsLogger.logEvent(ResultActivity.this, "result_saved", null);
                if (!isWaterMarkClose) {
                    watermark_close.setVisibility(View.GONE);
                }
                savingImage();
                new saveAndGoimag().execute();
            }
        });

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().showInterstitialAd(this, "result");
                }
            }
        }

    }

    private void watchAdtoremowatrmark() {
        // logSaveActivityLogEvents("save_screen_remove_watermark_clicked");
        watchRewaradDialog = new Dialog(this);
        watchRewaradDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        watchRewaradDialog.setContentView(R.layout.ask_to_watch_ad_watermark_iap);
        watchRewaradDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        watchRewaradDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        watchRewaradDialog.getWindow().setGravity(Gravity.CENTER);
        watchRewaradDialog.setCancelable(true);

        watchRewaradDialog.show();

        ImageView cancel_dialog = watchRewaradDialog.findViewById(R.id.cancel_dialog);
        // TextView removeADPermanantly = watchRewaradDialog.findViewById(R.id.removeADPermanantly);
        CardView watchAdandremove = watchRewaradDialog.findViewById(R.id.watchAdandremove);
        CardView withoutEnhance = watchRewaradDialog.findViewById(R.id.without_enhance);
        ImageView rewardIcons = watchRewaradDialog.findViewById(R.id.reward_iconss);

        if (CloudDatabase.getFirebase().getRewardAtenhancer() != null) {
            if (CloudDatabase.getFirebase().getRewardAtenhancer().equals("true")) {
                // watchAdtoremowatrmark();
                // removeWaterMark();
            } else {
                //callProcessingreward();
                rewardIcons.setVisibility(View.GONE);
            }
        } else {
            rewardIcons.setVisibility(View.GONE);
        }


        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("cancel_dialog", getScreenName());
                watchRewaradDialog.dismiss();
            }
        });


        /*removeADPermanantly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                watchRewaradDialog.dismiss();

            }
        });*/
        withoutEnhance.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("Premiumbutton", getScreenName());
                watchRewaradDialog.dismiss();
                if (!IAPpurchaseUser) {
                    Intent intent = new Intent(ResultActivity.this, No_Ads_Activity.class);
                    intent.putExtra("fromAct", "filter");
                    startActivityForResult(intent, 113);
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }


            }
        });

        watchAdandremove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("watchAdandremove", getScreenName());
                if (CloudDatabase.getFirebase().getRewardToRemoveWaterMark() != null) {
                    if (CloudDatabase.getFirebase().getRewardToRemoveWaterMark().equals("true")) {
                        // watchAdtoremowatrmark();
                        removeWaterMark();
                    } else {
                        isWaterMarkClose = true;
                        watermarkClose.setVisibility(View.GONE);
                    }
                } else {
                    isWaterMarkClose = true;
                    watermarkClose.setVisibility(View.GONE);
                }
                watchRewaradDialog.dismiss();

            }
        });


    }

    public class saveAndGoimag extends AsyncTask<Void, Void, String> {
        @Override
        public String doInBackground(Void... voidArr) {
            ResultActivity result = ResultActivity.this;
            result.savePath = result.savePhoto();
            out.println(savePath);
            return "";
        }

        @Override
        public void onPreExecute() {
            super.onPreExecute();
        }

        @SuppressLint("WrongConstant")
        @Override
        public void onPostExecute(String str) {
            if (ResultActivity.this.savePath.equals("")) {
                Toast.makeText(ResultActivity.this, "Couldn't save photo, error", 0).show();
            } else {
                openNextActivity();
            }
        }
    }

    public String savePhoto() {
        String str = "";
        if (isWaterMarkClose) {


            if (savedBitmap != null) {
                try {
                /*outputImage.setDrawingCacheEnabled(true);
                outputImage.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);*/


                    Bitmap drawingCache = savedBitmap;//outputImage.getDrawingCache();
                    Log.d("bitmapHeight22", String.valueOf(drawingCache.getHeight()));
                    Log.d("bitmapWidth22", String.valueOf(drawingCache.getWidth()));

                    String str2 = "FS" + String.valueOf(System.currentTimeMillis()) + ".png";
                    File file = new File(pathtoSave());

                    setImagePath(file + "/" + str2);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file.getAbsolutePath() + File.separator + str2);
                    saveImageToGallery(this, file2);

                    try (FileOutputStream out = new FileOutputStream(file2)) {
                        drawingCache.compress(Bitmap.CompressFormat.PNG, 100, out);
                        str = file.getAbsolutePath() + File.separator + str2;
                        if (Build.VERSION.SDK_INT < 29) {
                            addImageGallery(str);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    // outputImage.setDrawingCacheEnabled(false);
                } catch (Exception unused) {
                }

                LASTSAVEIMAGE = str;
            } else {
                if (getIntent().hasExtra("isNotLicenced")) {
                    try {
                /*outputImage.setDrawingCacheEnabled(true);
                outputImage.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);*/
                        newZoomLayout.setDrawingCacheEnabled(true);
                        newZoomLayout.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);


                        Bitmap drawingCache = newZoomLayout.getDrawingCache();
                        Log.d("bitmapHeight22", String.valueOf(drawingCache.getHeight()));
                        Log.d("bitmapWidth22", String.valueOf(drawingCache.getWidth()));

                        String str2 = "FS" + String.valueOf(System.currentTimeMillis()) + ".png";
                        File file = new File(pathtoSave());

                        setImagePath(file + "/" + str2);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        File file2 = new File(file.getAbsolutePath() + File.separator + str2);
                        saveImageToGallery(this, file2);

                        try (FileOutputStream out = new FileOutputStream(file2)) {
                            drawingCache.compress(Bitmap.CompressFormat.PNG, 100, out);
                            str = file.getAbsolutePath() + File.separator + str2;
                            if (Build.VERSION.SDK_INT < 29) {
                                addImageGallery(str);
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        newZoomLayout.setDrawingCacheEnabled(false);
                    } catch (Exception unused) {
                    }

                    LASTSAVEIMAGE = str;
                }
            }
        } else {

            try {
                /*outputImage.setDrawingCacheEnabled(true);
                outputImage.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);*/
                newZoomLayout.setDrawingCacheEnabled(true);
                newZoomLayout.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);


                Bitmap drawingCache = newZoomLayout.getDrawingCache();
                Log.d("bitmapHeight22", String.valueOf(drawingCache.getHeight()));
                Log.d("bitmapWidth22", String.valueOf(drawingCache.getWidth()));

                String str2 = "FS" + String.valueOf(System.currentTimeMillis()) + ".png";
                File file = new File(pathtoSave());

                setImagePath(file + "/" + str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file.getAbsolutePath() + File.separator + str2);
                saveImageToGallery(this, file2);

                try (FileOutputStream out = new FileOutputStream(file2)) {
                    drawingCache.compress(Bitmap.CompressFormat.PNG, 100, out);
                    str = file.getAbsolutePath() + File.separator + str2;
                    if (Build.VERSION.SDK_INT < 29) {
                        addImageGallery(str);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                newZoomLayout.setDrawingCacheEnabled(false);
            } catch (Exception unused) {
            }

            LASTSAVEIMAGE = str;
        }


        return str;

    }


    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    /*public static String pathtoSave() {
        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Faceswap").getPath();
    }*/

    public String pathtoSave() {

        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Nature_Cartoon" + "/Cartoon").getPath();
    }

   /* public String saveCartoonPhoto() {

        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Nature_Cartoon" + "/CartoonPhoto").getPath();
    }*/

    public static String saveCartoonPhoto() {
        String SAVE_PATH = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath() : Environment.getExternalStorageDirectory().toString();
        return new File(SAVE_PATH + "/Faceswap").getPath();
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

    private void addImageGallery(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", str);
        contentValues.put("mime_type", "image/jpeg");
        getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public void openNextActivity() {
        if (saving_image.isShowing()) {
            saving_image.dismiss();
        }
        Intent intent = new Intent().setClass(this, SaveActivity.class);
        intent.putExtra("SAVED_IMG", savePath);
        intent.putExtra("fromEdit", "yesFromEdit");
        intent.putExtra("isRewadshow", rewardShown);
        startActivity(intent);
        finish();
    }

    public void savingImage() {
        saving_image = new Dialog(ResultActivity.this);
        saving_image.requestWindowFeature(Window.FEATURE_NO_TITLE);
        saving_image.setContentView(R.layout.save_image_dialog);
        saving_image.setCancelable(false);
        saving_image.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
        saving_image.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        saving_image.getWindow().setGravity(Gravity.CENTER);
        saving_image.show();
    }

    @Override
    public void onBackPressed() {
        if (!isEnhancerWorking) {
            homeDialog();
        }

    }

    private void homeDialog() {
        AnalyticsLogger.logEvent(this, "navigation_back_result", null);
        if (!isFinishing()) {
            LayoutInflater inflater = getLayoutInflater();
            View alertView = inflater.inflate(R.layout.dialog_confirmation, null);

            goBack = new BottomSheetDialog(this);
            goBack.setContentView(alertView);
            goBack.setCancelable(true);
            final CardView yes = goBack.findViewById(R.id.yesBtn);
            final CardView no = goBack.findViewById(R.id.noBtn);
            final FrameLayout frameLayout = goBack.findViewById(R.id.native_ad_confirmation);

            // final FrameLayout confirmNative = goBack.findViewById(R.id.native_ad_confirmation);

            //commonMethods.loadNativeAd(Result.this, confirmNative);
            if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
                if (NativeAdManager.getInstance() != null) {
//                    NativeAdManager.getInstance().showNativeAd("result", ResultActivity.this, frameLayout);
                    CustomNative.loadNativeAd(this, frameLayout, getResources().getString(R.string.result_back));
                } else {
                    if (frameLayout != null) {
                        frameLayout.setVisibility(View.GONE);
                    }
                }

            } else {
                if (frameLayout != null) {
                    frameLayout.setVisibility(View.GONE);
                }
            }

            yes.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("yes", getScreenName());
                    ResultActivity.super.onBackPressed();
                    finish();
                }
            });

            no.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("no", getScreenName());
                    goBack.dismiss();
                }
            });

            goBack.show();
        }

    }

    public class ApplyfilterToImageAsyncTask extends AsyncTask<Void, Integer, Bitmap> {

       /* Bitmap bitmap;
        Bitmap apiCartoonBitmap;*/


        @Override
        protected void onPreExecute() {
            loadingDialog();

        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            super.onProgressUpdate(values);
            int progress = values[0];
            String progressText = String.valueOf(progress);
        }

        @Override
        protected Bitmap doInBackground(Void... params) {
            if (BASE_URL != null) {
                try {
                    OkHttpClient client = new OkHttpClient.Builder().connectTimeout(1, TimeUnit.MINUTES).readTimeout(1, TimeUnit.MINUTES).build();

                    if (savedBitmap != null) {
                        Bitmap resizedBitmap = Bitmap.createScaledBitmap(savedBitmap, 720, 1280, true);
                        bitmap = resizedBitmap;
                    }

                    // Compress the bitmap
                    if (bitmap != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        // Convert to base64
                        String base64Image = Base64.encodeToString(byteArray, Base64.DEFAULT);
                        JSONObject jsonParams = new JSONObject();

                        jsonParams.put("in_img", base64Image);
                        jsonParams.put("fromApp", "NaturePhotoFrames");

                        RequestBody requestBody = RequestBody.create(MediaType.parse("application/json"), jsonParams.toString());

                        String completeUrl = BASE_URL;
                        //Log.d("baseeee_urlll",BASE_URL);

                        // Log.d(TAG, "completeUrl: " + completeUrl);
                        if (completeUrl != null) {
                            if ((completeUrl.contains("https")) || (completeUrl.contains("http"))) {
                                if (!completeUrl.equals("")) {
                                    Request request = new Request.Builder().url(completeUrl).addHeader("Content-Type", "application/json").post(requestBody).build();
                                    Response response = client.newCall(request).execute();
                                    int statusCode = response.code();
                                    System.out.println("HTTP Status Code: " + statusCode);
                                    if (response.isSuccessful()) {
                                        // Here response Handled
                                        String resp = response.body().string();
                                        JSONObject responseJson = new JSONObject(resp);
                                        String status = responseJson.getString("result");
                                        status = status.trim();
                                        byte[] decodedBytes = new byte[0];
                                        try {
                                            decodedBytes = Base64.decode(status, Base64.DEFAULT);

                                        } catch (IllegalArgumentException e) {
                                            e.printStackTrace();
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                        apiCartoonBitmap = BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {

                                                Log.d("bitmapHeight", String.valueOf(apiCartoonBitmap.getHeight()));
                                                Log.d("bitmapWidth", String.valueOf(apiCartoonBitmap.getWidth()));


                                                outputImage.setImageBitmap(apiCartoonBitmap);
                                            }
                                        });
                                    } else if (statusCode == 500) {
                                        runOnUiThread(new Runnable() {
                                            @Override
                                            public void run() {
                                                Log.d("issssssssu", "1");


                                                noServerFound();
                                            }
                                        });
                                    }
                                } else {
                                    runOnUiThread(new Runnable() {
                                        @Override
                                        public void run() {
                                            Log.d("issssssssu", "2");
                                            noServerFound();
                                        }
                                    });
                                }
                            } else {
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        Log.d("issssssssu", "3");
                                        noServerFound();
                                    }
                                });
                            }
                        }
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                    // 'noServerFound()' dialog on the main (UI) thread
                    Log.d(TAG, "doInBackground: " + e.getMessage());
                } catch (JSONException e) {
                    e.printStackTrace();
                    // 'noServerFound()' dialog on the main (UI) thread
                    Log.d(TAG, "doInBackground: " + e.getMessage());
                }
            } else {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Log.d("issssssssu", "4");

                        noServerFound();
                    }
                });
            }
            return apiCartoonBitmap;
        }

        @Override
        protected void onPostExecute(Bitmap bitmap) {
            isEnhancerWorking = false;
            if (!isFinishing()) {
                System.out.println(getStatus());
                if (bitmap != null) {
                    savedBitmap = bitmap;
                    //regenerate.setVisibility(View.GONE);

                    if (loading_dialog.isShowing()) {
                        loading_dialog.dismiss();
                    }
                    ViewGroup.LayoutParams layoutParams = save.getLayoutParams();
                    layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
                    save.setLayoutParams(layoutParams);

                } else {
                    Log.d("issssssssu", "5");
                    if (loading_dialog.isShowing()) {
                        loading_dialog.dismiss();
                    }
                    noServerFound();
                }
            }
        }
    }

    public void noServerFound() {
        if (isFinishing()) {
            return;
        }
        noServerDialog = new Dialog(this);
        noServerDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        noServerDialog.setContentView(R.layout.server_unavialblity);
        noServerDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        noServerDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        noServerDialog.getWindow().setGravity(Gravity.CENTER);
        noServerDialog.setCancelable(false);

        final TextView cancel_dialog = noServerDialog.findViewById(R.id.cancel_warning_dialog);

        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AnalyticsHelper.trackClick("cancel_dialog", getScreenName());
                noServerDialog.dismiss();
                // gotohome();
            }
        });

        noServerDialog.show();

    }


    private void loadingDialog() {


        loading_dialog = new Dialog(ResultActivity.this);
        loading_dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        loading_dialog.setContentView(R.layout.loading_dialog);
        loading_dialog.setCancelable(false);
        loading_dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
        loading_dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        loading_dialog.getWindow().setGravity(Gravity.CENTER);
        loading_dialog.show();
    }

    private void watchAdtoremowatrmarkS() {
        // logSaveActivityLogEvents("save_screen_remove_watermark_clicked");
        watchRewaradDialog = new Dialog(this);
        watchRewaradDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        watchRewaradDialog.setContentView(R.layout.ask_to_watch_ad_watermark_new);
        watchRewaradDialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        watchRewaradDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        watchRewaradDialog.getWindow().setGravity(Gravity.CENTER);
        watchRewaradDialog.setCancelable(true);

        watchRewaradDialog.show();

        ImageView cancel_dialog = watchRewaradDialog.findViewById(R.id.cancel_dialog);
        TextView removeADPermanantly = watchRewaradDialog.findViewById(R.id.removeADPermanantly);
        LinearLayout watchAdandremove = watchRewaradDialog.findViewById(R.id.watchAdandremove);

        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("cancel_dialog", getScreenName());
                watchRewaradDialog.dismiss();
            }
        });
        cancel_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("cancel_dialog", getScreenName());
                watchRewaradDialog.dismiss();
            }
        });

        removeADPermanantly.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AnalyticsHelper.trackClick("removeADPermanantly", getScreenName());

                watchRewaradDialog.dismiss();

            }
        });

        watchAdandremove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // fileValue = 1;
                AnalyticsHelper.trackClick("watchAdandremove", getScreenName());
                removeWaterMark();
                watchRewaradDialog.dismiss();

            }
        });


    }

    private void removeWaterMark() {
        //  logSaveActivityLogEvents("save_screen_remove_watermark_clicked_done");
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getRewardToRemoveWaterMark() != null) {
                if (CloudDatabase.getFirebase().getRewardToRemoveWaterMark().equals("true")) {
                    loadingAdDialog();
                    //loadingADS.show();
                    RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();

                    if (rewardAd != null) {
                        if (rewardAd.mRewardedAd != null) {
                            showRewardType(rewardAd.mRewardedAd);
                        } else {

                           // sObj.loadRewardAd();
                            if (CloudDatabase.getFirebase()!=null){
                                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                    rewardAd.loadRewardAdHigh(ResultActivity.this);
                                }
                                else {
                                    rewardAd.loadRewardAd(ResultActivity.this);
                                }
                            }

                            if (loadingADS != null) {
                                if (loadingADS.isShowing()) {
                                    loadingADS.dismiss();
                                }
                            }
                            isWaterMarkClose = true;
                            watermarkClose.setVisibility(View.GONE);


                        }
                    }




                            /*AdRequest adRequest = new AdRequest.Builder().build();
                            RewardedAd.load(ResultActivity.this, CloudDatabase.getFirebase().getAdReward(), adRequest, new RewardedAdLoadCallback() {
                                @Override
                                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                    Log.d(TAG, loadAdError.toString());
                                    mRewardedAd = null;
                                    if (loadingADS!=null){
                                        if (loadingADS.isShowing()){
                                            loadingADS.dismiss();
                                        }
                                    }
                                    isWaterMarkClose=true;
                                    watermarkClose.setVisibility(View.GONE);
                                    //regenerate.setVisibility(View.GONE);
                                }
                                @Override
                                public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                                    mRewardedAd = rewardedAd;
                                    Log.d(TAG, "Ad was loaded.");
                                    if (mRewardedAd != null) {
                                        mRewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                            @Override
                                            public void onAdClicked() {
                                                Log.d(TAG, "Ad was clicked.");
                                            }

                                            @Override
                                            public void onAdDismissedFullScreenContent() {
                                                Log.d(TAG, "Ad dismissed fullscreen content.");
                                                if (rewardVideoComplete && canRewarded) {
                                                } else {
                                                    rewardVideoComplete = false;
                                                    canRewarded = false;
                                                }
                                                mRewardedAd = null;
                                                rewardShown = true;

                                                if (loadingADS!=null){
                                                    if (loadingADS.isShowing()){
                                                        loadingADS.dismiss();
                                                    }
                                                }
                                                isWaterMarkClose=true;
                                                watermarkClose.setVisibility(View.GONE);
                                            }

                                            @Override
                                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                                Log.e(TAG, "Ad failed to show fullscreen content.");
                                                mRewardedAd = null;
                                                loadingADS.dismiss();

                                                if (loadingADS!=null){
                                                    if (loadingADS.isShowing()){
                                                        loadingADS.dismiss();
                                                    }
                                                }
                                                isWaterMarkClose=true;
                                                watermarkClose.setVisibility(View.GONE);
                                            }

                                            @Override
                                            public void onAdImpression() {
                                                // Called when an impression is recorded for an ad.
                                                Log.d(TAG, "Ad recorded an impression.");
                                            }

                                            @Override
                                            public void onAdShowedFullScreenContent() {
                                                // Called when ad is shown.
                                                Log.d(TAG, "Ad showed fullscreen content.");
                                            }
                                        });

                                        if (mRewardedAd != null) {
                                            Activity activityContext = ResultActivity.this;
                                            mRewardedAd.show(activityContext, new OnUserEarnedRewardListener() {
                                                @Override
                                                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                                                    Log.d(TAG, "The user earned the reward.");
                                                    canRewarded = true;
                                                    rewardVideoComplete = true;
                                                }
                                            });
                                        } else {
                                            Log.d(TAG, "The rewarded ad wasn't ready yet.");
                                            // loadingADS.dismiss();
                                            if (loadingADS!=null){
                                                if (loadingADS.isShowing()){
                                                    loadingADS.dismiss();
                                                }
                                            }

                                        }

                                    } else {
                                        if (loadingADS!=null){
                                            if (loadingADS.isShowing()){
                                                loadingADS.dismiss();
                                            }
                                        }

                           *//* if (savedBitmap!=null){
                                isEnhancerWorking=true;
                                new ApplyfilterToImageAsyncTask().execute();
                            }*//*
                                        isWaterMarkClose=true;
                                        watermarkClose.setVisibility(View.GONE);
                                    }
                                }
                            });*/
                } else {
                    if (loadingADS != null) {
                        if (loadingADS.isShowing()) {
                            loadingADS.dismiss();
                        }
                    }
                    isWaterMarkClose = true;
                    watermarkClose.setVisibility(View.GONE);

                }
            } else {
                if (loadingADS != null) {
                    if (loadingADS.isShowing()) {
                        loadingADS.dismiss();
                    }
                }
                isWaterMarkClose = true;
                watermarkClose.setVisibility(View.GONE);
            }
        }


    }


    private void showRewardType(RewardedAd mRewardedAdType) {
        if (mRewardedAdType != null) {

            if (loadingADS != null) {
                if (loadingADS.isShowing()) {
                    loadingADS.dismiss();
                }
            }
            RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();
            isWaterMarkClose = true;
            watermarkClose.setVisibility(View.GONE);

            Activity activity = ResultActivity.this;

            mRewardedAdType.show(activity, new OnUserEarnedRewardListener() {
                @Override
                public void onUserEarnedReward(@NonNull RewardItem rewardItem) {
                    canRewarded = true;
                    rewardVideoComplete = true;
                }
            });
            mRewardedAdType.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdDismissedFullScreenContent() {
                    if (rewardVideoComplete && canRewarded) {
                    } else {
                        rewardVideoComplete = false;
                        canRewarded = false;
                    }
                    if (rewardAd!=null){
                        rewardAd.mRewardedAd = null;
                        // sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(ResultActivity.this);
                            }
                            else {
                                rewardAd.loadRewardAd(ResultActivity.this);
                            }
                        }
                    }

                }

                @Override
                public void onAdFailedToShowFullScreenContent(AdError adError) {
                    if (rewardAd!=null){
                        rewardAd.mRewardedAd = null;
                        // sObj.loadRewardAd();
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                rewardAd.loadRewardAdHigh(ResultActivity.this);
                            }
                            else {
                                rewardAd.loadRewardAd(ResultActivity.this);
                            }
                        }
                    }

                }
            });
        } else {
            if (loadingADS != null) {
                if (loadingADS.isShowing()) {
                    loadingADS.dismiss();
                }
            }
            isWaterMarkClose = true;
            watermarkClose.setVisibility(View.GONE);
        }
    }

    public void loadingAdDialog() {
        if (!isFinishing()) {
            loadingADS = new Dialog(ResultActivity.this);
            loadingADS.requestWindowFeature(Window.FEATURE_NO_TITLE);
            loadingADS.setContentView(R.layout.loadingad_dialog);
            loadingADS.setCancelable(true);
            loadingADS.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, MATCH_PARENT);
            loadingADS.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            loadingADS.getWindow().setGravity(Gravity.CENTER);
            loadingADS.show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 112) {

           /* if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    AppHelper.displaAMInterstitial(ResultActivity.this);
                }
            }*/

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