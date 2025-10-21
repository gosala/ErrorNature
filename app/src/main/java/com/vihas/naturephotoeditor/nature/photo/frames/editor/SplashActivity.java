package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static android.content.ContentValues.TAG;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative.populateUnifiedNativeAdView;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnAdInspectorClosedListener;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.UserMessagingPlatform;
import com.google.firebase.BuildConfig;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.LanguageSelectionActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.activity.No_Ads_Activity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.CustomNative;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.GoogleMobileAdsConsentManager;
//import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAd;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAdManagerDynamic;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.NativeAdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.RewardAdSingleton;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.AbortedActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.ResultActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.SaveActivity;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.ProductPrice;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.iap.SubcriptionServices;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.onboarding.CachedNativeAd;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.utils.AnalyticsLogger;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SplashActivity extends BaseActivity {
    private static final String TAG = SplashActivity.class.getSimpleName();
    public static boolean visited;
    public static FirebaseAnalytics mFirebaseAnalytics;
    public static String[] localCordinates = new String[]{"650;150", "860;130", "625;175", "595;175", "330;150", "485;270", "485;180", "830;175", "625;200", "625;230"};
    public static ArrayList<Object> singleFramesList = new ArrayList<>();
    public static ArrayList<Object> greetngsFramesList = new ArrayList<>();
    public static List<String> nameOfcategories = new ArrayList<>();
    public static List<Object> categoryList = new ArrayList<>();
//    public static List<Object> BlendList = new ArrayList<>();
    public static ArrayList<BlendBean> BlendList=new ArrayList<>();
    public static List<String> WaterfallList = new ArrayList<>();
    public static List<String> BeachList = new ArrayList<>();
    public static List<String> BikeList = new ArrayList<>();
    public static List<String> GardenList = new ArrayList<>();
    public static List<String> MountainList = new ArrayList<>();
    public static List<String> VillageList = new ArrayList<>();
    public static List<String> godList = new ArrayList<>();
    public static List<Object> doubleCategoryList = new ArrayList<>();
    public static List<String> successIds = new ArrayList<>();
    public static SplashActivity sObj;
    public static SharedPreferences sharedPrefer;
    static ArrayList<Object> doubleFramesList = new ArrayList<>();
    static ArrayList<Object> occasionFramesList = new ArrayList<>();
    public ArrayList<String> productIdList = new ArrayList<>();
    Locale myLocale;
    TextView loading;
    FirebaseRemoteConfig remoteConfig;
    ProgressBar progressBar;
    TextView start_but;
    SubcriptionServices subcriptionServices;
    ProductPrice productPrice;
    String blendSJson = "[\n" + "\t{\"catName\" : \"Trending\", \"catCount\" : \"20\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_blend_\"},\n" + "\t{\"catName\" : \"Mountain\", \"catCount\" : \"12\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" + "\t{\"catName\" : \"Cake\", \"catCount\" : \"12\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" + "\t{\"catName\" : \"Bike\", \"catCount\" : \"12\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" + "\t{\"catName\" : \"Cup\", \"catCount\" : \"12\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" + "\t{\"catName\" : \"village\", \"catCount\" : \"12\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" + "\t{\"catName\" : \"Beach\", \"catCount\" : \"12\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" + "\t{\"catName\" : \"Hoarding\", \"catCount\" : \"12\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" + "\t{\"catName\" : \"Waterfall\", \"catCount\" : \"12\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" + "\t{\"catName\" : \"Wild\", \"catCount\" : \"12\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" + "\t{\"catName\" : \"Romantic\", \"catCount\" : \"12\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" + "\t{\"catName\" : \"Garden\", \"catCount\" : \"12\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" + "]";
    private FirebaseAuth natureAuth;
    boolean isInterstitialadLoaded;
    private boolean adspurchased;
    private ConsentInformation consentInformation;
    private FrameLayout adAtSplash;
    GoogleMobileAdsConsentManager googleMobileAdsConsentManager;
    boolean firebaseDataLoaded;
    public static boolean isFirstTime;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        preferences = getSharedPreferences("launching", Context.MODE_PRIVATE);
        editor = preferences.edit();
        isFirstTime = preferences.getBoolean("isFirstTime", true);

        AnalyticsLogger.logEvent(SplashActivity.this, "SplashScreen", null);
        startSplash();




    }

//    public void startSplash() {
//        if (CommonMethods.getInstance() != null) {
//            CommonMethods.getInstance().setProcessingScreenminmz(false);
//        }
//        adAtSplash = findViewById(R.id.adAtSplash);
//        loading = findViewById(R.id.loading);
//        progressBar = findViewById(R.id.progress_bar);
//        start_but = findViewById(R.id.start_but);
//        sObj = this;
//        subcriptionServices = new SubcriptionServices(SplashActivity.this, (Activity) SplashActivity.this);
//        productPrice = new ProductPrice(SplashActivity.this);
//        productIdList.clear();
//        if (productIdList != null) {
//            productIdList.add("weekly_sub_id");
//            productIdList.add("monthly_sub_id");
//            productIdList.add("yearly_sub_id");
//        }
//        if (checkInternetConnection()) {
//
//            loadAppCheckFcmTokens();
//            new Thread(new Runnable() {
//                @Override
//                public void run() {
//                    ConsentRequestParameters params = new ConsentRequestParameters.Builder().build();
//                    consentInformation = UserMessagingPlatform.getConsentInformation(SplashActivity.this);
//                    consentInformation.requestConsentInfoUpdate(SplashActivity.this, params, () -> {
//                        UserMessagingPlatform.loadAndShowConsentFormIfRequired(SplashActivity.this, loadAndShowError -> {
//                            if (loadAndShowError != null) {
//                                Log.w(TAG, String.format("%s: %s", loadAndShowError.getErrorCode(), loadAndShowError.getMessage()));
//                                Log.d("checkkkkkkk11", "yes");
//                            }
//                        });
//                    }, requestConsentError -> {
//                        Log.w(TAG, String.format("%s: %s", requestConsentError.getErrorCode(), requestConsentError.getMessage()));
//                        Log.d("checkkkkkkk33", "yes");
//                    });
//                    googleMobileAdsConsentManager = GoogleMobileAdsConsentManager.getInstance(getApplicationContext());
//                    googleMobileAdsConsentManager.gatherConsent(
//                            SplashActivity.this,
//                            consentError -> {
//                                if (consentError != null) {
//                                    Log.w(TAG, String.format("%s: %s", consentError.getErrorCode(), consentError.getMessage()));
//                                }
//
//                                if (googleMobileAdsConsentManager.canRequestAds()) {
//                                }
//
//                                if (googleMobileAdsConsentManager.isPrivacyOptionsRequired()) {
//                                    invalidateOptionsMenu();
//                                }
//                            });
//                    MobileAds.initialize(SplashActivity.this, new OnInitializationCompleteListener() {
//                        @Override
//                        public void onInitializationComplete(InitializationStatus initializationStatus) {
//                        }
//                    });
//                    FirebaseApp.initializeApp(SplashActivity.this);
//                    mFirebaseAnalytics = FirebaseAnalytics.getInstance(SplashActivity.this);
//                    if (isPrivateDnsEnabled()) {
//                        Bundle bundle = new Bundle();
//                        bundle.putString("AdBlockerDetected", "true");
//                        if (mFirebaseAnalytics != null) {
//                            mFirebaseAnalytics.logEvent("AdBlockerUsage", bundle);
//                        }
//                    }
//                    AnalyticsLogger.logEvent(SplashActivity.this, "screen_view_splash", null);
//                }
//            }).start();
//            if (productPrice != null) {
//                if (productIdList != null && productIdList.size() > 0) {
//                    productPrice.establishConnection(SplashActivity.this, productIdList);
//                }
//            }
//            adspurchased = checkIAP();
//            if (adspurchased) {
//                adAtSplash.setVisibility(INVISIBLE);
//                CommonMethods.getInstance().disableAds();
//                CommonMethods.getInstance().setUniversalAppOpen(false);
//            } else {
//                // loadNativeAd(this, adAtSplash, getResources().getString(R.string.splash_bottom));
//            }
//            assignDefaultValues();
//        } else {
//            Toast.makeText(SplashActivity.this, "No Internet Connection", Toast.LENGTH_SHORT).show();
//        }
//    }

    // Declare once in your activity (reuse it)


    private void startSplash() {
        if (CommonMethods.getInstance() != null) {
            CommonMethods.getInstance().setProcessingScreenminmz(false);
        }

        // Views
        adAtSplash = findViewById(R.id.adAtSplash);
        loading = findViewById(R.id.loading);
        progressBar = findViewById(R.id.progress_bar);
        start_but = findViewById(R.id.start_but);
        sObj = this;

        // Services
        subcriptionServices = new SubcriptionServices(this, this);
        productPrice = new ProductPrice(this);

        // Product IDs
        productIdList.clear();
        Collections.addAll(productIdList, "weekly_sub_id", "monthly_sub_id", "yearly_sub_id");

        if (!checkInternetConnection()) {
            AnalyticsLogger.logEvent(this, "no_internet_connection", null);
            Toast.makeText(this, getString(R.string.No_Internet_Connection), Toast.LENGTH_SHORT).show();
            return;
        }


        // Consent gathering
        executor.execute(() -> {
            ConsentRequestParameters params = new ConsentRequestParameters.Builder().build();
            consentInformation = UserMessagingPlatform.getConsentInformation(this);

            consentInformation.requestConsentInfoUpdate(this, params,
                    () -> UserMessagingPlatform.loadAndShowConsentFormIfRequired(this, loadAndShowError -> {
                        if (loadAndShowError != null) {
                            Log.w(TAG, String.format("%s: %s",
                                    loadAndShowError.getErrorCode(), loadAndShowError.getMessage()));
                        }
                    }),
                    requestConsentError -> Log.w(TAG, String.format("%s: %s",
                            requestConsentError.getErrorCode(), requestConsentError.getMessage()))
            );

            googleMobileAdsConsentManager = GoogleMobileAdsConsentManager.getInstance(getApplicationContext());
            googleMobileAdsConsentManager.gatherConsent(this, consentError -> {
                if (consentError != null) {
                    Log.w(TAG, String.format("%s: %s",
                            consentError.getErrorCode(), consentError.getMessage()));
                }
                if (googleMobileAdsConsentManager.isPrivacyOptionsRequired()) {
                    runOnUiThread(this::invalidateOptionsMenu);
                }
            });
        });

        // Mobile Ads init
        executor.execute(() ->
                MobileAds.initialize(this, initializationStatus ->
                        Log.d(TAG, "MobileAds initialized")
                )
        );

        FirebaseApp.initializeApp(this);
        mFirebaseAnalytics = FirebaseAnalytics.getInstance(this);

        loadAppCheckFcmTokens(); // Safe to call on main thread

        // Firebase + Analytics
        executor.execute(() -> {

            if (isPrivateDnsEnabled()) {
                Bundle bundle = new Bundle();
                bundle.putString("AdBlockerDetected", "true");
                if (mFirebaseAnalytics != null) {
                    mFirebaseAnalytics.logEvent("AdBlockerUsage", bundle);
                }
            }

            AnalyticsLogger.logEvent(this, "screen_view_splash", null);
        });

        executor.execute(() -> {
            if (productPrice != null && productIdList != null && !productIdList.isEmpty()) {
                productPrice.establishConnection(this, productIdList);
            }
        });

        adspurchased = checkIAP();
        if (adspurchased) {
            adAtSplash.setVisibility(View.INVISIBLE);
            CommonMethods.getInstance().disableAds();
            CommonMethods.getInstance().setUniversalAppOpen(false);
        } else {
            // loadNativeAd(this, adAtSplash, getResources().getString(R.string.splash_bottom));
        }

        // Default values
        assignDefaultValues(); // Still safe on main thread
    }


    public void loadNativeAd(Context context, FrameLayout frameLayout, String AdId) {
        if (context == null || frameLayout == null) return;
        String adId = null;
        adId = AdId;
        Log.d("NativeAd", " CustomNative: ");
        AdLoader.Builder builder = new AdLoader.Builder(context, adId);
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(NativeAd nativeAd) {
                AnalyticsLogger.logEvent(SplashActivity.this, "splash_native_low_show", null);
                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                populateUnifiedNativeAdView(nativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.setBackground(null);
                frameLayout.setVisibility(VISIBLE);
                frameLayout.addView(adView);
            }
        });
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                Log.d("NativeAd", "Ad failed to load: " + loadAdError.getMessage());
                frameLayout.setVisibility(INVISIBLE);
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public void loadNativeAdHigh(Context context, FrameLayout frameLayout, String AdId, String AdIdall) {
        if (context == null || frameLayout == null) return;
        String adId = null;
        adId = AdId;
        Log.d("NativeAd", " CustomNative: ");
        AdLoader.Builder builder = new AdLoader.Builder(context, adId);
        builder.forNativeAd(new NativeAd.OnNativeAdLoadedListener() {
            @Override
            public void onNativeAdLoaded(NativeAd nativeAd) {
                AnalyticsLogger.logEvent(SplashActivity.this, "splash_native_high_show", null);
                LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                NativeAdView adView = (NativeAdView) inflater.inflate(R.layout.unified_ad, null);
                populateUnifiedNativeAdView(nativeAd, adView);
                frameLayout.removeAllViews();
                frameLayout.setBackground(null);
                frameLayout.setVisibility(VISIBLE);
                frameLayout.addView(adView);
            }
        });
        VideoOptions videoOptions = new VideoOptions.Builder().setStartMuted(true).build();
        NativeAdOptions adOptions = new NativeAdOptions.Builder().setVideoOptions(videoOptions).build();
        builder.withNativeAdOptions(adOptions);
        AdLoader adLoader = builder.withAdListener(new AdListener() {
            @Override
            public void onAdFailedToLoad(LoadAdError loadAdError) {
                Log.d("NativeAd", "Ad failed to load: " + loadAdError.getMessage());
                loadNativeAd(context, frameLayout, AdIdall);
            }
        }).build();
        adLoader.loadAd(new AdRequest.Builder().build());
    }

    public boolean isPrivateDnsEnabled() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            Network network = connectivityManager.getActiveNetwork();
            if (network != null) {
                LinkProperties linkProperties = connectivityManager.getLinkProperties(network);
                if (linkProperties != null) {
                    String privateDnsServerName = null;
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                        privateDnsServerName = linkProperties.getPrivateDnsServerName();
                    }
                    return privateDnsServerName != null;
                }
            }
        }
        return false;
    }

    public boolean checkInternetConnection() {
        boolean connected = false;
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            try {
                connected = connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_MOBILE).getState() == NetworkInfo.State.CONNECTED || connectivityManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI).getState() == NetworkInfo.State.CONNECTED;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return connected;
    }

    private void preparData() {
        greetngsFramesList.clear();
        doubleFramesList.clear();
        if (CloudDatabase.getFirebase().getPromoImgSingle() != null) {
            if (!CloudDatabase.getFirebase().getPromoImgSingle().equals("")) {
                singleFramesList.add(CloudDatabase.getFirebase().getPromoImgSingle());
                doubleFramesList.add(CloudDatabase.getFirebase().getPromoImgDouble());
                greetngsFramesList.add(CloudDatabase.getFirebase().getPromoImgBlend());
            }
        }
        for (int j = 1; j <= 10; j++) {
            singleFramesList.add("single_" + j);
        }
        for (int j = 1; j <= 20; j++) {
            doubleFramesList.add("double_" + j);
        }
        for (int j = 1; j <= 2; j++) {
            greetngsFramesList.add("aapthi_blend_" + j);
        }
        System.out.println("https: " + "DON");
    }

    private void assignDefaultValues() {
        try {
            JSONObject defaultJson = new JSONObject("{\n" + "            \"AdRotationPolicy\": \"true\",\n" + "            \"AdRotationPolicyNative\": \"true\",\n" + "            \"InterstitialOnlyFB\": \"false\",\n" + "            \"InterstitialOnlyGoogle\": \"false\",\n" + "            \"NativeOnlyFB\": \"false\",\n" + "            \"NativeOnlyGoogle\": \"false\",\n" + "            \"EnableWatermarkReward\": \"false\",\n" + "            \"OurApps\": {\n" + "            \"ourApp1Link\": \"https://play.google.com/store/apps/developer?id=Hangover+Studios\",\n" + "            \"ourApp1icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/mobile.png\",\n" + "            \"ourApp2Link\": \"https://play.google.com/store/apps/developer?id=Hangover+Studios\",\n" + "            \"ourApp2icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/mobile.png\",\n" + "            \"ourApp3Link\": \"https://play.google.com/store/apps/developer?id=Deeku+Apps\",\n" + "            \"ourApp3icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/ryan/calendar.png\",\n" + "            \"ourApp4Link\": \"https://play.google.com/store/apps/developer?id=Golden+Eagle+Apps\",\n" + "            \"ourApp4icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/dlinfo.png\",\n" + "            \"ourApp5Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp5icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/suntuz/village.png\",\n" + "            \"ourApp6Link\": \"https://play.google.com/store/apps/developer?id=Hangover+Studios\",\n" + "            \"ourApp6icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/suntuz/funlearn.png\",\n" + "            \"ourApp7Link\": \"https://play.google.com/store/apps/developer?id=Hangover+Studios\",\n" + "            \"ourApp7icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/suntuz/vehicleinfo.png\",\n" + "            \"ourApp8Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp8icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/suntuz/age.png\",\n" + "            \"ourApp9Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp9icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/business.png\"\n" + "            },\n" + "            \"OurAppsInterstitial\": {\n" + "            \"ourApp1Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp1icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp2Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp2icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp3Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp3icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp4Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp4icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp5Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp5icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp6Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp6icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp7Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp7icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp8Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp8icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\",\n" + "            \"ourApp9Link\": \"https://play.google.com/store/apps/details?id=com.vihasapps.rtovehicleinformationapp.vehicleregistrationdetails.vehicleinfo.rtovehicledetail\",\n" + "            \"ourApp9icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/gadi/interstitial/rtogame.png\"\n" + "            },\n" + "            \"OurAppsSlides\": {\n" + "            \"ourApp1Link\": \"https://play.google.com/store/apps/developer?id=Manogna+Apps\",\n" + "            \"ourApp1icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/mobile.png\",\n" + "            \"ourApp2Link\": \"https://play.google.com/store/apps/developer?id=Golden+Eagle+Apps+Games\",\n" + "            \"ourApp2icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/ryan/funnyvideos.png\",\n" + "            \"ourApp3Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp3icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/vehicleinfo.png\",\n" + "            \"ourApp4Link\": \"https://play.google.com/store/apps/developer?id=Hangover+Studios\",\n" + "            \"ourApp4icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/funlearn1.png\",\n" + "            \"ourApp5Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp5icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/village.png\",\n" + "            \"ourApp6Link\": \"https://play.google.com/store/apps/developer?id=Manogna+Apps\",\n" + "            \"ourApp6icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/ryan/mirror.png\",\n" + "            \"ourApp7Link\": \"https://play.google.com/store/apps/developer?id=Golden+Eagle+Apps+Games\",\n" + "            \"ourApp7icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/ryan/funnyvideos.png\",\n" + "            \"ourApp8Link\": \"https://play.google.com/store/apps/developer?id=Ryan+Leo+Apps\",\n" + "            \"ourApp8icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/business.png\",\n" + "            \"ourApp9Link\": \"https://play.google.com/store/apps/developer?id=Deeku+Apps\",\n" + "            \"ourApp9icon\": \"https://raw.githubusercontent.com/Samarasa/appicons/master/images/slides/ryan/calendar.png\"\n" + "            },\n" + "            \"customRating \": \"true\",\n" + "            \"geag_contactEmail\": \"siriramisetty1255@gmail.com\",\n" + "            \"geag_packageName\": \"com.trendingapps.rtovehicleinformationapp.vehicleregistrationdetails\",\n" + "            \"geag_ratingDelay\": \"7000\",\n" + "            \"geag_ratingFrequency\": \"1\",\n" + "            \"geag_showInterstitialAd\": \"true\",\n" + "            \"geag_showInterstitialOnLaunch\": \"false\",\n" + "            \"geag_showInterstitialOnLaunchFBAd\": \"false\",\n" + "            \"geag_showNativeAd\": \"true\",\n" + "            \"geag_showBannerAd\": \"true\",\n" + "            \"geag_showNativeAdOnMainScreen\": \"true\",\n" + "            \"geag_showOurAppIcons\": \"false\",\n" + "            \"geag_showOurAppInterstitials\": \"true\",\n" + "            \"geag_showOurAppSlides\": \"false\",\n" + "            \"geag_upgrade_appMessage\": \"Improved quality, please update the app\",\n" + "            \"frameUrl\": \"\",\n" + "            \"blendUrl\": \"\",\n" + "            \"frameCount\": \"0\",\n" + "            \"newFrameCount\": \"40\",\n" + "            \"newBlendCount\": \"20\",\n" + "            \"geag_appOpenAdFrequency\": \"2\",\n" + "            \"serverCoordinates\": \"48_700;250,47_300;215,46_700;250,45_700;250,44_330;275,43_525;300,42_700;320,41_740;320,40_850;75,39_850;150,38_555;175,37_600;170,36_350;200,35_880;10,34_880;10,33_880;50,32_880;10,31_880;10,30_630;100,29_834;50,28_200;50,27_752;75,26_800;275,25_800;275,24_800;275,23_200;50,22_340;50,21_800;30,20_270;200,19_281;50,18_250;50,17_256;80,16_250;50,15_800;150,14_250;150,13_800;150,12_502;157,11_800;50,10_550;175,9_550;20,8_250;50,7_250;50,6_850;50,5_850;50,4_300;75,3_850;50,2_250;100,1_850;50\",\n" + "            \"geag_upgrade_appVersion\": \"1\",\n" + "            \"interstitialAfterDownload\":\"true\",\n" + "            \"interstitialAfterSave\":\"true\",\n" + "            \"promoImgSingle\":\"\",\n" + "            \"promoUrlSingle\":\"\",\n" + "            \"promoImgDouble\":\"\",\n" + "            \"promoUrlDouble\":\"\",\n" + "            \"promoImgBlend\":\"\",\n" + "            \"promoUrlBlend\":\"\",\n" +
                    "            \"OccationFeature\":\"false\",\n" + "            \"OccationBanner\":\"\",\n" + "            \"OccationName\":\"\",\n" + "            \"OccationPath\":\"\",\n" + "            \"OccationCount\":\"0\",\n" + "            \"OccasionHeader\":\"\",\n" + "            \"Ourpromotion\":\"\",\n" + "            \"TrendingSingleCount\":\"60\",\n" + "            \"enableAppopenAd\":\"\",\n" + "            \"downloadframefromeditscreen\":\"false\",\n" + "            \"downloadframefromeditscreenvalue\":\"2\",\n" + "            \"rewardAtDownload\":\"false\",\n" + "            \"nativeOnFeatures\":\"true\",\n" + "            \"downloadDialogDelay\":\"5000\"\n" + "            }");
            JSONObject indiaOur = new JSONObject("" + "{\"ourApp1Link\":\"https://play.google.com/store/apps/details?id=com.trendingapps.rtovehicleinformationapp.vehicleregistrationdetails\",\"ourApp1icon\":\"https://raw.githubusercontent.com/Samarasa/appicons/master/images/vihasapps/vehicleinfo.png\",\"ourApp2Link\":\"https://play.google.com/store/apps/details?id=com.vihas.drivinglicencetest.practice.rtoexam\",\"ourApp2icon\":\"https://raw.githubusercontent.com/Samarasa/appicons/master/images/vihasapps/exam.png\",\"ourApp3Link\":\"\",\"ourApp3icon\":\"\",\"ourApp4Link\":\"\",\"ourApp4icon\":\"\"" + "}");
            JSONObject nonindiaOur = new JSONObject("" + "{\"ourApp1Link\":\"https://play.google.com/store/apps/details?id=com.vihas.mehndi.ka.design.latest.mehndidesigns\",\"ourApp1icon\":\"https://raw.githubusercontent.com/Samarasa/appicons/master/images/vihasapps/mehndi.png\",\"ourApp2Link\":\"https://play.google.com/store/apps/details?id=com.vihas.phone.caller.ringtone.mynameringtonemaker\",\"ourApp2icon\":\"https://raw.githubusercontent.com/Samarasa/appicons/master/images/vihasapps/ringtone.png\",\"ourApp3Link\":\"\",\"ourApp3icon\":\"\",\"ourApp4Link\":\"\",\"ourApp4icon\":\"\"" + "}");
            assignValuesRemote(defaultJson, "local");
            assignValuesRemoteInd(indiaOur, "local");
            assignValuesRemoteNonInd(nonindiaOur, "local");
            CloudDatabase.getFirebase().setMainFramePath("");
            CloudDatabase.getFirebase().setThumbFramePath("");
            CloudDatabase.getFirebase().setGiftBox("");
            CloudDatabase.getFirebase().setShowInterstitialAd("false");
            CloudDatabase.getFirebase().setShowInterstitialOnLaunchExp("false");
            CloudDatabase.getFirebase().setInterstitialAfterDownloadExp("false");
            CloudDatabase.getFirebase().setInterstitialAfterSaveExp("false");
            CloudDatabase.getFirebase().setShowBannerAd("false");
            CloudDatabase.getFirebase().setShowBannerAdOnMainscreen("false");
            CloudDatabase.getFirebase().setShowNativeAd("false");
            CloudDatabase.getFirebase().setShowNativeAdOnLanguage(false);
            CloudDatabase.getFirebase().setShowNativeAdOnMainScreen("false");
            CloudDatabase.getFirebase().setNativeOnFeaturesExp("false");
            CloudDatabase.getFirebase().setNativeAdOnDownloadDailog("false");
            CloudDatabase.getFirebase().setRemoveWatermarkOnReward("false");
            CloudDatabase.getFirebase().setRewardCount("4");
            CloudDatabase.getFirebase().setRewardAtDownloadExp("false");
            CloudDatabase.getFirebase().setRatingAfterShare("false");
            CloudDatabase.getFirebase().setRatingAtHome("false");
            CloudDatabase.getFirebase().setEnableNewOurApps("false");
            CloudDatabase.getFirebase().setFrameSelectionInterstitial("false");
            CloudDatabase.getFirebase().setFcmInternalDelayToNavigateResultScreen(8);
            CloudDatabase.getFirebase().setClickCountForAd("2");
            CloudDatabase.getFirebase().setRewardAd("false");
            CloudDatabase.getFirebase().setRewardAdAfterCount("2");
            CloudDatabase.getFirebase().setCrtnurlfromFB("");
            CloudDatabase.getFirebase().setArcaneUrl("arcane");
            CloudDatabase.getFirebase().setComicUrl("comic");
            CloudDatabase.getFirebase().setPixarUrl("pixar");
            CloudDatabase.getFirebase().setCaricatureUrl("caricature");
            CloudDatabase.getFirebase().setIllustrationUrl("illustration");
            CloudDatabase.getFirebase().setEnableToonifyFeature("true");
            CloudDatabase.getFirebase().setShowInterstitialAtCFilters("false");
            CloudDatabase.getFirebase().setRewardToRemoveWaterMark("false");
            CloudDatabase.getFirebase().setShowRewardForFilters("false");
            CloudDatabase.getFirebase().setNatureToonBaseurl("");
            CloudDatabase.getFirebase().setCartoonurl("");
            CloudDatabase.getFirebase().setSplashdelay(8);
            CloudDatabase.getFirebase().setDailyLimitForUser(15);
            CloudDatabase.getFirebase().setEnableIAPDailogfromGallery(true);
            CloudDatabase.getFirebase().setEnhancerSuburl("");
            CloudDatabase.getFirebase().setEnhancerBaseurl("");
            CloudDatabase.getFirebase().setEnableInterstitialOnClosingIAPInEditScreen(false);
            CloudDatabase.getFirebase().setToonifyCartoon("");
            CloudDatabase.getFirebase().setToonifyCaricature("");
            CloudDatabase.getFirebase().setToonifyPixar("");
            CloudDatabase.getFirebase().setEnableIAPDailogAfterSplash(true);
            CloudDatabase.getFirebase().setFaceSwapCategoriesJson("");
            CloudDatabase.getFirebase().setFaceSwapCategoriesThumbsJson("");
            CloudDatabase.getFirebase().setFaceSwapUrl("");
            CloudDatabase.getFirebase().setEnableFaceSwap(true);
            CloudDatabase.getFirebase().setRewardAtenhancer("true");
            CloudDatabase.getFirebase().setFaceSwapTookenUrl("");
            CloudDatabase.getFirebase().setEnhanceUrlNew("");
            CloudDatabase.getFirebase().setEnableFaceSwapWithEnhancer(false);
            CloudDatabase.getFirebase().setApiProcessingTime(15);
            CloudDatabase.getFirebase().setEnableScreenInterstitials("true");
            CloudDatabase.getFirebase().setAdBanner("");
            CloudDatabase.getFirebase().setAdExpandableBanner("");
            CloudDatabase.getFirebase().setAdInterstitial("");
            CloudDatabase.getFirebase().setAdNative("");
            CloudDatabase.getFirebase().setAdReward("");
            CloudDatabase.getFirebase().setShowRatingDialogCount(2);
            CloudDatabase.getFirebase().setAppCheckEnable(false);
            CloudDatabase.getFirebase().setEnableFramesCategories(false);
            CloudDatabase.getFirebase().setEnableCoupleFaceSwap(false);
            CloudDatabase.getFirebase().setFaceSwapCoupleJson("");
            CloudDatabase.getFirebase().setNewSinglefaceSwapCategoriesJson("");
            CloudDatabase.getFirebase().setEnableTutorial(false);
            checkAnonymous();
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void assignValuesRemoteInd(JSONObject nonindiaOur, String local) {
        try {
            CloudDatabase.getFirebase().setIndOurApp1Link(nonindiaOur.getString("ourApp1Link"));
            CloudDatabase.getFirebase().setIndOurApp1icon(nonindiaOur.getString("ourApp1icon"));
            CloudDatabase.getFirebase().setIndOurApp2Link(nonindiaOur.getString("ourApp2Link"));
            CloudDatabase.getFirebase().setIndOurApp2icon(nonindiaOur.getString("ourApp2icon"));
            CloudDatabase.getFirebase().setIndOurApp3Link(nonindiaOur.getString("ourApp3Link"));
            CloudDatabase.getFirebase().setIndOurApp3icon(nonindiaOur.getString("ourApp3icon"));
            CloudDatabase.getFirebase().setIndOurApp4Link(nonindiaOur.getString("ourApp4Link"));
            CloudDatabase.getFirebase().setIndOurApp4icon(nonindiaOur.getString("ourApp4icon"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void assignValuesRemoteNonInd(JSONObject indiaOur, String local) {
        try {
            CloudDatabase.getFirebase().setNonIndOurApp1Link(indiaOur.getString("ourApp1Link"));
            CloudDatabase.getFirebase().setNonIndOurApp1icon(indiaOur.getString("ourApp1icon"));
            CloudDatabase.getFirebase().setNonIndOurApp2Link(indiaOur.getString("ourApp2Link"));
            CloudDatabase.getFirebase().setNonIndOurApp2icon(indiaOur.getString("ourApp2icon"));
            CloudDatabase.getFirebase().setNonIndOurApp3Link(indiaOur.getString("ourApp3Link"));
            CloudDatabase.getFirebase().setNonIndOurApp3icon(indiaOur.getString("ourApp3icon"));
            CloudDatabase.getFirebase().setNonIndOurApp4Link(indiaOur.getString("ourApp4Link"));
            CloudDatabase.getFirebase().setNonIndOurApp4icon(indiaOur.getString("ourApp4icon"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void assignValuesRemote(JSONObject remoteObj, String remote) {
        try {
            CloudDatabase.getFirebase().setUpgradeAppVersion(Integer.parseInt(remoteObj.getString("geag_upgrade_appVersion")));
            CloudDatabase.getFirebase().setAdRotationPolicy(remoteObj.getString("AdRotationPolicy"));

            if (remoteObj.getString("AdRotationPolicy").equals("true")) {
                CloudDatabase.getFirebase().setFbInterstitial(true);
            } else {
                CloudDatabase.getFirebase().setFbInterstitial(false);
            }

            CloudDatabase.getFirebase().setAdRotationPolicyNative(remoteObj.getString("AdRotationPolicyNative"));
            if (remoteObj.getString("AdRotationPolicyNative").equals("true")) {
                CloudDatabase.getFirebase().setFbNative(true);
            } else {
                CloudDatabase.getFirebase().setFbNative(false);
            }
            CloudDatabase.getFirebase().setInterstitialOnlyFB(remoteObj.getString("InterstitialOnlyFB"));
            CloudDatabase.getFirebase().setInterstitialOnlyGoogle(remoteObj.getString("InterstitialOnlyGoogle"));
            CloudDatabase.getFirebase().setNativeOnlyFB(remoteObj.getString("NativeOnlyFB"));
            CloudDatabase.getFirebase().setNativeOnlyGoogle(remoteObj.getString("NativeOnlyGoogle"));
            CloudDatabase.getFirebase().setContactEmail(remoteObj.getString("geag_contactEmail"));
            CloudDatabase.getFirebase().setPackageName(remoteObj.getString("geag_packageName"));
            CloudDatabase.getFirebase().setRatingDelay(remoteObj.getString("geag_ratingDelay"));
            CloudDatabase.getFirebase().setRatingFrequency(remoteObj.getString("geag_ratingFrequency"));
            CloudDatabase.getFirebase().setShowInterstitial(remoteObj.getString("geag_showInterstitialAd"));
            CloudDatabase.getFirebase().setShowNative(remoteObj.getString("geag_showNativeAd"));
            CloudDatabase.getFirebase().setShowNativeOnMain(remoteObj.getString("geag_showNativeAdOnMainScreen"));
            CloudDatabase.getFirebase().setGeag_showOurAppIcons(remoteObj.getString("geag_showOurAppIcons"));
            CloudDatabase.getFirebase().setGeag_showOurAppInterstitials(remoteObj.getString("geag_showOurAppInterstitials"));
            CloudDatabase.getFirebase().setGeag_showOurAppSlides(remoteObj.getString("geag_showOurAppSlides"));
            CloudDatabase.getFirebase().setUpgradeAppMessage(remoteObj.getString("geag_upgrade_appMessage"));
            CloudDatabase.getFirebase().setShowBanner(remoteObj.getString("geag_showBannerAd"));
            CloudDatabase.getFirebase().setShowInterstitialOnLaunch(remoteObj.getString("geag_showInterstitialOnLaunch"));
            CloudDatabase.getFirebase().setShowInterstitialOnLaunchFBAd(remoteObj.getString("geag_showInterstitialOnLaunchFBAd"));
            CloudDatabase.getFirebase().setFrameUrl(remoteObj.getString("frameUrl"));
            CloudDatabase.getFirebase().setFrameCount(remoteObj.getString("frameCount"));
            CloudDatabase.getFirebase().setNewFrameCount(remoteObj.getString("newFrameCount"));
            CloudDatabase.getFirebase().setServerCoordinates(remoteObj.getString("serverCoordinates"));
            CloudDatabase.getFirebase().setAppOpenAdFrequency(remoteObj.getString("geag_appOpenAdFrequency"));
            CloudDatabase.getFirebase().setEnableWatermarkReward(remoteObj.getString("EnableWatermarkReward"));
            CloudDatabase.getFirebase().setInterstitialAfterDownload(remoteObj.getString("interstitialAfterDownload"));
            CloudDatabase.getFirebase().setInterstitialAfterSave(remoteObj.getString("interstitialAfterSave"));
            CloudDatabase.getFirebase().setDownloadDialogDelay(remoteObj.getString("downloadDialogDelay"));
            CloudDatabase.getFirebase().setPromoImgSingle(remoteObj.getString("promoImgSingle"));
            CloudDatabase.getFirebase().setPromoUrlSingle(remoteObj.getString("promoUrlSingle"));
            CloudDatabase.getFirebase().setPromoImgDouble(remoteObj.getString("promoImgDouble"));
            CloudDatabase.getFirebase().setPromoUrlDouble(remoteObj.getString("promoUrlDouble"));
            CloudDatabase.getFirebase().setPromoImgBlend(remoteObj.getString("promoImgBlend"));
            CloudDatabase.getFirebase().setPromoUrlBlend(remoteObj.getString("promoUrlBlend"));
            CloudDatabase.getFirebase().setOccasionFeature(remoteObj.getString("OccationFeature"));
            CloudDatabase.getFirebase().setOccasionBanner(remoteObj.getString("OccationBanner"));
            CloudDatabase.getFirebase().setOccasionName(remoteObj.getString("OccationName"));
            CloudDatabase.getFirebase().setOccasionPath(remoteObj.getString("OccationPath"));
            CloudDatabase.getFirebase().setOccasionCount(remoteObj.getString("OccationCount"));
            CloudDatabase.getFirebase().setOurPromotion(remoteObj.getString("Ourpromotion"));
            CloudDatabase.getFirebase().setTrendingSingleCount(remoteObj.getString("TrendingSingleCount"));
            CloudDatabase.getFirebase().setDownloadframefromeditscreen(remoteObj.getString("downloadframefromeditscreen"));
            CloudDatabase.getFirebase().setDownloadframefromeditscreenvalue(remoteObj.getString("downloadframefromeditscreenvalue"));
            CloudDatabase.getFirebase().setRewardAtDownload(remoteObj.getString("rewardAtDownload"));
            CloudDatabase.getFirebase().setNativeOnFeatures(remoteObj.getString("nativeOnFeatures"));
            CloudDatabase.getFirebase().setEnableAppopenAd(remoteObj.getString("enableAppopenAd"));
            if (remoteObj.has("OccasionHeader")) {
                CloudDatabase.getFirebase().setOccasionHeader(remoteObj.getString("OccasionHeader"));
            }
            singleFramesList.clear();
            occasionFramesList.clear();
            preparData();
            int frameC = Integer.parseInt(remoteObj.getString("newFrameCount"));
            if (frameC > 0) {
                for (int i = 1; i < frameC; i++) {
                    singleFramesList.add(remoteObj.getString("frameUrl") + i + ".png");
                }
            }

            int blendC = Integer.parseInt(remoteObj.getString("newBlendCount"));
            if (blendC > 0) {
                for (int i = 3; i <= blendC; i++) {
                    greetngsFramesList.add(remoteObj.getString("blendUrl") + i + ".webp");
                }
            }

            int occC = Integer.parseInt(remoteObj.getString("OccationCount"));
            if (occC > 0) {
                if (CloudDatabase.getFirebase().getOccasionPath() != null) {
                    if (!CloudDatabase.getFirebase().getOccasionPath().equals("")) {
                        for (int o = 1; o <= occC; o++) {
                            occasionFramesList.add(CloudDatabase.getFirebase().getOccasionPath() + CloudDatabase.getFirebase().getOccasionName() + "_" + o + ".png");
                            Log.v("TEST", "PATH : " + CloudDatabase.getFirebase().getOccasionPath() + CloudDatabase.getFirebase().getOccasionName() + "_" + o + ".png");
                        }
                    }
                }
            }
            JSONObject ourApps = new JSONObject(remoteObj.getString("OurAppsInterstitial"));
            CloudDatabase.getFirebase().setOurApp1LinkIn(ourApps.getString("ourApp1Link"));
            CloudDatabase.getFirebase().setOurApp1iconIn(ourApps.getString("ourApp1icon"));
            CloudDatabase.getFirebase().setOurApp2LinkIn(ourApps.getString("ourApp2Link"));
            CloudDatabase.getFirebase().setOurApp2iconIn(ourApps.getString("ourApp2icon"));
            CloudDatabase.getFirebase().setOurApp3LinkIn(ourApps.getString("ourApp3Link"));
            CloudDatabase.getFirebase().setOurApp3iconIn(ourApps.getString("ourApp3icon"));
            CloudDatabase.getFirebase().setOurApp4LinkIn(ourApps.getString("ourApp4Link"));
            CloudDatabase.getFirebase().setOurApp4iconIn(ourApps.getString("ourApp4icon"));
            CloudDatabase.getFirebase().setOurApp5LinkIn(ourApps.getString("ourApp5Link"));
            CloudDatabase.getFirebase().setOurApp5iconIn(ourApps.getString("ourApp5icon"));
            CloudDatabase.getFirebase().setOurApp6LinkIn(ourApps.getString("ourApp6Link"));
            CloudDatabase.getFirebase().setOurApp6iconIn(ourApps.getString("ourApp6icon"));
            CloudDatabase.getFirebase().setOurApp7LinkIn(ourApps.getString("ourApp7Link"));
            CloudDatabase.getFirebase().setOurApp7iconIn(ourApps.getString("ourApp7icon"));
            CloudDatabase.getFirebase().setOurApp8LinkIn(ourApps.getString("ourApp8Link"));
            CloudDatabase.getFirebase().setOurApp8iconIn(ourApps.getString("ourApp8icon"));
            CloudDatabase.getFirebase().setOurApp9LinkIn(ourApps.getString("ourApp9Link"));
            CloudDatabase.getFirebase().setOurApp9iconIn(ourApps.getString("ourApp9icon"));
            JSONObject ourAppsicons = new JSONObject(remoteObj.getString("OurApps"));
            CloudDatabase.getFirebase().setOurApp1Link(ourAppsicons.getString("ourApp1Link"));
            CloudDatabase.getFirebase().setOurApp1icon(ourAppsicons.getString("ourApp1icon"));
            CloudDatabase.getFirebase().setOurApp2Link(ourAppsicons.getString("ourApp2Link"));
            CloudDatabase.getFirebase().setOurApp2icon(ourAppsicons.getString("ourApp2icon"));
            CloudDatabase.getFirebase().setOurApp3Link(ourAppsicons.getString("ourApp3Link"));
            CloudDatabase.getFirebase().setOurApp3icon(ourAppsicons.getString("ourApp3icon"));
            CloudDatabase.getFirebase().setOurApp4Link(ourAppsicons.getString("ourApp4Link"));
            CloudDatabase.getFirebase().setOurApp4icon(ourAppsicons.getString("ourApp4icon"));
            CloudDatabase.getFirebase().setOurApp5Link(ourAppsicons.getString("ourApp5Link"));
            CloudDatabase.getFirebase().setOurApp5icon(ourAppsicons.getString("ourApp5icon"));
            CloudDatabase.getFirebase().setOurApp6Link(ourAppsicons.getString("ourApp6Link"));
            CloudDatabase.getFirebase().setOurApp6icon(ourAppsicons.getString("ourApp6icon"));
            CloudDatabase.getFirebase().setOurApp7Link(ourAppsicons.getString("ourApp7Link"));
            CloudDatabase.getFirebase().setOurApp7icon(ourAppsicons.getString("ourApp7icon"));
            CloudDatabase.getFirebase().setOurApp8Link(ourAppsicons.getString("ourApp8Link"));
            CloudDatabase.getFirebase().setOurApp8icon(ourAppsicons.getString("ourApp8icon"));
            CloudDatabase.getFirebase().setOurApp9Link(ourAppsicons.getString("ourApp9Link"));
            CloudDatabase.getFirebase().setOurApp9icon(ourAppsicons.getString("ourApp9icon"));
            JSONObject ourAppSlides = new JSONObject(remoteObj.getString("OurApps"));
            CloudDatabase.getFirebase().setOurApp1LinkSlide(ourAppSlides.getString("ourApp1Link"));
            CloudDatabase.getFirebase().setOurApp1iconSlide(ourAppSlides.getString("ourApp1icon"));
            CloudDatabase.getFirebase().setOurApp2LinkSlide(ourAppSlides.getString("ourApp2Link"));
            CloudDatabase.getFirebase().setOurApp2iconSlide(ourAppSlides.getString("ourApp2icon"));
            CloudDatabase.getFirebase().setOurApp3LinkSlide(ourAppSlides.getString("ourApp3Link"));
            CloudDatabase.getFirebase().setOurApp3iconSlide(ourAppSlides.getString("ourApp3icon"));
            CloudDatabase.getFirebase().setOurApp4LinkSlide(ourAppSlides.getString("ourApp4Link"));
            CloudDatabase.getFirebase().setOurApp4iconSlide(ourAppSlides.getString("ourApp4icon"));
            CloudDatabase.getFirebase().setOurApp5LinkSlide(ourAppSlides.getString("ourApp5Link"));
            CloudDatabase.getFirebase().setOurApp5iconSlide(ourAppSlides.getString("ourApp5icon"));
            CloudDatabase.getFirebase().setOurApp6LinkSlide(ourAppSlides.getString("ourApp6Link"));
            CloudDatabase.getFirebase().setOurApp6iconSlide(ourAppSlides.getString("ourApp6icon"));
            CloudDatabase.getFirebase().setOurApp7LinkSlide(ourAppSlides.getString("ourApp7Link"));
            CloudDatabase.getFirebase().setOurApp7iconSlide(ourAppSlides.getString("ourApp7icon"));
            CloudDatabase.getFirebase().setOurApp8LinkSlide(ourAppSlides.getString("ourApp8Link"));
            CloudDatabase.getFirebase().setOurApp8iconSlide(ourAppSlides.getString("ourApp8icon"));
            CloudDatabase.getFirebase().setOurApp9LinkSlide(ourAppSlides.getString("ourApp9Link"));
            CloudDatabase.getFirebase().setOurApp9iconSlide(ourAppSlides.getString("ourApp9icon"));
            categoryList.clear();
            BlendList.clear();
            try {
                JSONArray blendDynamic = new JSONArray(blendSJson);
                if (blendDynamic != null) {
                    if (blendDynamic.length() > 0) {
                        for (int cn = 0; cn < blendDynamic.length(); cn++) {
                            JSONObject obj = new JSONObject(blendDynamic.getString(cn));
                            BlendList.add(new BlendBean(obj.getString("catName"), obj.getString("catPath"), obj.getString("catCount"), obj.getString("catOri"), obj.getString("fPath")));
                        }
                    }
                }
            } catch (Throwable t) {
            }
            doubleCategoryList.clear();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void checkAnonymous() {
        try {
            natureAuth = FirebaseAuth.getInstance();
            FirebaseUser isUser = natureAuth.getCurrentUser();
            if (isUser != null) {
                CloudDatabaseData();
            } else {
                signInUser();
            }
        } catch (final IllegalStateException e) {
            CloudDatabaseData();
        }
    }

    private void signInUser() {
        natureAuth.signInAnonymously().addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()) {
                    natureAuth.getCurrentUser();
                    CloudDatabaseData();
                } else {
                    CloudDatabaseData();
                }
            }
        });
    }

    private void CloudDatabaseData() {
        if (checkInternetConnection()) {
            remoteConfig = FirebaseRemoteConfig.getInstance();
            FirebaseRemoteConfigSettings configSettings = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(43200).build();
            remoteConfig.setConfigSettingsAsync(configSettings);
            remoteConfig.setDefaultsAsync(R.xml.remote_config_defaults);
            remoteConfig.fetch(43200).addOnCompleteListener(new OnCompleteListener<Void>() {
                @Override
                public void onComplete(@NonNull Task<Void> task) {
                    if (task.isSuccessful()) {
                        remoteConfig.activate().addOnCompleteListener(new OnCompleteListener<Boolean>() {
                            @Override
                            public void onComplete(@NonNull Task<Boolean> task) {
                                String two = remoteConfig.getString("nature_frames_remote_config");
                                String indO = remoteConfig.getString("IndianOurApps");
                                String nonIndO = remoteConfig.getString("NonIndianOurApps");
                                CloudDatabase.getFirebase().setEnableHigheCPM(remoteConfig.getBoolean("enableHigheCPM"));

                                Log.d("Splash",""+remoteConfig.getBoolean("enableHigheCPM"));
                                CloudDatabase.getFirebase().setMainFramePath(remoteConfig.getString("mainFramePath"));
                                CloudDatabase.getFirebase().setThumbFramePath(remoteConfig.getString("thumbFramePath"));
                                MyApplication.getInstance().loadAppOpenAd();
                                if (!adspurchased) {
                                    if (CloudDatabase.getOurFirebase().isEnableHigheCPM()) {
                                        loadNativeAdHigh(SplashActivity.this, adAtSplash, getResources().getString(R.string.splash_bottom_high), getResources().getString(R.string.splash_bottom));
                                    } else {
                                        loadNativeAd(SplashActivity.this, adAtSplash, getResources().getString(R.string.splash_bottom));
                                    }
                                }
                                CloudDatabase.getFirebase().setGiftBox(remoteConfig.getString("giftBox"));
                                CloudDatabase.getFirebase().setShowInterstitialAd(remoteConfig.getString("showInterstitialAd"));
                                CloudDatabase.getFirebase().setShowInterstitialOnLaunchExp(remoteConfig.getString("showInterstitialOnLaunch"));
                                CloudDatabase.getFirebase().setInterstitialAfterDownloadExp(remoteConfig.getString("interstitialAfterDownload"));
                                CloudDatabase.getFirebase().setInterstitialAfterSaveExp(remoteConfig.getString("interstitialAfterSave"));
                                CloudDatabase.getFirebase().setShowBannerAd(remoteConfig.getString("showBannerAd"));
                                CloudDatabase.getFirebase().setShowBannerAdOnMainscreen(remoteConfig.getString("showBannerAdOnMainscreen"));
                                CloudDatabase.getFirebase().setShowNativeAd(remoteConfig.getString("showNativeAd"));
                                CloudDatabase.getFirebase().setShowNativeAdOnLanguage(remoteConfig.getBoolean("showNativeOnLanguageSelection"));
                                CloudDatabase.getFirebase().setShowNativeAdOnMainScreen(remoteConfig.getString("showNativeAdOnMainScreen"));
                                CloudDatabase.getFirebase().setNativeOnFeaturesExp(remoteConfig.getString("nativeOnFeatures"));
                                CloudDatabase.getFirebase().setNativeAdOnDownloadDailog(remoteConfig.getString("nativeAdOnDownloadDailog"));
                                CloudDatabase.getFirebase().setRemoveWatermarkOnReward(remoteConfig.getString("removeWatermarkOnReward"));
                                CloudDatabase.getFirebase().setRewardCount(remoteConfig.getString("rewardCount"));
                                CloudDatabase.getFirebase().setRewardAtDownloadExp(remoteConfig.getString("rewardAtDownload"));
                                CloudDatabase.getFirebase().setRatingAfterShare(remoteConfig.getString("ratingAfterShare"));
                                CloudDatabase.getFirebase().setRatingAtHome(remoteConfig.getString("ratingAtHome"));
                                CloudDatabase.getFirebase().setEnableNewOurApps(remoteConfig.getString("enableNewOurApps"));
                                CloudDatabase.getFirebase().setClickCountForAd(remoteConfig.getString("clickCountForAd"));
                                CloudDatabase.getFirebase().setRewardAd(remoteConfig.getString("rewardAd"));
                                CloudDatabase.getFirebase().setRewardAdAfterCount(remoteConfig.getString("rewardAdAfterCount"));
                                CloudDatabase.getFirebase().setCrtnurlfromFB(remoteConfig.getString("crtnurlfromFB"));
                                CloudDatabase.getFirebase().setArcaneUrl(remoteConfig.getString("arcaneUrl"));
                                CloudDatabase.getFirebase().setComicUrl(remoteConfig.getString("comicUrl"));
                                CloudDatabase.getFirebase().setPixarUrl(remoteConfig.getString("pixarUrl"));
                                CloudDatabase.getFirebase().setCaricatureUrl(remoteConfig.getString("caricatureUrl"));
                                CloudDatabase.getFirebase().setIllustrationUrl(remoteConfig.getString("illustrationUrl"));
                                CloudDatabase.getFirebase().setEnableToonifyFeature(remoteConfig.getString("enableToonifyFeature"));
                                CloudDatabase.getFirebase().setShowInterstitialAtCFilters(remoteConfig.getString("showInterstitialAtCFilters"));
                                CloudDatabase.getFirebase().setRewardToRemoveWaterMark(remoteConfig.getString("rewardToRemoveWaterMark"));
                                CloudDatabase.getFirebase().setShowRewardForFilters(remoteConfig.getString("showReawardforFilters"));
                                CloudDatabase.getFirebase().setNatureToonBaseurl(remoteConfig.getString("natureToonBaseurl"));
                                CloudDatabase.getFirebase().setCartoonurl(remoteConfig.getString("cartoonurl"));
                                /*CloudDatabase.getFirebase().setSplashdelay(remoteConfig.getLong("splashdelay"));
                                Handler handler = new Handler();
                                handler.postDelayed(new Runnable() {
                                    @Override
                                    public void run() {
                                        isInterstitialadLoaded = true;
                                    }
                                }, remoteConfig.getLong("splashdelay")*1000);*/
                                int delayNativeAd = (int) remoteConfig.getLong("loadNativeSplsTime");
                                CloudDatabase.getFirebase().setLoadNativeSplsTime(delayNativeAd);
                                CloudDatabase.getFirebase().setToonifyCartoon(remoteConfig.getString("toonifyCartoon"));
                                CloudDatabase.getFirebase().setToonifyCaricature(remoteConfig.getString("toonifyCaricature"));
                                CloudDatabase.getFirebase().setToonifyPixar(remoteConfig.getString("toonifyPixar"));
                                int dailyLimit = (int) remoteConfig.getLong("dailyLimit");
                                CloudDatabase.getFirebase().setDailyLimitForUser(dailyLimit);
                                CloudDatabase.getFirebase().setEnableIAPDailogfromGallery(remoteConfig.getBoolean("enableIAPDailogfromGallery"));
                                CloudDatabase.getFirebase().setEnableInterstitialOnClosingIAPInEditScreen(remoteConfig.getBoolean("enableInterstitialOnClosingIAPInEditScreen"));
                                CloudDatabase.getFirebase().setEnhancerSuburl(remoteConfig.getString("enhancerSuburl"));
                                CloudDatabase.getFirebase().setEnhancerBaseurl(remoteConfig.getString("enhancerBaseurl"));
                                CloudDatabase.getFirebase().setEnableIAPDailogAfterSplash(remoteConfig.getBoolean("enableIAPDailogAfterSplash"));
                                CloudDatabase.getFirebase().setEnableCollapsingBannerAD(remoteConfig.getBoolean("enableCollapsingBannerAD"));
                                CloudDatabase.getFirebase().setEnableInAppGallery(remoteConfig.getBoolean("enableInAppGallery"));
                                CloudDatabase.getFirebase().setFaceSwapCategoriesJson(remoteConfig.getString("faceSwapCategoriesJson"));
                                CloudDatabase.getFirebase().setFaceSwapCategoriesJson(remoteConfig.getString("appJson"));
                                CloudDatabase.getFirebase().setFaceSwapCategoriesThumbsJson(remoteConfig.getString("faceSwapCategoriesThumbsJson"));
                                CloudDatabase.getFirebase().setFaceSwapUrl(remoteConfig.getString("faceSwapUrl"));
                                CloudDatabase.getFirebase().setFaceSwapTookenUrl(remoteConfig.getString("faceSwapTookenUrl"));
                                CloudDatabase.getFirebase().setEnhanceUrlNew(remoteConfig.getString("enhanceUrlNew"));
                                CloudDatabase.getFirebase().setEnableFaceSwap(remoteConfig.getBoolean("enableFaceSwap"));
                                CloudDatabase.getFirebase().setRewardAtenhancer(remoteConfig.getString("rewardAtenhancer"));
                                CloudDatabase.getFirebase().setEnableFaceSwapWithEnhancer(remoteConfig.getBoolean("enableFaceSwapWithEnhancer"));
                                CloudDatabase.getFirebase().setApiProcessingTime(remoteConfig.getLong("apiProcessingTime"));
                                CloudDatabase.getFirebase().setEnableScreenInterstitials(remoteConfig.getString("enableScreenInterstitials"));
                                CloudDatabase.getFirebase().setShowRatingDialogCount(remoteConfig.getLong("showRatingDialogCount"));
                                CloudDatabase.getFirebase().setAppCheckEnable(remoteConfig.getBoolean("appCheckEnable"));
                                CloudDatabase.getFirebase().setEnableFramesCategories(remoteConfig.getBoolean("enableFramesCategories"));
                                CloudDatabase.getFirebase().setEnableCoupleFaceSwap(remoteConfig.getBoolean("enableDoubleFaceSwap"));
                                CloudDatabase.getFirebase().setFaceSwapCoupleJson(remoteConfig.getString("DoublefaceSwapCategoriesJson"));
                                CloudDatabase.getFirebase().setNewSinglefaceSwapCategoriesJson(remoteConfig.getString("NewSinglefaceSwapCategoriesJson"));
                                CloudDatabase.getFirebase().setEnableTutorial(remoteConfig.getBoolean("enableTutorial"));
                                CloudDatabase.getFirebase().setNativeSave(remoteConfig.getBoolean("nativeSave"));
                                CloudDatabase.getFirebase().setInterstitialAfterTut(remoteConfig.getBoolean("interstitialTut"));
                                CloudDatabase.getFirebase().setOnLaunchInterstitialLanguage(remoteConfig.getBoolean("onLaunchInterLang"));
                                CloudDatabase.getFirebase().setOnLaunchInterstitial(remoteConfig.getBoolean("onLaunchInterstitial"));
                                CloudDatabase.getFirebase().setHomeNative(remoteConfig.getBoolean("enableHomeNative"));
                                CloudDatabase.getFirebase().setCommonScreenInterstitial(remoteConfig.getBoolean("enableCSInterstitial"));
                                CloudDatabase.getFirebase().setAdBanner(remoteConfig.getString("ad_banner"));
                                CloudDatabase.getFirebase().setAdExpandableBanner(remoteConfig.getString("collapcing_banner_ad"));
                                CloudDatabase.getFirebase().setAdInterstitial(remoteConfig.getString("ad_interstitial"));
                                CloudDatabase.getFirebase().setAdNative(remoteConfig.getString("ad_native"));
                                CloudDatabase.getFirebase().setAdReward(remoteConfig.getString("ad_reward"));
                                CloudDatabase.getFirebase().setFrameSelectionInterstitial(remoteConfig.getString("frameSelectionInterstitial"));
                                int fcmInternalDelay = (int) remoteConfig.getLong("processingDelay");
                                CloudDatabase.getFirebase().setFcmInternalDelayToNavigateResultScreen(fcmInternalDelay);
                                CloudDatabase.getFirebase().setEanbleFrames(remoteConfig.getBoolean("eanbleFrames"));
                                int rewardCount = (int) remoteConfig.getLong("swapRewardCount");
                                CloudDatabase.getFirebase().setRewardAdCount(rewardCount);

                                CloudDatabase.getFirebase().setShowNativeIfInterstitialNotLoaded(remoteConfig.getBoolean("showNativeIfInterstitialNotLoaded"));
                                if(remoteConfig.getBoolean("showNativeIfInterstitialNotLoaded")){
                                    CachedNativeAd.preloadNativeAdFullFail(
                                            SplashActivity.this, getString(R.string.native_full));
                                }

                                if (CloudDatabase.getFirebase().isOnLaunchInterstitial()) {
//                                    SharedPreferences preferencesS = getSharedPreferences("isFirsttimeopenapp", Context.MODE_PRIVATE);
//                                    boolean ranBefore = preferencesS.getBoolean("AppOpenFirstTime", false);
                                    if (isFirstTime) {
                                        /*if (CloudDatabase.getFirebase() != null) {
                                            if (CloudDatabase.getFirebase().isEnableHigheCPM()) {
                                                InterstitialAdManagerDynamic.getInstance().loadInterstitialAdHigh(SplashActivity.this, getResources().getString(R.string.splash_lang_high), getResources().getString(R.string.splash_lang), "lang", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                            } else {
                                                InterstitialAdManagerDynamic.getInstance().loadInterstitialAd(SplashActivity.this, getResources().getString(R.string.splash_lang), "lang", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                            }
                                        }*/
                                        InterstitialAdManager.getInstance().loadInterstitialAdFallback(SplashActivity.this, getResources().getString(R.string.splash_lang_high), getResources().getString(R.string.splash_lang), "language", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                        /*SharedPreferences.Editor editor = preferencesS.edit();
                                        editor.putBoolean("AppOpenFirstTime", true);*/
                                    } else {
                                        /*if (CloudDatabase.getFirebase() != null) {
                                            if (CloudDatabase.getFirebase().isEnableHigheCPM()) {
                                                InterstitialAdManagerDynamic.getInstance().loadInterstitialAdHigh(SplashActivity.this, getResources().getString(R.string.splash_home_high), getResources().getString(R.string.splash_home), "home", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                            } else {
                                                InterstitialAdManagerDynamic.getInstance().loadInterstitialAd(SplashActivity.this, getResources().getString(R.string.splash_home), "home", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                            }
                                        }*/
                                        InterstitialAdManager.getInstance().loadInterstitialAdFallback(SplashActivity.this, getResources().getString(R.string.splash_home_high), getResources().getString(R.string.splash_home), "home", CloudDatabase.getFirebase().isOnLaunchInterstitial());
                                        if (CloudDatabase.getFirebase().getShowNativeAdOnMainScreen() != null && CloudDatabase.getFirebase().getShowNativeAdOnMainScreen().equals("true")) {
                                            if (NativeAdManager.getInstance() != null) {
                                                NativeAdManager.getInstance().preloadNativeAd(SplashActivity.this, "home", getResources().getString(R.string.home_n));
                                            }
                                        }
                                    }
                                }

                                if (CloudDatabase.getFirebase() != null) {
                                    RewardAdSingleton rewardAd = RewardAdSingleton.getInstance();
                                    if (CloudDatabase.getFirebase().isEnableHigheCPM()) {
                                        rewardAd.loadRewardAdHigh(SplashActivity.this);
                                    } else {
                                        rewardAd.loadRewardAd(SplashActivity.this);
                                    }
                                }

                                /*if (CloudDatabase.getFirebase() != null) {
                                    if (CloudDatabase.getFirebase().getShowNativeAdOnMainScreen() != null) {
                                        if (CloudDatabase.getFirebase().getShowNativeAdOnMainScreen().equals("true")) {
                                            if (CloudDatabase.getFirebase().getNativeOnFeaturesExp() != null && CloudDatabase.getFirebase().getNativeOnFeaturesExp().equals("true")) {
                                                if (CloudDatabase.getFirebase().getAdNative() != null) {
                                                    if (!CloudDatabase.getFirebase().getAdNative().equals("")) {

                                                    }
                                                }
                                            }
                                        }
                                    }
                                }*/
                                CloudDatabase.getFirebase().setEnableFullNative(remoteConfig.getBoolean("enableFullNative"));
                                CloudDatabase.getFirebase().setEnableHand(remoteConfig.getBoolean("enableHand"));
                                if (CommonMethods.getInstance() != null) {
                                    CommonMethods.getInstance().setDailyLimitCount(dailyLimit);
                                    CommonMethods.getInstance().setRatingCount(0);
                                }
                                try {
                                    Log.d("checkkk", "1111");
                                    JSONObject remoteObj = new JSONObject(two);
                                    assignValuesRemoteInd(new JSONObject(indO), "remote");
                                    assignValuesRemoteNonInd(new JSONObject(nonIndO), "remote");
                                    assignValuesRemote(remoteObj, "remote");
                                    firebaseDataLoaded = true;
                                    isDataReady();
                                } catch (JSONException e) {
                                    Log.d("checkkk", "333333");
                                    e.printStackTrace();
                                }
                            }
                        });
                    } else {
                        System.out.println("fail");
                    }
                }
            });
        } else {
            Toast.makeText(SplashActivity.this, getString(R.string.no_internet), Toast.LENGTH_SHORT).show();
        }
    }

    private void isDataReady() {
        /*if (CloudDatabase.getFirebase().getShowInterstitial() != null) {
            if (!CloudDatabase.getFirebase().getShowInterstitial().equals("")) {
                if (InterstitialAdManagerDynamic.getInstance().isAdLoaded("home")) {
                    Log.d("SplashCheck", "isDataReady: " + "AD Loaded");
                    isNeedToUpdate();
                } else if (isInterstitialadLoaded) {
                    Log.d("SplashCheck", "isDataReady: " + "TimeUP");
                    isNeedToUpdate();
                } else {
                    Log.d("SplashCheck", "isDataReady: " + "waitToGetData");
                    waitToGetData();
                }
            } else {
                if (InterstitialAdManagerDynamic.getInstance().isAdLoaded("home")) {
                    Log.d("SplashCheck", "isDataReady: " + "AD Loaded");
                    isNeedToUpdate();
                } else if (isInterstitialadLoaded) {
                    Log.d("SplashCheck", "isDataReady: " + "TimeUP");
                } else {
                    Log.d("SplashCheck", "isDataReady: " + "waitToGetData");
                    waitToGetData();
                }
            }
        } else {
            if (checkInternetConnection()) {
                waitToGetData();
            } else {
                Toast.makeText(SplashActivity.this, "Check internet connection!", Toast.LENGTH_SHORT).show();
                waitToGetData();
            }
        }*/
        if (firebaseDataLoaded) {
            checkForUpdate();
        } else {
            waitToGetData();
        }
    }

    private void waitToGetData() {
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                checkForUpdate();
            }
        }, 2000);
    }

    private void checkForUpdate() {
        if (checkIAP()) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    CommonMethods.getInstance().disableAds();
                    isNeedToUpdate();
                }
            }, 10000);
        } else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    isNeedToUpdate();
                }
            }, 10000);
        }
    }

    private void isNeedToUpdate() {
        int appVersion = 128;
        if (appVersion >= CloudDatabase.getFirebase().getUpgradeAppVersion()) {
            Bundle bundle = getIntent().getExtras();
            Intent intenttt = getIntent();
            if (intenttt != null && intenttt.getExtras() != null) {
                Log.d("yreeeee", "yesssss");
                String message = intenttt.getStringExtra("body");
                if (message != null) {
                    if (message.contains("Aborted")) {
                        Log.d("errorrCoddee", "yes");
                        Intent intent = new Intent(this, AbortedActivity.class);
                        startActivity(intent);
                    } else if (message.contains(" !! Output_Image_Name ")) {
                        Log.d("checkkkkkkkkkkk", message);
                        String[] parts = message.split(":");
                        String imageName = parts[parts.length - 1].trim();
                        if (successIds != null) {
                            successIds.add(imageName);
                        }
                        Log.d("checkkkkk", "1");
                        if (CloudDatabase.getFirebase() != null) {
                            if ((CloudDatabase.getFirebase().getFaceSwapTookenUrl() != null)) {
                                if (!CloudDatabase.getFirebase().getFaceSwapTookenUrl().equals("")) {
                                    String fullUrl = CloudDatabase.getFirebase().getFaceSwapTookenUrl() + imageName;
                                    if (CommonMethods.getInstance() != null) {
                                        CommonMethods.getInstance().setIdConfirmation(fullUrl);
                                    }
                                    new Thread(new Runnable() {
                                        @Override
                                        public void run() {
                                            try {
                                                URL url = new URL(fullUrl);
                                                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                                                connection.setConnectTimeout(5000);
                                                int responseCode = connection.getResponseCode();
                                                if (responseCode == HttpURLConnection.HTTP_OK) {
                                                    InputStream input = connection.getInputStream();
                                                    final Bitmap resultBitmap = BitmapFactory.decodeStream(input);
                                                    runOnUiThread(new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            if (CommonMethods.getInstance() != null) {
                                                                CommonMethods.getInstance().setResultBitmap(resultBitmap);
                                                                CommonMethods.getInstance().setFCMcome(false);
                                                                CommonMethods.getInstance().setFCMnotCome(false);
                                                                Intent intent = new Intent(getApplicationContext(), ResultActivity.class);
                                                                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                                                intent.putExtra("resultFrom", "Splash");
                                                                startActivity(intent);
                                                                finish();
                                                            } else {
                                                                if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                                                    Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                                                    intent.putExtra("SPLASH", "FROM_SPLASH");
                                                                    startActivity(intent);
                                                                    finish();
                                                                } else {
                                                                    AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                                                    Intent intent = new Intent(SplashActivity.this, Home.class);
                                                                    intent.putExtra("froms", "splash");
                                                                    startActivity(intent);
                                                                    finish();
                                                                }
                                                            }
                                                        }
                                                    });
                                                } else {
                                                    runOnUiThread(new Runnable() {
                                                        @Override
                                                        public void run() {
                                                            if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                                                Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                                                intent.putExtra("SPLASH", "FROM_SPLASH");
                                                                startActivity(intent);
                                                                finish();
                                                            } else {
                                                                AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                                                Intent intent = new Intent(SplashActivity.this, Home.class);
                                                                intent.putExtra("froms", "splash");
                                                                startActivity(intent);
                                                                finish();
                                                            }
                                                        }
                                                    });
                                                }
                                            } catch (IOException e) {
                                                e.printStackTrace();
                                                runOnUiThread(new Runnable() {
                                                    @Override
                                                    public void run() {
                                                        if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                                            Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                                            intent.putExtra("SPLASH", "FROM_SPLASH");
                                                            startActivity(intent);
                                                            finish();
                                                        } else {
                                                            AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                                            Intent intent = new Intent(SplashActivity.this, Home.class);
                                                            intent.putExtra("froms", "splash");
                                                            startActivity(intent);
                                                            finish();
                                                        }
                                                    }
                                                });
                                            }
                                        }
                                    }).start();
                                } else {
                                    if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                        Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                        intent.putExtra("SPLASH", "FROM_SPLASH");
                                        startActivity(intent);
                                        finish();
                                    } else {
                                        AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                        Intent intent = new Intent(SplashActivity.this, Home.class);
                                        intent.putExtra("froms", "splash");
                                        startActivity(intent);
                                        finish();
                                    }
                                }
                            } else {
                                if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                    Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                    intent.putExtra("SPLASH", "FROM_SPLASH");
                                    startActivity(intent);
                                    finish();
                                } else {
                                    AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                    Intent intent = new Intent(SplashActivity.this, Home.class);
                                    intent.putExtra("froms", "splash");
                                    startActivity(intent);
                                    finish();
                                }
                            }
                        } else {
                            Log.d("checkkkkk", "1");
                            if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                intent.putExtra("SPLASH", "FROM_SPLASH");
                                startActivity(intent);
                                finish();
                            } else {
                                AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                Intent intent = new Intent(SplashActivity.this, Home.class);
                                intent.putExtra("froms", "splash");
                                startActivity(intent);
                                finish();
                            }
                        }
                    } else {
                        Log.d("dataaaassss", "sssssss111");
                        if (isFirstTime) {
                            editor.putBoolean("isFirstTime", false);
                            editor.apply();
                            AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_language", null);
                            Intent intent = new Intent(this, LanguageSelectionActivity.class);
                            intent.putExtra("isFrom", "splash");
                            startActivity(intent);
                            finish();
                        } else {
                            if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                                Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                                intent.putExtra("SPLASH", "FROM_SPLASH");
                                startActivity(intent);
                                finish();
                            } else {
                                AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                                Intent intent = new Intent(SplashActivity.this, Home.class);
                                intent.putExtra("froms", "splash");
                                startActivity(intent);
                                finish();
                            }
                        }
                    }
                } else {
                    Log.d("dataaaassss", "sssssss");
                    if (isFirstTime) {
                        editor.putBoolean("isFirstTime", false);
                        editor.apply();
                        AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_language", null);
                        Intent intent = new Intent(this, LanguageSelectionActivity.class);
                        intent.putExtra("isFrom", "splash");
                        startActivity(intent);
                        finish();
                    } else {
                        if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                            Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                            intent.putExtra("SPLASH", "FROM_SPLASH");
                            startActivity(intent);
                            finish();
                        } else {
                            AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                            Intent intent = new Intent(SplashActivity.this, Home.class);
                            intent.putExtra("froms", "splash");
                            startActivity(intent);
                            finish();
                        }
                    }
                }
            }
            else {
                Log.d("dataaaassss", "sssssss");
                if (isFirstTime) {
                    editor.putBoolean("isFirstTime", false);
                    editor.apply();
                    AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_language", null);
                    Intent intent = new Intent(this, LanguageSelectionActivity.class);
                    intent.putExtra("isFrom", "splash");
                    startActivity(intent);
                    finish();
                } else {
                    if (CloudDatabase.getFirebase().isEnableIAPDailogAfterSplash() && !checkIAP()) {
                        Intent intent = new Intent(SplashActivity.this, No_Ads_Activity.class);
                        intent.putExtra("SPLASH", "FROM_SPLASH");
                        startActivity(intent);
                        finish();
                    } else {
                        AnalyticsLogger.logEvent(SplashActivity.this, "Splash_to_home", null);
                        Intent intent = new Intent(SplashActivity.this, Home.class);
                        intent.putExtra("froms", "splash");
                        startActivity(intent);
                        finish();
                    }
                }
            }
        } else {
            startActivity(new Intent(SplashActivity.this, UpdateV.class));
            finish();
        }
    }

    public void setLocale(String lang) {
        visited = true;
        myLocale = new Locale(lang);
        Resources res = getResources();
        DisplayMetrics dm = res.getDisplayMetrics();
        Configuration conf = res.getConfiguration();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN_MR1) {
            conf.setLocale(myLocale);
        } else {
            conf.locale = myLocale;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            getApplicationContext().createConfigurationContext(conf);
        } else {
            res.updateConfiguration(conf, dm);
        }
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
    protected void onDestroy() {
        super.onDestroy();
        if (productPrice != null) {
            productPrice.endBilling();
        }
    }

    public boolean checkIAP() {
        if (subcriptionServices != null) {
            subcriptionServices.checkPurchaseHistory(SplashActivity.this);
        }
        sharedPrefer = getSharedPreferences("SUBSCRIBE", this.MODE_PRIVATE);
        boolean adspurchased = sharedPrefer.getBoolean("ITEM_OWNED", false);
        System.out.println("Subscribe====== " + adspurchased);
        return adspurchased;
    }

    public boolean isFirstTime() {
        SharedPreferences preferences = getSharedPreferences("isFirsttimeopenappp", Context.MODE_PRIVATE);
        boolean ranBeforeee = preferences.getBoolean("AppOpenFirstTimee", false);
        if (!ranBeforeee) {
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("AppOpenFirstTimee", true);
            editor.commit();
        }
        return !ranBeforeee;
    }

    public void loadAppCheckFcmTokens() {
        FirebaseAppCheck firebaseAppCheck = FirebaseAppCheck.getInstance();
        firebaseAppCheck.installAppCheckProviderFactory(PlayIntegrityAppCheckProviderFactory.getInstance());
        FirebaseAppCheck.getInstance().getAppCheckToken(true).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                String token = task.getResult().getToken();
                Log.d(TAG, "requestedsToken: " + token);
                if (token != null) {
                    Log.d(TAG, "requestedsToken: " + token);
                    CommonMethods.getInstance().setTokenGenerated(token);
                }
            }
        });

        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener<String>() {
            @Override
            public void onComplete(@NonNull Task<String> task) {
                if (!task.isSuccessful()) {
                    Log.d("fcm", "Fetching FCM registration token failed", task.getException());
                    return;
                }
                String token = task.getResult();
                if (token != null) {
                    if (CommonMethods.getInstance() != null) {
                        CommonMethods.getInstance().setFcmToken(token);
                    }
                }
                Log.d("fcm", token);
            }
        });
    }

}
