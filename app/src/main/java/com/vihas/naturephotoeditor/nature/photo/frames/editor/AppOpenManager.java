package com.vihas.naturephotoeditor.nature.photo.frames.editor;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

import java.util.Date;

import static com.vihas.naturephotoeditor.nature.photo.frames.editor.Home.appOpenAdCount;

public class AppOpenManager implements Application.ActivityLifecycleCallbacks, LifecycleObserver {
//    private static final String AD_UNIT_ID = "ca-app-pub-3940256099942544/341983529";
   // private static final String AD_UNIT_ID = "ca-app-pub-1243010554847983/1891713627";
    private static final String AD_UNIT_ID = "ca-app-pub-1243010554847983/1129486860";
    private static final String LOG_TAG = "AppOpenManager";
    /* access modifiers changed from: private */
    public static boolean isShowingAd = false;
    /* access modifiers changed from: private */
    public AppOpenAd appOpenAd = null;
    private Activity currentActivity;
    private AppOpenAd.AppOpenAdLoadCallback loadCallback;
    /* access modifiers changed from: private */
    public long loadTime = 0;
    private final MyApplication myApplication;
    private AdRequest request;
    private SharedPreferences sharedPreferences;

    public AppOpenManager(MyApplication myApplication2) {
        this.myApplication = myApplication2;
        myApplication2.registerActivityLifecycleCallbacks(this);
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
    }

    public void fetchAd() {
        if (!isAdAvailable()) {
            this.loadCallback = new AppOpenAd.AppOpenAdLoadCallback() {
                public void onAppOpenAdFailedToLoad(LoadAdError loadAdError) {
                    System.out.println(loadAdError.getCode());
                }

                public void onAppOpenAdLoaded(AppOpenAd appOpenAd) {
                    AppOpenAd unused = AppOpenManager.this.appOpenAd = appOpenAd;
                    long unused2 = AppOpenManager.this.loadTime = new Date().getTime();
                }
            };
            AdRequest adRequest = getAdRequest();
            this.request = adRequest;
            AppOpenAd.load((Context) this.myApplication, AD_UNIT_ID, adRequest,  this.loadCallback);
        }
    }

    private AdRequest getAdRequest() {
        return new AdRequest.Builder().build();
    }

    public boolean isAdAvailable() {
        return this.appOpenAd != null;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.currentActivity = activity;
    }

    public void onActivityStarted(Activity activity) {
        this.currentActivity = activity;
    }

    public void onActivityResumed(Activity activity) {
        this.currentActivity = activity;
    }

    public void onActivityPaused(Activity activity) {
        this.currentActivity = activity;
    }

    public void onActivityStopped(Activity activity) {
        this.currentActivity = activity;
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.currentActivity = activity;
    }

    public void onActivityDestroyed(Activity activity) {
        this.currentActivity = null;
    }

    public void showAdIfAvailable() {
        if (isShowingAd || !isAdAvailable()) {
            Log.d(LOG_TAG, "Can not show ad.");
            fetchAd();
            return;
        }
        Log.d(LOG_TAG, "Will show ad.");
//        appOpenAdCount++;
//        if(appOpenAdCount>=Integer.parseInt(CloudDatabase.getFirebase().getAppOpenAdFrequency())){
        /*this.appOpenAd.show(this.currentActivity, new FullScreenContentCallback() {
            public void onAdFailedToShowFullScreenContent(AdError adError) {
            }

            public void onAdDismissedFullScreenContent() {
                AppOpenAd unused = AppOpenManager.this.appOpenAd = null;
                boolean unused2 = AppOpenManager.isShowingAd = false;
                AppOpenManager.this.fetchAd();
            }

            public void onAdShowedFullScreenContent() {
                boolean unused = AppOpenManager.isShowingAd = true;
            }
        });*/
//        }
    }


    private boolean wasLoadTimeLessThanNHoursAgo(long j) {
        return new Date().getTime() - this.loadTime < j * 3600000;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {

//        if (CloudDatabase.getFirebase().getRemoveAds() != null) {
//            if (!CloudDatabase.getFirebase().getRemoveAds().equals("true")) {
                showAdIfAvailable();
//            }
//        }

        Log.d(LOG_TAG, "onStart");
    }
}
