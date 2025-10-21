package com.vihas.naturephotoeditor.nature.photo.frames.editor.ads;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.vihas.naturephotoeditor.nature.photo.frames.editor.CloudDatabase;

public class AppInterstitialAd {
    public static com.google.android.gms.ads.interstitial.InterstitialAd onLaunchInterstitialLoad;
    public static boolean InterstitialOnLaun = false;
    static String adId;

    public static void loadInterstitial(Context context) {
        Log.e("InterstitialAD", "on loadInterstitial ");
        if (CloudDatabase.getFirebase() != null) {
            if (CloudDatabase.getFirebase().getAdInterstitial() != null) {
                if (!CloudDatabase.getFirebase().getAdInterstitial().isEmpty()) {
                    adId = CloudDatabase.getFirebase().getAdInterstitial();
                    AdRequest adRequest = new AdRequest.Builder().build();

                    com.google.android.gms.ads.interstitial.InterstitialAd.load(context, adId, adRequest,
                            new InterstitialAdLoadCallback() {
                                @Override
                                public void onAdLoaded(@NonNull com.google.android.gms.ads.interstitial.InterstitialAd interstitialAd) {
                                    InterstitialOnLaun = true;
                                    onLaunchInterstitialLoad = interstitialAd;
                                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                                        @Override
                                        public void onAdDismissedFullScreenContent() {
                                            loadInterstitial(context);
                                        }

                                        @Override
                                        public void onAdFailedToShowFullScreenContent(@NonNull AdError adError) {
                                            onLaunchInterstitialLoad = null;
                                        }

                                        @Override
                                        public void onAdShowedFullScreenContent() {
                                        }
                                    });
                                }

                                @Override
                                public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                                    InterstitialOnLaun = true;
                                    onLaunchInterstitialLoad = null;
                                    Log.d("onAdFailedToLoadSplash", "onAdFailedToLoad: " + loadAdError);
                                }
                            });
                }
            } else {
                Log.e("InterstitialAd", "Ad Unit ID is null or empty! Cannot load interstitial ad.");
                return;
            }
        } else {
            Log.e("InterstitialAd", "Ad Unit ID is null or empty! Cannot load interstitial ad.");
            return;
        }
    }

}
