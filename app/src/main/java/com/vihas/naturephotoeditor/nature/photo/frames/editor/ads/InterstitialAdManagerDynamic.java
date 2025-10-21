package com.vihas.naturephotoeditor.nature.photo.frames.editor.ads;


import android.app.Activity;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

import java.util.HashMap;
import java.util.Map;

public class InterstitialAdManagerDynamic {

    private static InterstitialAdManagerDynamic instance;
    private final Map<String, InterstitialAd> interstitialAdsMap = new HashMap<>();

    // Singleton pattern
    public static synchronized InterstitialAdManagerDynamic getInstance() {
        if (instance == null) {
            instance = new InterstitialAdManagerDynamic();
        }
        return instance;
    }

    // Load an interstitial ad dynamically
    public void loadInterstitialAd(Activity activity, String adUnitId, String placement, boolean showInterstitial) {
        if (interstitialAdsMap.containsKey(placement)) {
            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " is already loaded.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManagerDynamic", "Ad loading skipped for " + placement + " due to remote config.");
            return;
        }

        Log.d("InterstitialAdManagerDynamic", "Loading ad for " + placement + " with ID: " + adUnitId);
        AdRequest adRequest = new AdRequest.Builder().build();
        if(activity!=null){
            com.google.android.gms.ads.interstitial.InterstitialAd.load(activity, adUnitId, adRequest, new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
                    interstitialAdsMap.put(placement, interstitialAd);
                    Log.d("InterstitialAdManagerDynamic", "Ad loaded for " + placement);

                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " dismissed.");
                            interstitialAdsMap.remove(placement);
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                            Log.e("InterstitialAdManagerDynamic", "Ad for " + placement + " failed to show: " + adError.getMessage());
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdShowedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " shown.");
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    Log.e("InterstitialAdManagerDynamic", "Failed to load ad for " + placement + ": " + loadAdError.getMessage());
                }
            });
        }

    }

    public void loadInterstitialAdHigh(Activity activity, String adUnitId,String adUnitAll, String placement, boolean showInterstitial) {
        if (interstitialAdsMap.containsKey(placement)) {
            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " is already loaded.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManagerDynamic", "Ad loading skipped for " + placement + " due to remote config.");
            return;
        }

        Log.d("InterstitialAdManagerDynamic", "Loading ad for " + placement + " with ID: " + adUnitId);
        AdRequest adRequest = new AdRequest.Builder().build();
        if(activity!=null){
            com.google.android.gms.ads.interstitial.InterstitialAd.load(activity, adUnitId, adRequest, new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
                    interstitialAdsMap.put(placement, interstitialAd);
                    Log.d("InterstitialAdManagerDynamic", "Ad loaded for " + placement);

                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " dismissed.");
                            interstitialAdsMap.remove(placement);
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                            Log.e("InterstitialAdManagerDynamic", "Ad for " + placement + " failed to show: " + adError.getMessage());
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdShowedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " shown.");
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    loadInterstitialAdall( activity, adUnitAll,  placement,  showInterstitial);
                    Log.e("InterstitialAdManagerDynamic", "Failed to load ad for " + placement + ": " + loadAdError.getMessage());
                }
            });
        }

    }

    public void loadInterstitialAdall(Activity activity, String adUnitId, String placement, boolean showInterstitial) {
        if (interstitialAdsMap.containsKey(placement)) {
            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " is already loaded.");
            return;
        }

        if (!showInterstitial) {
            Log.d("InterstitialAdManagerDynamic", "Ad loading skipped for " + placement + " due to remote config.");
            return;
        }

        Log.d("InterstitialAdManagerDynamic", "Loading ad for " + placement + " with ID: " + adUnitId);
        AdRequest adRequest = new AdRequest.Builder().build();
        if(activity!=null){
            com.google.android.gms.ads.interstitial.InterstitialAd.load(activity, adUnitId, adRequest, new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(@NonNull com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
                    interstitialAdsMap.put(placement, interstitialAd);
                    Log.d("InterstitialAdManagerDynamic", "Ad loaded for " + placement);

                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " dismissed.");
                            interstitialAdsMap.remove(placement);
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                            Log.e("InterstitialAdManagerDynamic", "Ad for " + placement + " failed to show: " + adError.getMessage());
                            AdManager.isInterstitialAdShowing=false;
                        }

                        @Override
                        public void onAdShowedFullScreenContent() {
                            Log.d("InterstitialAdManagerDynamic", "Ad for " + placement + " shown.");
                        }
                    });
                }

                @Override
                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                    Log.e("InterstitialAdManagerDynamic", "Failed to load ad for " + placement + ": " + loadAdError.getMessage());
                }
            });
        }

    }

    // Show an ad for the specified placement
    public void showInterstitialAd(Activity activity, String placement) {
        com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd = interstitialAdsMap.get(placement);
        if (interstitialAd != null) {
            AdManager.isInterstitialAdShowing=true;
            interstitialAd.show(activity);
            Log.d("InterstitialAdManagerDynamic", "Showing ad for " + placement);
        } else {
            Log.d("InterstitialAdManagerDynamic", "No loaded ad found for " + placement);
        }
    }

    // Optional: Manually clear an ad (useful for edge cases)
    public void clearAd(String placement) {
        interstitialAdsMap.remove(placement);
    }

    // Optional: Clear all cached ads (e.g., on logout or shutdown)
    public void clearAllAds() {
        interstitialAdsMap.clear();
    }

    public boolean isAdLoaded(String placement) {
        return interstitialAdsMap.containsKey(placement) && interstitialAdsMap.get(placement) != null;
    }
}
