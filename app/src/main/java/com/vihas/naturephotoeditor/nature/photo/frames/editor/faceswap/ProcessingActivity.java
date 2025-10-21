package com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.mFirebaseAnalytics;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.BaseActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CommonMethods;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.EditScreen;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.Home;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.LocaleHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.R;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;

import java.io.ByteArrayOutputStream;

public class ProcessingActivity extends BaseActivity {
    ImageView userImageProcess;
    Bitmap userBitmap;

    String userSelectedImageName;
    String userImageName;

    private ApiHandler apiHandler;
    private NativeAd nativeAd;

    private NetworkChangeReceiver networkChangeReceiver;
    private BottomSheetDialog noInternetBottomSheet;
    private boolean isEnhance;

    Dialog faceIssue;
    TextView loadingText;
    ImageView processingGig;
    FrameLayout native_ad_processing;
    public static ProcessingActivity processingInstace;


    private BroadcastReceiver abortedReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            String imageName = intent.getStringExtra("image_name");
            aborted();
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE);
        setContentView(R.layout.activity_processing);

        processingInstace = this;
        AnalyticsLogger.logEvent(ProcessingActivity.this, "ProcessingActivity", null);

        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getEnableScreenInterstitials() != null) {
                if (CloudDatabase.getFirebase().getEnableScreenInterstitials().equals("true")) {
                    InterstitialAdManager.getInstance().loadInterstitialAdFallback(ProcessingActivity.this, getResources().getString(R.string.result_inter_high), getResources().getString(R.string.result_inter_n), "result", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                }
            }
        }

        /*if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            if (NativeAdManager.getInstance() != null && CloudDatabase.getFirebase().getAdNative() != null) {
                NativeAdManager.getInstance().preloadNativeAd(ProcessingActivity.this, "result", CloudDatabase.getFirebase().getAdNative());
            }
        }*/

        loadingText = (TextView) findViewById(R.id.loading_text);
        processingGig = findViewById(R.id.processing);

        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setFCMcome(true);
            CommonMethods.getInstance().setFCMnotCome(true);
            CommonMethods.getInstance().setProcessingScreenminmz(true);
            CommonMethods.getInstance().setResultscreenOpen(true);
        }

        AnalyticsLogger.logEvent(this, "screen_view_processing", null);

        Glide.with(this).load(R.drawable.processing).into(processingGig);

        networkChangeReceiver = new NetworkChangeReceiver();
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeReceiver, filter);

        LocalBroadcastManager.getInstance(this).registerReceiver(abortedReceiver, new IntentFilter("aborted_notifications"));

        if (getIntent().hasExtra("isEnahnce")) {
            isEnhance = getIntent().getBooleanExtra("isEnahnce", false);
            Log.d("checkIsboolean3", String.valueOf(isEnhance));
        }

        userImageProcess = findViewById(R.id.userImageProcess);

        native_ad_processing = findViewById(R.id.native_ad_processing);

        if (getIntent().hasExtra("faceCountValue")) {
            int faceCountValue = getIntent().getIntExtra("faceCountValue", 0);
            if (faceCountValue == 1) {
                Glide.with(this).load(CommonMethods.getInstance().getUserImagePathOne()).into(userImageProcess);
            } else {
                if (CommonMethods.getInstance().getSelectedBitmapface() != null) {
                    userBitmap = CommonMethods.getInstance().getSelectedBitmapface();
                    Glide.with(this)
                            .load(userBitmap)
                            .into(userImageProcess);
                }
            }
        }

        if (CommonMethods.getInstance().getUserImageFinalPath() != null) {
            userImageName = CommonMethods.getInstance().getUserImageFinalPath();
        }

        if (CommonMethods.getInstance().getUserSelectedImageName() != null) {
            userSelectedImageName = CommonMethods.getInstance().getUserSelectedImageName();
        }

        if (CloudDatabase.getFirebase() != null && CloudDatabase.getFirebase().getShowNativeAd() != null && CloudDatabase.getFirebase().getShowNativeAd().equals("true")) {
            CustomNative.loadNativeAd(this, native_ad_processing, getResources().getString(R.string.processing_n));
        } else {
            if (native_ad_processing != null) {
                native_ad_processing.setVisibility(View.GONE);
            }
        }

        new NetworkTask().execute();

    }

    public void addLoadingText() {
        if (loadingText != null) {
            loadingText.setText(R.string.processing_notify);
        }
    }

    private class NetworkTask extends AsyncTask<Void, Void, String> {

        @Override
        protected void onPreExecute() {
        }

        @Override
        protected String doInBackground(Void... voids) {
            if (CloudDatabase.getFirebase().getFaceSwapUrl() != null) {
                if (!CloudDatabase.getFirebase().getFaceSwapUrl().equals("")) {
                    String apiUrl = CloudDatabase.getFirebase().getFaceSwapUrl();
                    apiHandler = ApiHandler.getInstance(apiUrl);
                    String id = "string";
                    String type = "string";
                    String from = "NaturePhotoFramesandEditor";
                    if (userImageName != null && !userImageName.isEmpty() && userSelectedImageName != null && !userSelectedImageName.isEmpty()) {
                        apiHandler.makeRequest(userImageName, userSelectedImageName, id, type, from, isEnhance, ProcessingActivity.this);
                    }
                }
            }
            return null;
        }

        @Override
        protected void onPostExecute(String result) {
        }
    }

    public static String convertBitmapToBase64(Bitmap bitmap) {
        if (bitmap != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            return Base64.encodeToString(byteArray, Base64.NO_WRAP);
        } else {
            return "Hello";
        }
    }

    private class NetworkChangeReceiver extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (!NetworkUtils.isNetworkAvailable(context)) {
                if (!isFinishing()) {
                    noInternetDialog();
                }
            } else {
                if (noInternetBottomSheet != null && noInternetBottomSheet.isShowing()) {
                    noInternetBottomSheet.dismiss();
                }
            }
        }
    }

    private void noInternetDialog() {
        if (isFinishing()) {
            return;
        }
        if (noInternetBottomSheet != null && noInternetBottomSheet.isShowing()) {
            if (noInternetBottomSheet.getWindow() != null && noInternetBottomSheet.getWindow().getDecorView().getParent() != null) {
                noInternetBottomSheet.dismiss();
            }
        } else {
            noInternetBottomSheet = new BottomSheetDialog(this);
            noInternetBottomSheet.setContentView(R.layout.no_internet_dialog);
            noInternetBottomSheet.setCancelable(false);
            TextView turnOnButton = noInternetBottomSheet.findViewById(R.id.turnOnButton);
            if (noInternetBottomSheet != null) {
                noInternetBottomSheet.show();
            }
            if (turnOnButton != null) {
                turnOnButton.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        AnalyticsHelper.trackClick("turnOnButton", getScreenName());
                        Intent intent = new Intent(android.provider.Settings.ACTION_DATA_ROAMING_SETTINGS);
                        startActivity(intent);
                    }
                });
            }
        }
    }

    @Override
    public void onBackPressed() {
        // super.onBackPressed();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(networkChangeReceiver);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(abortedReceiver);
    }

    public void aborted() {
        Log.d("checkbroadcastttt", "true");
        if (!(isFinishing())) {
            if (CommonMethods.getInstance() != null) {
                CommonMethods.getInstance().setResultscreenOpen(false);
            }

            faceIssue = new Dialog(this);
            faceIssue.requestWindowFeature(Window.FEATURE_NO_TITLE);
            faceIssue.setContentView(R.layout.dialog_face_issue);
            faceIssue.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            faceIssue.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            faceIssue.getWindow().setGravity(Gravity.CENTER);
            faceIssue.setCancelable(false);
            faceIssue.show();

            final TextView cancel_dialog = faceIssue.findViewById(R.id.ok_no_faces_issue);
            cancel_dialog.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AnalyticsHelper.trackClick("cancel_dialog", getScreenName());
                    if (faceIssue.isShowing()) {
                        faceIssue.dismiss();
                    }
                    if (CommonMethods.getInstance() != null) {
                        CommonMethods.getInstance().setFCMcome(false);
                        CommonMethods.getInstance().setFCMnotCome(false);
                        finish();
                        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                        finish();
                    }
                }
            });
        }
    }

}