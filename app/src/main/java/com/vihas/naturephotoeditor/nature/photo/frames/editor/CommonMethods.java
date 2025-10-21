package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.nativead.NativeAd;
//import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.AppInterstitialAd;
//import com.vihas.naturephotoeditor.nature.photo.frames.editor.ads.InterstitialAd;

import java.util.LinkedList;
import java.util.Queue;


public class CommonMethods {

    public static final CommonMethods commonMethods = new CommonMethods();

    private final static String RATING_PREFERENCES = "mensuitapprating";

    private final static String DOUBLE_PREFERENCES = "doubleframesfirst";

    private Queue<String> bitmapEventQueue = new LinkedList<>();

    private Bitmap bitmap;

    private int removePos;
    private int dailyLimitCount;
    private boolean universalAppOpen;
    private Bitmap cropedBitmap;
    NativeAd nativeAd;
    private boolean preLoadNativeAdLoaded;
    private boolean isMoveToforeground;

    private boolean isFromAplicationClass;

    private boolean skipAppOpenOnce = false;

    public boolean shouldSkipAppOpenOnce() {
        return skipAppOpenOnce;
    }

    public void setSkipAppOpenOnce(boolean skip) {
        skipAppOpenOnce = skip;
    }

    public boolean isPreLoadNativeAdLoaded() {
        return preLoadNativeAdLoaded;
    }

    public void setPreLoadNativeAdLoaded(boolean preLoadNativeAdLoaded) {
        this.preLoadNativeAdLoaded = preLoadNativeAdLoaded;
    }

    public CommonMethods() {
    }

    public NativeAd getNativeAd() {
        return nativeAd;
    }

    public void setNativeAd(NativeAd nativeAd) {
        this.nativeAd = nativeAd;
    }

    public int getOPEN_APP_FREQUENCY() {
        return OPEN_APP_FREQUENCY;
    }

    public void setOPEN_APP_FREQUENCY(int OPEN_APP_FREQUENCY) {
        this.OPEN_APP_FREQUENCY = OPEN_APP_FREQUENCY;
    }

    private int OPEN_APP_FREQUENCY = 0;

    public void addToBitmapEventQueue(String record) {
        bitmapEventQueue.add(record);
    }

    public Queue<String> getBitmapEventQueue() {
        return bitmapEventQueue;
    }

    public void clearBitmapEventQueue() {
        if (bitmapEventQueue != null) {
            bitmapEventQueue.clear();
        }
    }


    public Bitmap getCropedBitmap() {
        return cropedBitmap;
    }

    public void setCropedBitmap(Bitmap cropedBitmap) {
        this.cropedBitmap = cropedBitmap;
    }


    public void removeColorFilter(Context context, ImageView imageView, TextView textView) {
        imageView.setBackgroundColor(context.getResources().getColor(R.color.transparent));
        imageView.setColorFilter(context.getResources().getColor(R.color.transparent));
        textView.setTextColor(context.getResources().getColor(R.color.black));
        textView.setBackgroundColor(context.getResources().getColor(R.color.transparent));
    }

    public void setColorFilter(Context context, ImageView imageView, TextView textView) {
        imageView.setColorFilter(context.getResources().getColor(R.color.appbar_down));
        textView.setTextColor(context.getResources().getColor(R.color.appbar_down));
    }


    private Bitmap bitmap1;

    public void setStickerBitmap(Bitmap bitmap1) {
        this.bitmap1 = bitmap1;

    }

    public Bitmap getStickerBimap() {
        return bitmap1;
    }

    public Bitmap CROPPED_BITMAP = null;

    public Bitmap getCROPPED_BITMAP() {
        return CROPPED_BITMAP;
    }

    public void setCROPPED_BITMAP(Bitmap CROPPED_BITMAP) {
        this.CROPPED_BITMAP = CROPPED_BITMAP;
    }


    public boolean ratingIsDone(Context context) {

        SharedPreferences sharedpreferences = context.getSharedPreferences(RATING_PREFERENCES, Context.MODE_PRIVATE);
        @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = sharedpreferences.edit();
        return sharedpreferences.getBoolean("rating", false);
    }

    public void ratingDone(Context context) {
        SharedPreferences sharedpreferences = context.getSharedPreferences(RATING_PREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        editor.putBoolean("rating", true);
        editor.apply();
    }

    public boolean isDoublefirsttime(Context context) {

        SharedPreferences sharedpreferences = context.getSharedPreferences(DOUBLE_PREFERENCES, Context.MODE_PRIVATE);
        @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = sharedpreferences.edit();
        return sharedpreferences.getBoolean("doubleframes", false);

    }

    public void doubleFirst(Context context) {

        SharedPreferences sharedpreferences = context.getSharedPreferences(DOUBLE_PREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        editor.putBoolean("doubleframes", true);
        editor.apply();

    }

    public static CommonMethods getInstance() {
        return commonMethods;
    }


    private boolean isInterstitialFB() {
        boolean interstitialFB = false;
        return interstitialFB;
    }

    public static AdSize getAdSize(Context context, View adContainerView) {
        WindowManager windowManager = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
        Display display = windowManager.getDefaultDisplay();

        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float density = outMetrics.density;

        float adWidthPixels = adContainerView.getWidth();
        if (adWidthPixels == 0) {
            adWidthPixels = outMetrics.widthPixels;
        }
        int adWidth = (int) (adWidthPixels / density);
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(context, adWidth);
    }

    public static String returnElevenPath(String concat) {
        String imagePath = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) ?
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath() + "/" + concat
                : Environment.getExternalStorageDirectory() + "/root/Android/data/" + concat;

        return imagePath;
    }

    public void disableAds() {

        CloudDatabase.getFirebase().setRemoveAds("true");
        CloudDatabase.getFirebase().setShowInterstitialOnLaunch("false");
        CloudDatabase.getFirebase().setShowInterstitialOnLaunchFBAd("false");
        CloudDatabase.getFirebase().setShowInterstitial("false");
        CloudDatabase.getFirebase().setInterstitialAfterSave("false");
        CloudDatabase.getFirebase().setInterstitialAfterDownload("false");
        CloudDatabase.getFirebase().setInterstitialOnlyFB("false");
        CloudDatabase.getFirebase().setAdRotationPolicy("false");
        CloudDatabase.getFirebase().setShowNative("false");
        CloudDatabase.getFirebase().setShowNativeOnMain("false");
        CloudDatabase.getFirebase().setAdRotationPolicyNative("false");
        CloudDatabase.getFirebase().setInterstitialOnlyGoogle("false");
        CloudDatabase.getFirebase().setNativeOnlyFB("false");
        CloudDatabase.getFirebase().setNativeOnlyGoogle("false");
        CloudDatabase.getFirebase().setShowBanner("false");
        CloudDatabase.getFirebase().setEnableWatermarkReward("false");
        CloudDatabase.getFirebase().setOurPromotion("false");
        CloudDatabase.getFirebase().setGeag_showOurAppIcons("false");
        CloudDatabase.getFirebase().setGeag_showOurAppInterstitials("false");
        CloudDatabase.getFirebase().setGeag_showOurAppSlides("false");
        CloudDatabase.getFirebase().setEnableAppopenAd("false");
        CloudDatabase.getFirebase().setNativeSave(false);
        CloudDatabase.getFirebase().setInterstitialAfterTut(false);
        CloudDatabase.getFirebase().setOnLaunchInterstitialLanguage(false);
        CloudDatabase.getFirebase().setHomeNative(false);
        CloudDatabase.getFirebase().setCommonScreenInterstitial(false);
        CloudDatabase.getFirebase().setOnLaunchInterstitial(false);


        CloudDatabase.getFirebase().setShowInterstitialAd("false");
        CloudDatabase.getFirebase().setShowInterstitialOnLaunchExp("false");
        CloudDatabase.getFirebase().setInterstitialAfterDownloadExp("false");
        CloudDatabase.getFirebase().setInterstitialAfterSaveExp("false");
        CloudDatabase.getFirebase().setShowBannerAd("false");
        CloudDatabase.getFirebase().setShowBannerAdOnMainscreen("false");
        CloudDatabase.getFirebase().setShowNativeAd("false");
        CloudDatabase.getFirebase().setShowNativeAdOnMainScreen("false");
        CloudDatabase.getFirebase().setNativeOnFeaturesExp("false");
        CloudDatabase.getFirebase().setNativeAdOnDownloadDailog("false");
        CloudDatabase.getFirebase().setRemoveWatermarkOnReward("false");
        CloudDatabase.getFirebase().setRewardAtDownloadExp("false");
        CloudDatabase.getFirebase().setEnableNewOurApps("false");

        CloudDatabase.getFirebase().setRewardAd("false");
        CloudDatabase.getFirebase().setRewardAtenhancer("false");

        CloudDatabase.getFirebase().setShowInterstitialAtCFilters("false");
        CloudDatabase.getFirebase().setRewardToRemoveWaterMark("false");
//                                        CloudDatabase.getFirebase().setShowRewardForFilters(remoteConfig.getString("showRewardForFilters"));
        CloudDatabase.getFirebase().setShowRewardForFilters("false");


        CloudDatabase.getFirebase().setEnableIAPDailogfromGallery(false);
        CloudDatabase.getFirebase().setEnableInterstitialOnClosingIAPInEditScreen(false);
        CloudDatabase.getFirebase().setEnableScreenInterstitials("false");









            /*CloudDatabase.getFirebase().setShowBanner("false");
            CloudDatabase.getFirebase().setShowInterstitial("false");
            CloudDatabase.getFirebase().setShowNative("false");
            CloudDatabase.getFirebase().setShowNativeOnMain("false");
            CloudDatabase.getFirebase().setGeag_showOurAppIcons("false");
            CloudDatabase.getFirebase().setGeag_showOurAppInterstitials("false");
            CloudDatabase.getFirebase().setGeag_showOurAppSlides("false");
            CloudDatabase.getFirebase().setOurPromotion("false");
            CloudDatabase.getFirebase().setInterstitialAfterSave("false");*/


    }


    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public int getRemovePos() {
        return removePos;
    }

    public void setRemovePos(int removePos) {
        this.removePos = removePos;
    }

    public boolean isUniversalAppOpen() {
        return universalAppOpen;
    }

    public void setUniversalAppOpen(boolean universalAppOpen) {
        this.universalAppOpen = universalAppOpen;
    }

    public int getDailyLimitCount() {
        return dailyLimitCount;
    }

    public void setDailyLimitCount(int dailyLimitCount) {
        this.dailyLimitCount = dailyLimitCount;
    }

    private String filePaths;
    private String secondFilepath;
    private Bitmap commonBitmapNature;
    private String selectImageBack;

    public String getFilePaths() {
        return filePaths;
    }

    public void setFilePaths(String filePaths) {
        this.filePaths = filePaths;
    }

    public String getSecondFilepath() {
        return secondFilepath;
    }

    public void setSecondFilepath(String secondFilepath) {
        this.secondFilepath = secondFilepath;
    }

    public Bitmap getCommonBitmapNature() {
        return commonBitmapNature;
    }

    public void setCommonBitmapNature(Bitmap commonBitmapNature) {
        this.commonBitmapNature = commonBitmapNature;
    }

    public String getSelectImageBack() {
        return selectImageBack;
    }

    public void setSelectImageBack(String selectImageBack) {
        this.selectImageBack = selectImageBack;
    }

    public Bitmap getResultBitmap() {
        return resultBitmap;
    }

    public void setResultBitmap(Bitmap resultBitmap) {
        this.resultBitmap = resultBitmap;
    }

    private Bitmap resultBitmap;

    private String imageUrl;

    // private  Bitmap userSelected;
    private Bitmap selectedBitmapface;
    private String userSelectedImageName;
    private String selectedStringFace;

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    /*public Bitmap getUserSelected() {
        return userSelected;
    }

    public void setUserSelected(Bitmap userSelected) {
        this.userSelected = userSelected;
    }*/

    public Bitmap getSelectedBitmapface() {
        return selectedBitmapface;
    }

    public void setSelectedBitmapface(Bitmap selectedBitmapface) {
        this.selectedBitmapface = selectedBitmapface;
    }

    public String getUserSelectedImageName() {
        return userSelectedImageName;
    }

    public void setUserSelectedImageName(String userSelectedImageName) {
        this.userSelectedImageName = userSelectedImageName;
    }

    public String getSelectedStringFace() {
        return selectedStringFace;
    }

    public void setSelectedStringFace(String selectedStringFace) {
        this.selectedStringFace = selectedStringFace;
    }

    public String getFcmToken() {
        return fcmToken;
    }

    public void setFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }

    String fcmToken;

    public String tokenGenerated;

    public String getTokenGenerated() {
        return tokenGenerated;
    }

    public void setTokenGenerated(String tokenGenerated) {
        this.tokenGenerated = tokenGenerated;
    }

    public String getIdConfirmation() {
        return idConfirmation;
    }

    public void setIdConfirmation(String idConfirmation) {
        this.idConfirmation = idConfirmation;
    }

    String idConfirmation;

    private boolean isFCMcome;
    private boolean isFCMnotCome;
    private boolean isProcessingScreenminmz;
    private boolean isResultscreenOpen;

    public boolean isFCMcome() {
        return isFCMcome;
    }

    public void setFCMcome(boolean FCMcome) {
        isFCMcome = FCMcome;
    }

    public boolean isFCMnotCome() {
        return isFCMnotCome;
    }

    public void setFCMnotCome(boolean FCMnotCome) {
        isFCMnotCome = FCMnotCome;
    }

    private Uri galleryUri;

    public Uri getGalleryUri() {
        return galleryUri;
    }

    public void setGalleryUri(Uri galleryUri) {
        this.galleryUri = galleryUri;
    }

    private int ratingCount;

    public int getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(int ratingCount) {
        this.ratingCount = ratingCount;
    }

    public boolean isProcessingScreenminmz() {
        return isProcessingScreenminmz;
    }

    public void setProcessingScreenminmz(boolean processingScreenminmz) {
        isProcessingScreenminmz = processingScreenminmz;
    }

    public boolean isResultscreenOpen() {
        return isResultscreenOpen;
    }

    public void setResultscreenOpen(boolean resultscreenOpen) {
        isResultscreenOpen = resultscreenOpen;
    }

    private String userImagePathOne;
    private String userImagePathTwo;
    private String userImagePathThree;
    private String userImagePathFour;
    private String commonFaceSwapJson;

    public String getUserPath() {
        return userPath;
    }

    public void setUserPath(String userPath) {
        this.userPath = userPath;
    }

    private String userPath;

    public String getUserImagePathOne() {
        return userImagePathOne;
    }

    public void setUserImagePathOne(String userImagePathOne) {
        this.userImagePathOne = userImagePathOne;
    }

    public String getUserImagePathTwo() {
        return userImagePathTwo;
    }

    public void setUserImagePathTwo(String userImagePathTwo) {
        this.userImagePathTwo = userImagePathTwo;
    }

    public String getUserImagePathThree() {
        return userImagePathThree;
    }

    public void setUserImagePathThree(String userImagePathThree) {
        this.userImagePathThree = userImagePathThree;
    }

    public String getUserImagePathFour() {
        return userImagePathFour;
    }

    public void setUserImagePathFour(String userImagePathFour) {
        this.userImagePathFour = userImagePathFour;
    }

    public String getUserImageFinalPath() {
        return userImageFinalPath;
    }

    public void setUserImageFinalPath(String userImageFinalPath) {
        this.userImageFinalPath = userImageFinalPath;
    }

    private String userImageFinalPath;
    private boolean isDialyLimitReached;

    public boolean isDialyLimitReached() {
        return isDialyLimitReached;
    }

    public void setDialyLimitReached(boolean dialyLimitReached) {
        isDialyLimitReached = dialyLimitReached;
    }

    public String getCommonFaceSwapJson() {
        return commonFaceSwapJson;
    }

    public void setCommonFaceSwapJson(String commonFaceSwapJson) {
        this.commonFaceSwapJson = commonFaceSwapJson;
    }

    private String selectedImageUrl;

    public String getSelectedImageUrl() {
        return selectedImageUrl;
    }

    public void setSelectedImageUrl(String selectedImageUrl) {
        this.selectedImageUrl = selectedImageUrl;
    }

    public boolean isMoveToforeground() {
        return isMoveToforeground;
    }

    public void setMoveToforeground(boolean moveToforeground) {
        isMoveToforeground = moveToforeground;
    }

//    public void viewInterstitialAd(Activity activity, Context context) {
//        if (AppInterstitialAd.onLaunchInterstitialLoad != null) {
//            AppInterstitialAd.onLaunchInterstitialLoad.setFullScreenContentCallback(new FullScreenContentCallback() {
//                @Override
//                public void onAdDismissedFullScreenContent() {
//                    AppInterstitialAd.loadInterstitial(context);
//                    AppInterstitialAd.onLaunchInterstitialLoad = null;
//                }
//
//                @Override
//                public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
//                    AppInterstitialAd.loadInterstitial(context);
//                    AppInterstitialAd.onLaunchInterstitialLoad = null;
//                }
//            });
//
//            AppInterstitialAd.onLaunchInterstitialLoad.show(activity);
//        } else {
//            AppInterstitialAd.loadInterstitial(context);
//        }
//    }

    public boolean isFromAplicationClass() {
        return isFromAplicationClass;
    }

    public void setFromAplicationClass(boolean fromAplicationClass) {
        isFromAplicationClass = fromAplicationClass;
    }
}











