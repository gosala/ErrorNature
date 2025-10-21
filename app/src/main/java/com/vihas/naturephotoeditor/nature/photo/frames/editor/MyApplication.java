package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.BlendList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.categoryList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.doubleCategoryList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.doubleFramesList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.greetngsFramesList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.occasionFramesList;
import static com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity.singleFramesList;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.BuildConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.AdManager;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.eventscls.AnalyticsHelper;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.widget.BlendBean;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Date;
import java.util.Locale;

/**
 * The Application class that manages AppOpenManager.
 */
public class MyApplication extends Application
        implements Application.ActivityLifecycleCallbacks, LifecycleObserver {

    private static final String SPLASH_ACTIVITY_CLASS_NAME = "com.vihas.naturephotoeditor.nature.photo.frames.editor.SplashActivity";
    private static final String TRY_ACTIVITY_CLASS_NAME = "com.vihas.naturephotoeditor.nature.photo.frames.editor.ShareFrame";
    private static final String CROP_ACTIVITY_CLASS_NAME = "com.vihas.naturephotoeditor.nature.photo.frames.editor.faceswap.SaveActivity";
    //    private static final String ONESIGNAL_APP_ID = "724272b0-9bea-412c-a8b2-293036573000";
    //   public static boolean universalAppOpen;
    public static SharedPreferences sharedPrefer;
    static boolean loadAdIdConditionForSplash = true;
    private static MyApplication mInstance;
    private AppOpenAdManager appOpenAdManager;
    private Activity currentActivity;

    private String currentScreen = "";
    String blendSJson = "[\n" + "\t{\"catName\" : \"Trending\", \"catCount\" : \"20\", \"catPath\" : \"trending\", \"catOri\" : \"land\", \"fPath\" : \"aapthi_blend_\"},\n" + "\t{\"catName\" : \"Mountain\", \"catCount\" : \"12\", \"catPath\" : \"mountain\", \"catOri\" : \"land\", \"fPath\" : \"mountainf_\"},\n" + "\t{\"catName\" : \"Cake\", \"catCount\" : \"12\", \"catPath\" : \"cake\", \"catOri\" : \"land\", \"fPath\" : \"cakef_\"},\n" + "\t{\"catName\" : \"Bike\", \"catCount\" : \"12\", \"catPath\" : \"bike\", \"catOri\" : \"land\", \"fPath\" : \"bikef_\"},\n" + "\t{\"catName\" : \"Cup\", \"catCount\" : \"12\", \"catPath\" : \"coffee\", \"catOri\" : \"portrait\", \"fPath\" : \"coffeef_\"},\n" + "\t{\"catName\" : \"village\", \"catCount\" : \"12\", \"catPath\" : \"village\", \"catOri\" : \"land\", \"fPath\" : \"villagef_\"},\n" + "\t{\"catName\" : \"Beach\", \"catCount\" : \"12\", \"catPath\" : \"beach\", \"catOri\" : \"land\", \"fPath\" : \"beachf_\"},\n" + "\t{\"catName\" : \"Hoarding\", \"catCount\" : \"12\", \"catPath\" : \"hoarding\", \"catOri\" : \"land\", \"fPath\" : \"hoarding_\"},\n" + "\t{\"catName\" : \"Waterfall\", \"catCount\" : \"12\", \"catPath\" : \"waterfall\", \"catOri\" : \"land\", \"fPath\" : \"waterfall_\"},\n" + "\t{\"catName\" : \"Wild\", \"catCount\" : \"12\", \"catPath\" : \"wild\", \"catOri\" : \"land\", \"fPath\" : \"wild_\"},\n" + "\t{\"catName\" : \"Romantic\", \"catCount\" : \"12\", \"catPath\" : \"romantic\", \"catOri\" : \"land\", \"fPath\" : \"love_\"},\n" + "\t{\"catName\" : \"Garden\", \"catCount\" : \"12\", \"catPath\" : \"garden\", \"catOri\" : \"land\", \"fPath\" : \"garden_\"}\n" + "]";


    public static synchronized MyApplication getInstance() {
        return mInstance;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        this.registerActivityLifecycleCallbacks(this);
        AnalyticsHelper.init(this);
        setupCrashReporting();
        // Bugsnag.start(this);
        /*MobileAds.initialize(
                this,
                new OnInitializationCompleteListener() {
                    @Override
                    public void onInitializationComplete(
                            @NonNull InitializationStatus initializationStatus) {}
                });*/

        // Ensure it's only in debug builds
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder()
                .detectAll() // detect disk/network on main thread, etc.
                .penaltyLog() // Log to Logcat
                .build());

        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder()
                .detectAll()
                .penaltyLog()
                .build());

        mInstance = this;

        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
        appOpenAdManager = new AppOpenAdManager();

        ProcessLifecycleOwner.get().getLifecycle().addObserver(new LifecycleObserver() {
            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            void onAppBackgrounded() {
                AnalyticsHelper.trackAppBackgrounded(currentScreen);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            void onAppTerminated() {
                AnalyticsHelper.trackAppTerminated(currentScreen);
            }
        });


        /*OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);

        // OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);*/

    }

    private void setupCrashReporting() {
        Thread.setDefaultUncaughtExceptionHandler((thread, ex) -> {
            AnalyticsHelper.trackCrash(currentScreen, ex);
           // System.exit(1);
        });
    }

    public void setCurrentScreen(String screenName) {
        this.currentScreen = screenName;
    }

    /**
     * LifecycleObserver method that shows the app open ad when the app moves to foreground.
     */
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    protected void onMoveToForeground() {

        if (!currentActivity.getClass().getName().equals(SPLASH_ACTIVITY_CLASS_NAME)){
            Log.d("screeeeeeeeeeeeeen","11111111");
            if (CloudDatabase.getFirebase()!=null){
                Log.d("screeeeeeeeeeeeeen","222222222");
                if ( CloudDatabase.getFirebase().getMainFramePath()==null){
                    Log.d("screeeeeeeeeeeeeen","333333333");
                    if (CommonMethods.getInstance()!=null){
                        Log.d("screeeeeeeeeeeeeen","555555555");
                        //CommonMethods.getInstance().setFromAplicationClass(true);
                        //SplashActivity.sObj.CloudDatabaseData();
                        FirebaseRemoteConfig  remoteConfig = FirebaseRemoteConfig.getInstance();
                        FirebaseRemoteConfigSettings configSettings = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(43200).build();
                        remoteConfig.setConfigSettingsAsync(configSettings);
                        remoteConfig.setDefaultsAsync(R.xml.remote_config_defaults);
                        remoteConfig.fetch(43200).addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()) {
//                                remoteConfig.fetchAndActivate();
                                    remoteConfig.activate().addOnCompleteListener(new OnCompleteListener<Boolean>() {
                                        @Override
                                        public void onComplete(@NonNull Task<Boolean> task) {
                                            Log.d("screeeeeeeeeeeeeen","666666666");

                                            String two = remoteConfig.getString("nature_frames_remote_config");
                                            String indO = remoteConfig.getString("IndianOurApps");
                                            String nonIndO = remoteConfig.getString("NonIndianOurApps");
                                            CloudDatabase.getFirebase().setMainFramePath(remoteConfig.getString("mainFramePath"));
                                            CloudDatabase.getFirebase().setThumbFramePath(remoteConfig.getString("thumbFramePath"));

                                            CloudDatabase.getFirebase().setEnableHigheCPM(remoteConfig.getBoolean("enableHigheCPM"));
                                           // MyApplication.getInstance().loadAppOpenAd();




                                            CloudDatabase.getFirebase().setGiftBox(remoteConfig.getString("giftBox"));


                                            CloudDatabase.getFirebase().setShowInterstitialAd(remoteConfig.getString("showInterstitialAd"));
                                            CloudDatabase.getFirebase().setShowInterstitialOnLaunchExp(remoteConfig.getString("showInterstitialOnLaunch"));
                                            CloudDatabase.getFirebase().setInterstitialAfterDownloadExp(remoteConfig.getString("interstitialAfterDownload"));
                                            CloudDatabase.getFirebase().setInterstitialAfterSaveExp(remoteConfig.getString("interstitialAfterSave"));


                                            //CloudDatabase.getFirebase().setInterstitialAfterSaveExp("true");


                                            CloudDatabase.getFirebase().setShowBannerAd(remoteConfig.getString("showBannerAd"));
                                            CloudDatabase.getFirebase().setShowBannerAdOnMainscreen(remoteConfig.getString("showBannerAdOnMainscreen"));
                                            CloudDatabase.getFirebase().setShowNativeAd(remoteConfig.getString("showNativeAd"));
                                            CloudDatabase.getFirebase().setShowNativeAdOnLanguage(remoteConfig.getBoolean("showNativeOnLanguageSelection"));
                                            CloudDatabase.getFirebase().setShowNativeAdOnMainScreen(remoteConfig.getString("showNativeAdOnMainScreen"));
                                            CloudDatabase.getFirebase().setNativeOnFeaturesExp(remoteConfig.getString("nativeOnFeatures"));
                                            Log.d("adValue", "onComplete: " + remoteConfig.getString("showNativeAdOnMainScreen"));
                                            CloudDatabase.getFirebase().setNativeAdOnDownloadDailog(remoteConfig.getString("nativeAdOnDownloadDailog"));
                                            CloudDatabase.getFirebase().setRemoveWatermarkOnReward(remoteConfig.getString("removeWatermarkOnReward"));
                                            CloudDatabase.getFirebase().setRewardCount(remoteConfig.getString("rewardCount"));
                                            CloudDatabase.getFirebase().setRewardAtDownloadExp(remoteConfig.getString("rewardAtDownload"));
                                            // CloudDatabase.getFirebase().setRewardAtDownloadExp("true");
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
//                                        CloudDatabase.getFirebase().setShowRewardForFilters(remoteConfig.getString("showRewardForFilters"));
                                            CloudDatabase.getFirebase().setShowRewardForFilters(remoteConfig.getString("showReawardforFilters"));

                                            CloudDatabase.getFirebase().setNatureToonBaseurl(remoteConfig.getString("natureToonBaseurl"));

                                            CloudDatabase.getFirebase().setCartoonurl(remoteConfig.getString("cartoonurl"));
                                            CloudDatabase.getFirebase().setSplashdelay(remoteConfig.getLong("splashdelay"));

                                        /*Log.d("checkckckck", String.valueOf(remoteConfig.getString("natureToonBaseurl")));
                                        Log.d("checkckckck1", String.valueOf(remoteConfig.getString("caricatureUrl")));
                                        Log.d("checkckckck2", String.valueOf(remoteConfig.getString("pixarUrl")));
                                        Log.d("checkckckck3", String.valueOf(remoteConfig.getString("cartoonurl")));
                                        Log.d("checkckckck4", String.valueOf(remoteConfig.getString("enhancerSuburl")));
                                        Log.d("checkckckck5", String.valueOf(remoteConfig.getString("enhancerBaseurl")));*/


                                            int delayNativeAd = (int) remoteConfig.getLong("loadNativeSplsTime");
                                            //  int delayNativeAd = 5;
                                            CloudDatabase.getFirebase().setLoadNativeSplsTime(delayNativeAd);


                                            CloudDatabase.getFirebase().setToonifyCartoon(remoteConfig.getString("toonifyCartoon"));
                                            CloudDatabase.getFirebase().setToonifyCaricature(remoteConfig.getString("toonifyCaricature"));
                                            CloudDatabase.getFirebase().setToonifyPixar(remoteConfig.getString("toonifyPixar"));

                                            int dailyLimit = (int) remoteConfig.getLong("dailyLimit");
//                                  int dailyLimit = 200;
                                            CloudDatabase.getFirebase().setDailyLimitForUser(dailyLimit);
                                            CloudDatabase.getFirebase().setEnableIAPDailogfromGallery(remoteConfig.getBoolean("enableIAPDailogfromGallery"));
                                            CloudDatabase.getFirebase().setEnableInterstitialOnClosingIAPInEditScreen(remoteConfig.getBoolean("enableInterstitialOnClosingIAPInEditScreen"));

                                            CloudDatabase.getFirebase().setEnhancerSuburl(remoteConfig.getString("enhancerSuburl"));
                                            CloudDatabase.getFirebase().setEnhancerBaseurl(remoteConfig.getString("enhancerBaseurl"));
                                            CloudDatabase.getFirebase().setEnableIAPDailogAfterSplash(remoteConfig.getBoolean("enableIAPDailogAfterSplash"));


                                            CloudDatabase.getFirebase().setEnableCollapsingBannerAD(remoteConfig.getBoolean("enableCollapsingBannerAD"));
                                            CloudDatabase.getFirebase().setEnableInAppGallery(remoteConfig.getBoolean("enableInAppGallery"));



                                       /* CloudDatabase.getFirebase().setMountainFaceCount("20");
                                        CloudDatabase.getFirebase().setBikeFaceCount("20");
                                        CloudDatabase.getFirebase().setVillageFaceCount("20");
                                        CloudDatabase.getFirebase().setBeachFaceCount("20");
                                        CloudDatabase.getFirebase().setWaterfallFaceCount("20");
                                        CloudDatabase.getFirebase().setGardenFaceCount("20");*/


                                            CloudDatabase.getFirebase().setFaceSwapCategoriesJson(remoteConfig.getString("faceSwapCategoriesJson"));
                                            CloudDatabase.getFirebase().setFaceSwapCategoriesJson(remoteConfig.getString("appJson"));

                                            CloudDatabase.getFirebase().setFaceSwapCategoriesThumbsJson(remoteConfig.getString("faceSwapCategoriesThumbsJson"));
                                            CloudDatabase.getFirebase().setFaceSwapUrl(remoteConfig.getString("faceSwapUrl"));


                                            CloudDatabase.getFirebase().setFaceSwapTookenUrl(remoteConfig.getString("faceSwapTookenUrl"));

                                        /*Log.d("AAAAAAAAAAAAAAAAAAAAAA",remoteConfig.getString("faceSwapUrl"));
                                        Log.d("AAAAAAAAAAAAAAAAAAAAAA",remoteConfig.getString("faceSwapTookenUrl"));*/


                                            CloudDatabase.getFirebase().setEnhanceUrlNew(remoteConfig.getString("enhanceUrlNew"));

                                            CloudDatabase.getFirebase().setEnableFaceSwap(remoteConfig.getBoolean("enableFaceSwap"));
                                            // CloudDatabase.getFirebase().setEnableFaceSwap(true);
                                            // CloudDatabase.getFirebase().setAppendImagePath("");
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
//                                CloudDatabase.getFirebase().setCommonScreenInterstitial(true);

                                            CloudDatabase.getFirebase().setAdBanner(remoteConfig.getString("ad_banner"));
                                            CloudDatabase.getFirebase().setAdExpandableBanner(remoteConfig.getString("collapcing_banner_ad"));
                                            CloudDatabase.getFirebase().setAdInterstitial(remoteConfig.getString("ad_interstitial"));
                                            CloudDatabase.getFirebase().setAdNative(remoteConfig.getString("ad_native"));
                                            CloudDatabase.getFirebase().setAdReward(remoteConfig.getString("ad_reward"));
                                            CloudDatabase.getFirebase().setFrameSelectionInterstitial(remoteConfig.getString("frameSelectionInterstitial"));

                                /*CloudDatabase.getFirebase().setAdBanner("ca-app-pub-3940256099942544/6300978111");
                                CloudDatabase.getFirebase().setAdInterstitial("ca-app-pub-3940256099942544/1033173712");
                                CloudDatabase.getFirebase().setAdNative("ca-app-pub-3940256099942544/2247696110");
                                CloudDatabase.getFirebase().setAdReward("ca-app-pub-3940256099942544/5224354917");
                                CloudDatabase.getFirebase().setAdExpandableBanner("ca-app-pub-3940256099942544/2014213617");
                                CloudDatabase.getFirebase().setFrameSelectionInterstitial("ca-app-pub-3940256099942544/1033173712");*/


                                            SharedPreferences preferences = getSharedPreferences("isFirsttimeopenapp", Context.MODE_PRIVATE);
                                /*boolean ranBefore = preferences.getBoolean("AppOpenFirstTime", false);
                                if (!ranBefore) {

                                }*/



                                            int fcmInternalDelay = (int) remoteConfig.getLong("processingDelay");
                                            CloudDatabase.getFirebase().setFcmInternalDelayToNavigateResultScreen(fcmInternalDelay);

                                            int rewardCount = (int) remoteConfig.getLong("swapRewardCount");
                                            CloudDatabase.getFirebase().setRewardAdCount(rewardCount);
                                            CloudDatabase.getFirebase().setEanbleFrames(remoteConfig.getBoolean("eanbleFrames"));

                                            // loadInterstitialAllFlor();
                                            //loadGoogleAdHighFlor();
                                            //loadRewardHighFlor();
//                                preLoadUnifiedNativeAD(SplashActivity.this, remoteConfig.getString("ad_native"));

//                                InterstitialAd.loadInterstitial(SplashActivity.this);




                                            // Log.d("checkckckck", String.valueOf(remoteConfig.getBoolean("enableFaceSwap")));
                                            //Log.d("checkckckck1", String.valueOf(remoteConfig.getString("enableScreenInterstitials")));

                                            //  Log.d("checkFSENCR", String.valueOf(remoteConfig.getString("faceSwapUrl")));

                                        /*Log.d("checkckckck74", String.valueOf(remoteConfig.getString("faceSwapCategoriesJson")));
                                        Log.d("checkckckck75", String.valueOf(remoteConfig.getString("faceSwapCategoriesThumbsJson")));
                                        Log.d("checkckckck84", String.valueOf(remoteConfig.getString("faceSwapUrl")));
                                        Log.d("checkckckck85", String.valueOf(remoteConfig.getString("enhanceUrlNew")));
                                        Log.d("checkckckck85", String.valueOf(remoteConfig.getBoolean("enableFaceSwap")));
                                        Log.d("checkckckck85", String.valueOf(remoteConfig.getString("rewardAtenhancer")));*/


                                            CloudDatabase.getFirebase().setEnableFullNative(remoteConfig.getBoolean("enableFullNative"));
                                            CloudDatabase.getFirebase().setEnableHand(remoteConfig.getBoolean("enableHand"));

                                            if (CommonMethods.getInstance() != null) {
                                                CommonMethods.getInstance().setDailyLimitCount(dailyLimit);
                                                CommonMethods.getInstance().setRatingCount(0);
                                                // CommonMethods.getInstance().setDailyLimitCount(2);
                                            }

                                            try {
                                                Log.d("checkkk", "1111");
                                                JSONObject remoteObj = new JSONObject(two);
                                                assignValuesRemoteInd(new JSONObject(indO), "remote");
                                                assignValuesRemoteNonInd(new JSONObject(nonIndO), "remote");
                                                assignValuesRemote(remoteObj, "remote");

                                            } catch (JSONException e) {
                                                Log.d("checkkk", "333333");
                                                e.printStackTrace();
                                            }

                                            /*if (currentActivity instanceof FramesLoadActivity) {
                                                ((FramesLoadActivity) currentActivity).refreshFrameData();
                                            }*/




                                        }
                                    });
//                                remoteConfig.activateFetched();
                                } else {
                                    System.out.println("fail");
                                }
                            }
                        });
                    }
                }

            }
        }
        if (CommonMethods.getInstance() != null) {
            if (CommonMethods.getInstance().shouldSkipAppOpenOnce()) {
                CommonMethods.getInstance().setSkipAppOpenOnce(false); // reset after skipping
                return;
            }
        }

        if (CloudDatabase.getFirebase()!=null) {
            Log.d("screeeeeeeeeeeeeen", "222222222");
            if (CloudDatabase.getFirebase().getMainFramePath() != null) {
                if (currentActivity != null) {
                    // subcriptionServices = new SubcriptionServices(this, (Activity) currentActivity);
                    if (!checkIAP() && !AdManager.isInterstitialAdShowing) {
                        Log.d("suryaaa1", "2");
                        CommonMethods.getInstance().setMoveToforeground(true);
                        CommonMethods.getInstance().setUniversalAppOpen(true);
                        appOpenAdManager.showAdIfAvailable(currentActivity);
                    } else {
                        CommonMethods.getInstance().setUniversalAppOpen(false);
                    }
                } else {
                    CommonMethods.getInstance().setUniversalAppOpen(false);
                }

            }
        }






       /* if (CommonMethods.getInstance() != null) {
            if (currentActivity != null && currentActivity.getClass().getName().equals(SPLASH_ACTIVITY_CLASS_NAME) || currentActivity.getClass().getName().equals(CROP_ACTIVITY_CLASS_NAME) || currentActivity.getClass().getName().equals(TRY_ACTIVITY_CLASS_NAME) ) {

                CommonMethods.getInstance().setUniversalAppOpen(false);
            } else {

                //Log.d("checkActivity", String.valueOf(currentActivity));

                if (currentActivity != null) {
                    // subcriptionServices = new SubcriptionServices(this, (Activity) currentActivity);
                    if (!checkIAP() && !AdManager.isInterstitialAdShowing) {
                        Log.d("suryaaa1", "2");
                        CommonMethods.getInstance().setMoveToforeground(true);
                        CommonMethods.getInstance().setUniversalAppOpen(true);
                        appOpenAdManager.showAdIfAvailable(currentActivity);
                    } else {
                        CommonMethods.getInstance().setUniversalAppOpen(false);
                    }
                } else {
                    CommonMethods.getInstance().setUniversalAppOpen(false);
                }
            }
        }*/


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
//            CloudDatabase.getFirebase().setFacebookInterstitialId(remoteObj.getString("facebook_interstitial_id"));
//            CloudDatabase.getFirebase().setFacebookNativeId(remoteObj.getString("facebook_native_id"));
//            CloudDatabase.getFirebase().set(remoteObj.getString("geag_api_url"));
            CloudDatabase.getFirebase().setContactEmail(remoteObj.getString("geag_contactEmail"));
            CloudDatabase.getFirebase().setPackageName(remoteObj.getString("geag_packageName"));
            CloudDatabase.getFirebase().setRatingDelay(remoteObj.getString("geag_ratingDelay"));
            CloudDatabase.getFirebase().setRatingFrequency(remoteObj.getString("geag_ratingFrequency"));
//            CloudDatabase.getFirebase().setSearchT(remoteObj.getString("geag_searchTexts"));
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
//            CloudDatabase.getFirebase().setServerCoordinates("48_700;250,47_300;215,46_700;250,45_700;250,44_330;275,43_525;300,42_700;320,41_740;320,40_850;75,39_850;150,38_555;175,37_600;170,36_350;200,35_880;10,34_880;10,33_880;50,32_880;10,31_880;10,30_630;100,29_834;50,28_200;50,27_752;75,26_800;275,25_800;275,24_800;275,23_200;50,22_340;50,21_800;30,20_270;200,19_281;50,18_250;50,17_256;80,16_250;50,15_800;150,14_250;150,13_800;150,12_502;157,11_800;50,10_550;175,9_550;20,8_250;50,7_250;50,6_850;50,5_850;50,4_300;75,3_850;50,2_250;100,1_850;50");

            CloudDatabase.getFirebase().setAppOpenAdFrequency(remoteObj.getString("geag_appOpenAdFrequency"));
            CloudDatabase.getFirebase().setEnableWatermarkReward(remoteObj.getString("EnableWatermarkReward"));
//
            CloudDatabase.getFirebase().setInterstitialAfterDownload(remoteObj.getString("interstitialAfterDownload"));
            CloudDatabase.getFirebase().setInterstitialAfterSave(remoteObj.getString("interstitialAfterSave"));
            CloudDatabase.getFirebase().setDownloadDialogDelay(remoteObj.getString("downloadDialogDelay"));
            // Log.d("checkDelayy",remoteObj.getString("downloadDialogDelay"));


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

            //occasion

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

            /*CategoryBean categoryBean1 = new CategoryBean();
            categoryBean1.setName("Nature Frames");
            categoryList.add(categoryBean1);

            Gson gson = new Gson();
            Type listType = new TypeToken<List<CategoryBean>>(){}.getType();
            List<CategoryBean> myModelList = gson.fromJson(in.toString(),listType);
            categoryList.addAll(myModelList);
            System.out.println(categoryList.size());*/

//              double list
            doubleCategoryList.clear();

            /*CategoryBean categoryBean2 = new CategoryBean();
            categoryBean1.setName("Nature Frames");
            doubleCategoryList.add(categoryBean1);
            Gson gson1 = new Gson();
            Type listType1 = new TypeToken<List<CategoryBean>>(){}.getType();
            List<CategoryBean> myModelList1 = gson1.fromJson(in.toString(),listType1);
            doubleCategoryList.addAll(myModelList1);
            System.out.println(doubleCategoryList.size());*/



        } catch (JSONException e) {
            e.printStackTrace();
        }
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
//        singleFramesList.add("new_1" );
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

//        System.out.println(singleFramesList.size());
    }

    /**
     * ActivityLifecycleCallback methods.
     */
    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        WindowCompat.setDecorFitsSystemWindows(activity.getWindow(), false);

        // Apply insets to root content view
        View content = activity.findViewById(android.R.id.content);
        if (content != null) {
            InsetsHelper.applySystemBarsInsets(content);
        }
    }

    public class InsetsHelper {

        /** Apply system bar (status + nav) insets as padding to the given view */
        public static void applySystemBarsInsets(View view) {
            ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
                // ✅ getInsets() returns an Insets object in Java
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

                v.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        systemBars.bottom
                );

                return insets; // must return the WindowInsetsCompat
            });
        }
    }

    private void hideSystemUI(Activity activity) {
        if (activity == null) return;

        Window window = activity.getWindow();
        if (window == null) return;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                insetsController.hide(WindowInsets.Type.navigationBars());
                insetsController.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                );
            }
        } else {
            View decorView = window.getDecorView();
            if (decorView != null) {
                decorView.setSystemUiVisibility(
                        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                                | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                );
            }
        }
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        // An ad activity is started when an ad is showing, which could be AdActivity class from Google
        // SDK or another activity class implemented by a third party mediation partner. Updating the
        // currentActivity only when an ad is not showing will ensure it is not an ad activity, but the
        // one that shows the ad.
        // CommonMethods.getInstance().setUniversalAppOpen(false);

        if (!appOpenAdManager.isShowingAd) {
            //  Log.d("suryaaa1","3");
            //  universalAppOpen=false;
            // CommonMethods.getInstance().setUniversalAppOpen(true);
            //  Log.d("checkopen","0");
            currentActivity = activity;
        }
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        Log.d("suryaaa1", "4");
        Log.d("onPauseeeee", "2");
        if (CommonMethods.getInstance() != null) {
            if (CommonMethods.getInstance().isMoveToforeground()) {
                // CommonMethods.getInstance().setMoveToforeground(false);
            } else {
                CommonMethods.getInstance().setUniversalAppOpen(false);
            }
        }
        hideSystemUI(activity);

    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {
        //  Log.d("suryaaa1","5");

    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    /**
     * Shows an app open ad.
     *
     * @param activity                 the activity that shows the app open ad
     * @param onShowAdCompleteListener the listener to be notified when an app open ad is complete
     */
    public void showAdIfAvailable(
            @NonNull Activity activity,
            @NonNull OnShowAdCompleteListener onShowAdCompleteListener) {
        // We wrap the showAdIfAvailable to enforce that other classes only interact with MyApplication
        // class.
        appOpenAdManager.showAdIfAvailable(activity, onShowAdCompleteListener);
    }

    public void loadAppOpenAd() {
        if (appOpenAdManager != null) {
            if (CloudDatabase.getFirebase()!=null){
                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                    appOpenAdManager.loadAdHIGH(this);

                }
                else {
                    appOpenAdManager.loadAd(this);
                }
            }

        }
    }

    @Override
    protected void attachBaseContext(Context base) {
        String currentLang = Locale.getDefault().getLanguage();
        if (currentLang.equals("en")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "en"));
        } else if (currentLang.equals("hi")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "hi"));
        } else if (currentLang.equals("te")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "te"));
        } else if (currentLang.equals("fr")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "fr"));
        } else if (currentLang.equals("es")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "es"));
        } else if (currentLang.equals("de")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "de"));
        } else if (currentLang.equals("ga")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ga"));
        } else if (currentLang.equals("pt")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "pt"));
        } else if (currentLang.equals("ar")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ar"));
        } else if (currentLang.equals("bn")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "bn"));
        } else if (currentLang.equals("gu")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "gu"));
        } else if (currentLang.equals("it")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "it"));
        } else if (currentLang.equals("kn")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "kn"));
        } else if (currentLang.equals("ml")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ml"));
        } else if (currentLang.equals("mr")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "mr"));
        } else if (currentLang.equals("ms")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ms"));
        } else if (currentLang.equals("ne")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ne"));
        } else if (currentLang.equals("or")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "or"));
        } else if (currentLang.equals("ta")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ta"));
        } else if (currentLang.equals("ur")) {
            super.attachBaseContext(LocaleHelper.onAttach(base, "ur"));
        } else {
            super.attachBaseContext(LocaleHelper.onAttach(base, "en"));
        }
    }

    public boolean isLoadAdIdConditionForSplash() {
        return loadAdIdConditionForSplash;
    }

    public void setLoadAdIdConditionForSplash(boolean loadAdIdConditionForSplash) {
        this.loadAdIdConditionForSplash = loadAdIdConditionForSplash;
    }

    public boolean checkIAP() {

        sharedPrefer = getSharedPreferences("SUBSCRIBE", this.MODE_PRIVATE);
        boolean adspurchased = sharedPrefer.getBoolean("ITEM_OWNED", false);
        System.out.println("Subscribe====== " + adspurchased);
        return adspurchased;
    }

    /**
     * Interface definition for a callback to be invoked when an app open ad is complete
     * (i.e. dismissed or fails to show).
     */
    public interface OnShowAdCompleteListener {
        void onShowAdComplete();
    }

    /**
     * Inner class that loads and shows app open ads.
     */
    private static class AppOpenAdManager {

        private static final String LOG_TAG = "AppOpenAdManager";

        private static final String AD_UNIT_ID_HIGH = "ca-app-pub-1243010554847983/7932876977";
        private static final String SPLASH_AD_UNIT_ID = "ca-app-pub-1243010554847983/6876303767";

       /* private static final String AD_UNIT_ID_HIGH = "ca-app-pub-3940256099942544/9257395921";
        private static final String SPLASH_AD_UNIT_ID = "ca-app-pub-3940256099942544/9257395921";*/

        // private static final String SPLASH_AD_UNIT_ID = "ca-app-pub-3940256099942544/9257395921";

        private AppOpenAd appOpenAd = null;
        private boolean isLoadingAd = false;
        private boolean isShowingAd = false;

        /**
         * Keep track of the time an app open ad is loaded to ensure you don't show an expired ad.
         */
        private long loadTime = 0;

        /**
         * Constructor.
         */
        public AppOpenAdManager() {
        }

        /**
         * Load an ad.
         *
         * @param context the context of the activity that loads the ad
         */
        private void loadAd(Context context) {
            if (isLoadingAd || isAdAvailable()) {
                return;
            }
            isLoadingAd = true;
            AdRequest request = new AdRequest.Builder().build();
            String unit_idLoaded =  SPLASH_AD_UNIT_ID ;
            System.out.println("Aapthitech   AdUnit Ad Loaded   ::::" + unit_idLoaded);
            AppOpenAd.load(context, unit_idLoaded, request,
                    new AppOpenAd.AppOpenAdLoadCallback() {
                        /**
                         * Called when an app open ad has loaded.
                         *
                         * @param ad the loaded app open ad.
                         */
                        @Override
                        public void onAdLoaded(AppOpenAd ad) {
                            appOpenAd = ad;
                            isLoadingAd = false;
                            loadTime = (new Date()).getTime();
                           /* if (loadAdIdConditionForSplash) {
                                loadAdIdConditionForSplash = false;
                            }*/

                            Log.d(LOG_TAG, "onAdLoaded.");
//                            Toast.makeText(context, "onAdLoaded", Toast.LENGTH_SHORT).show();
                        }

                        /**
                         * Called when an app open ad has failed to load.
                         *
                         * @param loadAdError the error.
                         */
                        @Override
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            isLoadingAd = false;
                           /* if (loadAdIdConditionForSplash) {
                                loadAdIdConditionForSplash = false;
                            }*/

                            CommonMethods.getInstance().setUniversalAppOpen(false);
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setMoveToforeground(false);
                            }
                            //  universalAppOpen=true;
                            Log.d(LOG_TAG, "onAdFailedToLoad: " + loadAdError.getMessage());
//                            Toast.makeText(context, "onAdFailedToLoad", Toast.LENGTH_SHORT).show();
                        }
                    });
        }

        private void loadAdHIGH(Context context){

            if (isLoadingAd || isAdAvailable()) {
                return;
            }
            isLoadingAd = true;
            AdRequest request = new AdRequest.Builder().build();
            String unit_idLoaded = AD_UNIT_ID_HIGH;
            System.out.println("Aapthitech   AdUnit Ad Loaded   ::::" + unit_idLoaded);
            AppOpenAd.load(context, unit_idLoaded, request,
                    new AppOpenAd.AppOpenAdLoadCallback() {
                        /**
                         * Called when an app open ad has loaded.
                         *
                         * @param ad the loaded app open ad.
                         */
                        @Override
                        public void onAdLoaded(AppOpenAd ad) {
                            appOpenAd = ad;
                            isLoadingAd = false;
                            loadTime = (new Date()).getTime();
                           /* if (loadAdIdConditionForSplash) {
                                loadAdIdConditionForSplash = false;
                            }*/

                            Log.d(LOG_TAG, "onAdLoaded.");
//                            Toast.makeText(context, "onAdLoaded", Toast.LENGTH_SHORT).show();
                        }

                        /**
                         * Called when an app open ad has failed to load.
                         *
                         * @param loadAdError the error.
                         */
                        @Override
                        public void onAdFailedToLoad(LoadAdError loadAdError) {
                            isLoadingAd = false;
                           /* if (loadAdIdConditionForSplash) {
                                loadAdIdConditionForSplash = false;
                            }*/

                           /* CommonMethods.getInstance().setUniversalAppOpen(false);
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setMoveToforeground(false);
                            }*/
                            loadAd(context);
                            //  universalAppOpen=true;
                            Log.d(LOG_TAG, "onAdFailedToLoad: " + loadAdError.getMessage());
//                            Toast.makeText(context, "onAdFailedToLoad", Toast.LENGTH_SHORT).show();
                        }
                    });

        }

        /**
         * Check if ad was loaded more than n hours ago.
         */
        private boolean wasLoadTimeLessThanNHoursAgo(long numHours) {
            long dateDifference = (new Date()).getTime() - loadTime;
            long numMilliSecondsPerHour = 3600000;
            return (dateDifference < (numMilliSecondsPerHour * numHours));
        }

        /**
         * Check if ad exists and can be shown.
         */
        private boolean isAdAvailable() {
            // Ad references in the app open beta will time out after four hours, but this time limit
            // may change in future beta versions. For details, see:
            // https://support.google.com/admob/answer/9341964?hl=en
            return appOpenAd != null && wasLoadTimeLessThanNHoursAgo(4);
        }

        /**
         * Show the ad if one isn't already showing.
         *
         * @param activity the activity that shows the app open ad
         */
        private void showAdIfAvailable(@NonNull final Activity activity) {
            showAdIfAvailable(
                    activity,
                    new OnShowAdCompleteListener() {
                        @Override
                        public void onShowAdComplete() {
                            // Empty because the user will go back to the activity that shows the ad.
                        }
                    });
        }

        /**
         * Show the ad if one isn't already showing.
         *
         * @param activity                 the activity that shows the app open ad
         * @param onShowAdCompleteListener the listener to be notified when an app open ad is complete
         */
        private void showAdIfAvailable(
                @NonNull final Activity activity,
                @NonNull final OnShowAdCompleteListener onShowAdCompleteListener) {
            // If the app open ad is already showing, do not show the ad again.
            if (isShowingAd) {
                Log.d(LOG_TAG, "The app open ad is already showing.");
                return;
            }

            // If the app open ad is not available yet, invoke the callback then load the ad.
            if (!isAdAvailable()) {
                //  universalAppOpen=true;
                CommonMethods.getInstance().setUniversalAppOpen(false);
                if (CommonMethods.getInstance() != null) {
                    CommonMethods.getInstance().setMoveToforeground(false);
                }
                //  Log.d("checkopen","3");


                if (CloudDatabase.getFirebase().getEnableAppopenAd() != null) {
                    if (!CloudDatabase.getFirebase().getEnableAppopenAd().equals("")) {
                        if (CloudDatabase.getFirebase().getEnableAppopenAd().equals("true")) {
                            Log.d(LOG_TAG, "The app open ad is not ready yet.");
                            onShowAdCompleteListener.onShowAdComplete();
                            //loadAd(activity);
                            if (CloudDatabase.getFirebase()!=null){
                                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                    loadAdHIGH(activity);

                                }
                                else {
                                    loadAd(activity);
                                }
                            }
                        }
                    } else {
                        Log.d(LOG_TAG, "The app open ad is not ready yet...");
                        onShowAdCompleteListener.onShowAdComplete();
                       // loadAd(activity);
                        if (CloudDatabase.getFirebase()!=null){
                            if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                loadAdHIGH(activity);

                            }
                            else {
                                loadAd(activity);
                            }
                        }
                    }


                } else {
                    Log.d(LOG_TAG, "The app open ad is not ready yet..");
                    onShowAdCompleteListener.onShowAdComplete();
                    //loadAd(activity);
                    if (CloudDatabase.getFirebase()!=null){
                        if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                            loadAdHIGH(activity);

                        }
                        else {
                            loadAd(activity);
                        }
                    }
                }


                return;
            }


            Log.d(LOG_TAG, "Will show ad.");

            appOpenAd.setFullScreenContentCallback(
                    new FullScreenContentCallback() {
                        /** Called when full screen content is dismissed. */
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            // Set the reference to null so isAdAvailable() returns false.
                            appOpenAd = null;
                            isShowingAd = false;
                            //  universalAppOpen=true;
                            CommonMethods.getInstance().setUniversalAppOpen(false);
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setMoveToforeground(false);
                            }
                            //   Log.d("checkopen","4");

                            Log.d(LOG_TAG, "onAdDismissedFullScreenContent.");
//                            Toast.makeText(activity, "onAdDismissedFullScreenContent", Toast.LENGTH_SHORT).show();

                            onShowAdCompleteListener.onShowAdComplete();
                           // loadAd(activity);
                            if (CloudDatabase.getFirebase()!=null){
                                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                    loadAdHIGH(activity);

                                }
                                else {
                                    loadAd(activity);
                                }
                            }
                        }

                        /** Called when fullscreen content failed to show. */
                        @Override
                        public void onAdFailedToShowFullScreenContent(AdError adError) {
                            appOpenAd = null;
                            isShowingAd = false;
                            //   universalAppOpen=true;
                            CommonMethods.getInstance().setUniversalAppOpen(false);
                            if (CommonMethods.getInstance() != null) {
                                CommonMethods.getInstance().setMoveToforeground(false);
                            }
                            //  Log.d("checkopen","5");

                            Log.d(LOG_TAG, "onAdFailedToShowFullScreenContent: " + adError.getMessage());
//                            Toast.makeText(activity, "onAdFailedToShowFullScreenContent", Toast.LENGTH_SHORT)
//                                    .show();

                            onShowAdCompleteListener.onShowAdComplete();
                            //loadAd(activity);
                            if (CloudDatabase.getFirebase()!=null){
                                if (CloudDatabase.getFirebase().isEnableHigheCPM()){
                                    loadAdHIGH(activity);

                                }
                                else {
                                    loadAd(activity);
                                }
                            }
                        }

                        /** Called when fullscreen content is shown. */
                        @Override
                        public void onAdShowedFullScreenContent() {
                            Log.d(LOG_TAG, "onAdShowedFullScreenContent.");
//                            Toast.makeText(activity, "onAdShowedFullScreenContent", Toast.LENGTH_SHORT).show();
                        }
                    });

            isShowingAd = true;
            appOpenAd.show(activity);
        }
    }

}